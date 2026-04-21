import React, { useEffect, useState } from "react";
import axios from "axios";
import "./SuperAdminDashboard.css";

function SuperAdminDashboard() {
  const [activeTab, setActiveTab] = useState("admins");
  const [admins, setAdmins] = useState([]);
  const [theatres, setTheatres] = useState([]);

  const superAdmin = JSON.parse(localStorage.getItem("superAdmin"));
  const said = superAdmin?.said || 1;

  const [stats, setStats] = useState({
    totalAdmins: 0,
    pending: 0,
    approved: 0,
    rejected: 0,
  });

  // Pagination state
  const [adminPage, setAdminPage] = useState(0);
  const [adminTotalPages, setAdminTotalPages] = useState(0);

  const [theatrePage, setTheatrePage] = useState(0);
  const [theatreTotalPages, setTheatreTotalPages] = useState(0);

  const pageSize = 10; // items per page

  useEffect(() => {
    fetchStats();
    fetchPendingAdmins(0);
  }, []);

  useEffect(() => {
    if (activeTab === "admins") fetchPendingAdmins(0);
    else fetchAllTheatres(0);
  }, [activeTab]);

  // ==============================
  // FETCH STATS
  // ==============================
  const fetchStats = async () => {
    try {
      const res = await axios.get("http://localhost:8081/theatreAdmin/allTheathreAdmin");
      const allAdmins = res.data.content || [];
      const pending = allAdmins.filter(a => a.status === "PENDING").length;
      const approved = allAdmins.filter(a => a.status === "APPROVED").length;
      const rejected = allAdmins.filter(a => a.status === "REJECTED").length;
      setStats({
        totalAdmins: allAdmins.length,
        pending,
        approved,
        rejected,
      });
    } catch (err) {
      console.error(err);
    }
  };

  // ==============================
  // FETCH THEATRE ADMINS
  // ==============================
  const fetchPendingAdmins = async (page = 0) => {
    try {
      const res = await axios.get(
        `http://localhost:8081/superAdmin/pendingAdmin?page=${page}&size=${pageSize}`
      );
      setAdmins(res.data.content || []);
      setAdminPage(res.data.number || 0);
      setAdminTotalPages(res.data.totalPages || 0);
      fetchStats();
    } catch (err) {
      console.error(err);
    }
  };

  // ==============================
  // FETCH ALL THEATRES
  // ==============================
  const fetchAllTheatres = async (page = 0) => {
    try {
      const res = await axios.get(
        `http://localhost:8081/theatreAdmin/allTheatres?page=${page}&size=${pageSize}`
      );
      setTheatres(res.data.content || []);
      setTheatrePage(res.data.number || 0);
      setTheatreTotalPages(res.data.totalPages || 0);
    } catch (err) {
      console.error(err);
    }
  };

  // ==============================
  // APPROVE / REJECT ADMIN
  // ==============================
  const approveAdmin = async (taid) => {
    await axios.put("http://localhost:8081/superAdmin/approveAdmin", { taid, said });
    fetchPendingAdmins(adminPage);
  };

  const rejectAdmin = async (taid) => {
    const reason = prompt("Enter rejection reason");
    if (!reason) return;
    await axios.put(
      `http://localhost:8081/superAdmin/rejectAdmin?said=${said}&taid=${taid}`,
      { rejectionReason: reason }
    );
    fetchPendingAdmins(adminPage);
  };

  // ==============================
  // APPROVE / REJECT THEATRE
  // ==============================
  const approveTheatre = async (tid) => {
    await axios.put(`http://localhost:8081/superAdmin/approveTheatre?tid=${tid}&said=${said}`);
    fetchAllTheatres(theatrePage);
  };

  const rejectTheatre = async (tid) => {
    const reason = prompt("Enter rejection reason");
    if (!reason) return;
    await axios.put(`http://localhost:8081/superAdmin/rejectTheatre?tid=${tid}&said=${said}`, {
      rejectionReason: reason,
    });
    fetchAllTheatres(theatrePage);
  };

  // ==============================
  // LOGOUT
  // ==============================
  const logout = async () => {
    await axios.post("http://localhost:8081/superAdmin/logout", {}, { withCredentials: true });
    localStorage.removeItem("superAdmin");
    window.location.href = "/";
  };

  return (
    <div className="dashboard">
      {/* Sidebar */}
      <div className="sidebar">
        <h2>Super Admin</h2>
        <ul>
          <li className={activeTab === "admins" ? "active" : ""} onClick={() => setActiveTab("admins")}>
            Theatre Admin Requests
          </li>
          <li className={activeTab === "theatres" ? "active" : ""} onClick={() => setActiveTab("theatres")}>
            Theatre Management
          </li>
          <li onClick={logout}>Logout</li>
        </ul>
      </div>

      {/* Main */}
      <div className="main">
        <h1>Welcome, Super Admin</h1>

        {/* Stats Cards */}
        <div className="cards">
          <div className="card">
            <span>Total Theatre Admins</span>
            <h3>{stats.totalAdmins}</h3>
          </div>
          <div className="card">
            <span>Pending Requests</span>
            <h3>{stats.pending}</h3>
          </div>
          <div className="card">
            <span>Approved</span>
            <h3>{stats.approved}</h3>
          </div>
          <div className="card">
            <span>Rejected</span>
            <h3>{stats.rejected}</h3>
          </div>
        </div>

        {/* ============================== */}
        {/* THEATRE ADMIN REQUESTS */}
        {/* ============================== */}
        {activeTab === "admins" && (
          <>
            <h2>Theatre Admin Requests</h2>
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Name</th>
                  <th>Email</th>
                  <th>Status</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {admins.length === 0 ? (
                  <tr>
                    <td colSpan="5" style={{ textAlign: "center" }}>No Admin Requests</td>
                  </tr>
                ) : admins.map(admin => (
                  <tr key={admin.taid}>
                    <td>{admin.taid}</td>
                    <td>{admin.name}</td>
                    <td>{admin.email}</td>
                    <td>{admin.status}</td>
                    <td>
                      {admin.status === "PENDING" && (
                        <>
                          <button className="approve" onClick={() => approveAdmin(admin.taid)}>Approve</button>
                          <button className="reject" onClick={() => rejectAdmin(admin.taid)}>Reject</button>
                        </>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>

            {/* Admin Pagination */}
            {adminTotalPages > 1 && (
              <div className="pagination">
                {Array.from({ length: adminTotalPages }, (_, i) => (
                  <button
                    key={i}
                    className={i === adminPage ? "active" : ""}
                    onClick={() => fetchPendingAdmins(i)}
                  >
                    {i + 1}
                  </button>
                ))}
              </div>
            )}
          </>
        )}

        {/* ============================== */}
        {/* THEATRE MANAGEMENT */}
        {/* ============================== */}
        {activeTab === "theatres" && (
          <>
            <h2>Theatre Management</h2>
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Name</th>
                  <th>City</th>
                  <th>Status</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {theatres.length === 0 ? (
                  <tr>
                    <td colSpan="5" style={{ textAlign: "center" }}>No Theatres Found</td>
                  </tr>
                ) : theatres.map(theatre => (
                  <tr key={theatre.tid}>
                    <td>{theatre.tid}</td>
                    <td>{theatre.tname}</td>
                    <td>{theatre.city}</td>
                    <td>{theatre.status}</td>
                    <td>
                      {theatre.status === "PENDING" && (
                        <>
                          <button className="approve" onClick={() => approveTheatre(theatre.tid)}>Approve</button>
                          <button className="reject" onClick={() => rejectTheatre(theatre.tid)}>Reject</button>
                        </>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>

            {/* Theatre Pagination */}
            {theatreTotalPages > 1 && (
              <div className="pagination">
                {Array.from({ length: theatreTotalPages }, (_, i) => (
                  <button
                    key={i}
                    className={i === theatrePage ? "active" : ""}
                    onClick={() => fetchAllTheatres(i)}
                  >
                    {i + 1}
                  </button>
                ))}
              </div>
            )}
          </>
        )}
      </div>
    </div>
  );
}

export default SuperAdminDashboard;