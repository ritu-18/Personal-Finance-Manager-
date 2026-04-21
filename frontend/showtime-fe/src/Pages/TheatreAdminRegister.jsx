import React, { useState } from "react";
import { Link } from "react-router-dom";
import axios from "axios";
import "./TheatreAdminRegister.css";

const TheatreAdminRegister = () => {
  const [formData, setFormData] = useState({
    name: "",
    email: "",
    address: "",
    city: "",
    doc: ""
  });
  const [message, setMessage] = useState(null);
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setMessage(null);

    try {
      await axios.post("http://localhost:8081/theatreAdmin/register", formData);

      setMessage({ type: "success", text: "Registration Successful ✅ Wait for approval email." });
      setFormData({ name: "", email: "", address: "", city: "", doc: "" });
    } catch (error) {
      setMessage({ type: "error", text: error.response?.data || "Something went wrong ❌" });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="register-container">
      <h2>Theatre Admin Registration</h2>
      <form onSubmit={handleSubmit}>
        <input type="text" name="name" placeholder="Full Name" value={formData.name} onChange={handleChange} required />
        <input type="email" name="email" placeholder="Email Address" value={formData.email} onChange={handleChange} required />
        <input type="text" name="address" placeholder="Address" value={formData.address} onChange={handleChange} required />
        <input type="text" name="city" placeholder="City" value={formData.city} onChange={handleChange} required />
        <input type="text" name="doc" placeholder="Document ID" value={formData.doc} onChange={handleChange} required />
        <button type="submit" disabled={loading}>{loading ? "Submitting..." : "Register"}</button>
      </form>
      <p>Already have an account? <Link to="/theatre-login">Login Here</Link></p>
      {message && <p className={message.type === "success" ? "success-msg" : "error-msg"}>{message.text}</p>}
    </div>
  );
};

export default TheatreAdminRegister;