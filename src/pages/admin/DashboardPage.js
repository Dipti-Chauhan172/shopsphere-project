// src/pages/admin/DashboardPage.js
import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { adminAPI } from "../../services/api";
import { FiUsers, FiPackage, FiShoppingBag, FiDollarSign, FiTrendingUp, FiClock } from "react-icons/fi";

const StatCard = ({ icon: Icon, label, value, color, bgColor }) => (
  <div className={`${bgColor} rounded-2xl p-6 flex items-center gap-4`}>
    <div className={`${color} text-white rounded-xl p-3`}>
      <Icon size={24} />
    </div>
    <div>
      <p className="text-sm text-gray-500 font-medium">{label}</p>
      <p className="text-2xl font-bold text-gray-800">{value}</p>
    </div>
  </div>
);

const AdminDashboard = () => {
  const [stats,    setStats]    = useState(null);
  const [orders,   setOrders]   = useState([]);
  const [loading,  setLoading]  = useState(true);

  useEffect(() => {
    Promise.all([adminAPI.getDashboard(), adminAPI.getAllOrders()])
      .then(([statsRes, ordersRes]) => {
        setStats(statsRes.data.data);
        setOrders((ordersRes.data.data || []).slice(0, 5));
      })
      .catch(console.error)
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <div className="flex justify-center items-center h-screen">Loading dashboard...</div>;

  return (
    <div className="min-h-screen bg-gray-50 flex">
      {/* Sidebar */}
      <aside className="w-64 bg-white shadow-sm min-h-screen p-6">
        <h1 className="text-xl font-bold text-orange-500 mb-8">🛒 ShopSphere Admin</h1>
        <nav className="space-y-1">
          {[
            { to: "/admin",          icon: "📊", label: "Dashboard" },
            { to: "/admin/products", icon: "📦", label: "Products" },
            { to: "/admin/orders",   icon: "🛍️", label: "Orders" },
            { to: "/admin/users",    icon: "👥", label: "Users" },
            { to: "/",               icon: "🏠", label: "View Store" },
          ].map(item => (
            <Link key={item.to} to={item.to}
              className="flex items-center gap-3 px-4 py-2.5 rounded-xl text-gray-600 hover:bg-orange-50 hover:text-orange-600 text-sm font-medium transition">
              <span>{item.icon}</span> {item.label}
            </Link>
          ))}
        </nav>
      </aside>

      {/* Main */}
      <main className="flex-1 p-8">
        <h2 className="text-2xl font-bold text-gray-800 mb-8">Dashboard Overview</h2>

        {/* Stats Grid */}
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
          <StatCard icon={FiUsers}     label="Total Users"    value={stats?.totalUsers || 0}    color="bg-blue-500"   bgColor="bg-blue-50" />
          <StatCard icon={FiPackage}   label="Products"       value={stats?.totalProducts || 0} color="bg-purple-500" bgColor="bg-purple-50" />
          <StatCard icon={FiShoppingBag} label="Total Orders" value={stats?.totalOrders || 0}   color="bg-orange-500" bgColor="bg-orange-50" />
          <StatCard icon={FiDollarSign} label="Revenue"       value={`₹${(stats?.revenue || 0).toLocaleString()}`} color="bg-green-500" bgColor="bg-green-50" />
        </div>

        {/* Secondary Stats */}
        <div className="grid grid-cols-2 gap-6 mb-8">
          <div className="bg-white rounded-2xl p-6 shadow-sm">
            <div className="flex items-center gap-2 mb-2 text-yellow-600"><FiClock /> <span className="font-semibold">Pending Orders</span></div>
            <p className="text-3xl font-bold text-gray-800">{stats?.pendingOrders || 0}</p>
          </div>
          <div className="bg-white rounded-2xl p-6 shadow-sm">
            <div className="flex items-center gap-2 mb-2 text-green-600"><FiTrendingUp /> <span className="font-semibold">Delivered Orders</span></div>
            <p className="text-3xl font-bold text-gray-800">{stats?.deliveredOrders || 0}</p>
          </div>
        </div>

        {/* Recent Orders */}
        <div className="bg-white rounded-2xl shadow-sm p-6">
          <div className="flex items-center justify-between mb-4">
            <h3 className="font-bold text-gray-800">Recent Orders</h3>
            <Link to="/admin/orders" className="text-orange-500 text-sm hover:underline">View All →</Link>
          </div>
          <div className="overflow-x-auto">
            <table className="w-full text-sm">
              <thead>
                <tr className="text-left text-gray-500 border-b">
                  <th className="pb-3">Order ID</th>
                  <th className="pb-3">Customer</th>
                  <th className="pb-3">Amount</th>
                  <th className="pb-3">Status</th>
                  <th className="pb-3">Date</th>
                </tr>
              </thead>
              <tbody>
                {orders.map(order => (
                  <tr key={order.id} className="border-b hover:bg-gray-50">
                    <td className="py-3 font-mono text-xs">{order.id?.slice(-8)}</td>
                    <td className="py-3">{order.userEmail}</td>
                    <td className="py-3 font-semibold">₹{order.totalAmount?.toLocaleString()}</td>
                    <td className="py-3">
                      <span className={`px-2 py-1 rounded-full text-xs font-semibold ${
                        order.orderStatus === "DELIVERED" ? "bg-green-100 text-green-700" :
                        order.orderStatus === "PENDING"   ? "bg-yellow-100 text-yellow-700" :
                        order.orderStatus === "SHIPPED"   ? "bg-blue-100 text-blue-700" :
                        "bg-gray-100 text-gray-700"
                      }`}>
                        {order.orderStatus}
                      </span>
                    </td>
                    <td className="py-3 text-gray-400 text-xs">
                      {new Date(order.createdAt).toLocaleDateString()}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
            {orders.length === 0 && <p className="text-center py-6 text-gray-400">No orders yet</p>}
          </div>
        </div>
      </main>
    </div>
  );
};

export default AdminDashboard;
