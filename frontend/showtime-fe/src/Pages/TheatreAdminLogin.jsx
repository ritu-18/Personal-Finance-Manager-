import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import axios from "axios";
import "./TheatreAdminLogin.css";

function TheatreAdminLogin() {
  const navigate = useNavigate();
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      // Send login request
      const response = await axios.post(
        "http://localhost:8081/theatreAdmin/login",
        null,
        { params: { email, password } }
      );

      // Backend should return an object with 'id' if login is successful
      const theatreAdmin = response.data;

      if (!theatreAdmin?.id) {
        // If no ID returned, login failed or not approved
        alert("Login Failed ❌ Wrong credentials or not approved by Super Admin.");
        return;
      }

      // Save theatre admin info
      localStorage.setItem("theatreAdmin", JSON.stringify(theatreAdmin));

      // Redirect to Add Theatre page
      navigate("/add-theatre");

    } catch (error) {
      // Show clear backend message
      alert(error.response?.data?.error || "Login Failed ❌");
    }
  };

  return (
    <div className="login-container">
      <form className="login-form" onSubmit={handleLogin}>
        <h2>Theatre Admin Login</h2>

        <input
          type="email"
          placeholder="Enter Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Enter Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />

        <button type="submit">Login</button>

        <p>
          Don't have an account? <Link to="/theatre-register">Register Here</Link>
        </p>
      </form>
    </div>
  );
}

export default TheatreAdminLogin;