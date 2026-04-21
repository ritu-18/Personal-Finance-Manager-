import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import TheatreAdminRegister from "./Pages/TheatreAdminRegister";
import TheatreAdminLogin from "./Pages/TheatreAdminLogin";
import AddTheatreRequest from "./Pages/AddTheatreRequest";
import SuperAdminLogin from "./Pages/SuperAdminLogin";
import SuperAdminDashboard from "./Pages/SuperAdminDashboard";

const PrivateRoute = ({ children }) => {
  const theatreAdmin = JSON.parse(localStorage.getItem("theatreAdmin"));
  return theatreAdmin?.id ? children : <Navigate to="/theatre-login" />;
};

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Navigate to="/theatre-login" />} />
        <Route path="/theatre-login" element={<TheatreAdminLogin />} />
        <Route path="/theatre-register" element={<TheatreAdminRegister />} />
        <Route path="/add-theatre" element={<PrivateRoute><AddTheatreRequest /></PrivateRoute>} />
        <Route path="/superadmin-login" element={<SuperAdminLogin />} />
        <Route path="/super-admin-dashboard" element={<SuperAdminDashboard />} />
      </Routes>
    </Router>
  );
}

export default App;