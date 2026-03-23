import React, { useState } from "react";
import { useAuth } from "../context/AuthContext";
import { useNavigate, Link } from "react-router-dom";

const RegisterPage = () => {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({name:"",email:"",password:"",phone:""});
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    try {
      await register(form);
      navigate("/");
    } catch (err) {
      setError(err.message || "Registration failed");
    }
  };

  return (
    <div style={{maxWidth:"400px",margin:"80px auto",padding:"40px",boxShadow:"0 2px 16px rgba(0,0,0,0.1)",borderRadius:"8px"}}>
      <h2 style={{marginBottom:"24px",textAlign:"center"}}>Create Account</h2>
      {error && <p style={{color:"red",marginBottom:"16px"}}>{error}</p>}
      <form onSubmit={handleSubmit}>
        {["name","email","phone"].map(field => (
          <div key={field} style={{marginBottom:"16px"}}>
            <label style={{textTransform:"capitalize"}}>{field}</label>
            <input type={field==="email"?"email":"text"} value={form[field]}
              onChange={e=>setForm({...form,[field]:e.target.value})}
              style={{display:"block",width:"100%",padding:"8px",marginTop:"4px",border:"1px solid #ddd",borderRadius:"4px"}}
              required={field!=="phone"} />
          </div>
        ))}
        <div style={{marginBottom:"24px"}}>
          <label>Password</label>
          <input type="password" value={form.password} onChange={e=>setForm({...form,password:e.target.value})}
            style={{display:"block",width:"100%",padding:"8px",marginTop:"4px",border:"1px solid #ddd",borderRadius:"4px"}} required />
        </div>
        <button type="submit" style={{width:"100%",padding:"10px",background:"#6c63ff",color:"white",border:"none",borderRadius:"4px",cursor:"pointer",fontSize:"16px"}}>
          Register
        </button>
      </form>
      <p style={{marginTop:"16px",textAlign:"center"}}>Already have an account? <Link to="/login">Login</Link></p>
    </div>
  );
};
export default RegisterPage;
