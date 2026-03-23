import React, { useState } from "react";
import { useAuth } from "../context/AuthContext";
import { useNavigate, Link } from "react-router-dom";

const LoginPage = () => {
  const { login } = useAuth();
  const navigate = useNavigate();
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    try {
      await login(email, password);
      navigate("/");
    } catch (err) {
      setError(err.message || "Login failed");
    }
  };

  return (
    <div style={{maxWidth:"400px",margin:"80px auto",padding:"40px",boxShadow:"0 2px 16px rgba(0,0,0,0.1)",borderRadius:"8px"}}>
      <h2 style={{marginBottom:"24px",textAlign:"center"}}>Login to ShopSphere</h2>
      {error && <p style={{color:"red",marginBottom:"16px"}}>{error}</p>}
      <form onSubmit={handleSubmit}>
        <div style={{marginBottom:"16px"}}>
          <label>Email</label>
          <input type="email" value={email} onChange={e=>setEmail(e.target.value)}
            style={{display:"block",width:"100%",padding:"8px",marginTop:"4px",border:"1px solid #ddd",borderRadius:"4px"}} required />
        </div>
        <div style={{marginBottom:"24px"}}>
          <label>Password</label>
          <input type="password" value={password} onChange={e=>setPassword(e.target.value)}
            style={{display:"block",width:"100%",padding:"8px",marginTop:"4px",border:"1px solid #ddd",borderRadius:"4px"}} required />
        </div>
        <button type="submit" style={{width:"100%",padding:"10px",background:"#6c63ff",color:"white",border:"none",borderRadius:"4px",cursor:"pointer",fontSize:"16px"}}>
          Login
        </button>
      </form>
      <p style={{marginTop:"16px",textAlign:"center"}}>Don't have an account? <Link to="/register">Register</Link></p>
    </div>
  );
};
export default LoginPage;
