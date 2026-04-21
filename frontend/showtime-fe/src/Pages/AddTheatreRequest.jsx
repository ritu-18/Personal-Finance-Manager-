// AddTheatreRequest.js
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "./AddTheatreRequest.css";

function AddTheatreRequest() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    tname: "",
    address: "",
    city: "",
    pincode: "",
    doc: ""
  });
  const [message, setMessage] = useState(null);
  const [taid, setTaid] = useState(null);

  // redirect if not logged in
  useEffect(() => {
  const theatreAdmin = JSON.parse(localStorage.getItem("theatreAdmin"));
  setTaid(theatreAdmin?.id);
}, []);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setMessage(null);
    try {
      await axios.post(
        `http://localhost:8081/theatreAdmin/addTheatre?taid=${taid}`,
        formData
      );
      setMessage({ type: "success", text: "Theatre Request Sent Successfully ✅" });
      setFormData({ tname: "", address: "", city: "", pincode: "", doc: "" });
    } catch (error) {
      setMessage({ type: "error", text: error.response?.data || "Request Failed ❌" });
    }
  };

  return (
    <div className="admin-dashboard">
      <div className="sidebar">
        <h2>Theatre Admin</h2>
        <ul>
          <li className="active">Add Theatre</li>
          <li>My Theatres</li>
          <li onClick={() => {
            localStorage.removeItem("theatreAdmin");
            navigate("/theatre-login");
          }}>Logout</li>
        </ul>
      </div>
      <div className="main-content">
        <h1>Add Theatre Request 🎭</h1>
        <div className="glass-card">
          <form onSubmit={handleSubmit}>
            <input type="text" name="tname" placeholder="Theatre Name" value={formData.tname} onChange={handleChange} required />
            <input type="text" name="address" placeholder="Address" value={formData.address} onChange={handleChange} required />
            <input type="text" name="city" placeholder="City" value={formData.city} onChange={handleChange} required />
            <input type="number" name="pincode" placeholder="Pincode" value={formData.pincode} onChange={handleChange} required />
            <input type="text" name="doc" placeholder="Document ID" value={formData.doc} onChange={handleChange} required />
            <button type="submit">Submit Request</button>
          </form>
          {message && (
            <p className={message.type === "success" ? "success-msg" : "error-msg"}>
              {message.text}
            </p>
          )}
        </div>
      </div>
    </div>
  );
}

export default AddTheatreRequest;