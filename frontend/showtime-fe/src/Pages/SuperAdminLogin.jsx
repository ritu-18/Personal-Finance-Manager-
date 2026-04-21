import React, { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom"; // <-- import
import "./SuperAdminLogin.css";

function SuperAdminLogin() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate(); // <-- hook for redirect

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const response = await axios.post(
        "http://localhost:8081/superAdmin/login",
        null,
        { params: { email, password } }
      );

      const superAdmin = response.data;
      // Optional: store super admin info in localStorage for later use
      localStorage.setItem("superAdmin", JSON.stringify(superAdmin));

      alert("Super Admin Login Successful ✅");
      navigate("/super-admin-dashboard"); // <-- redirect to dashboard

    } catch (error) {
      alert(error.response?.data || "Login Failed ❌");
    }
  };

  return (
    <div className="login-container">
      <form className="login-form" onSubmit={handleLogin}>
        <h2>Super Admin Login</h2>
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
      </form>
    </div>
  );
}

export default SuperAdminLogin;