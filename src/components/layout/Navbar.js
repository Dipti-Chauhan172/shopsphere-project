// src/components/layout/Navbar.js
import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { FiShoppingCart, FiHeart, FiUser, FiBell, FiSearch, FiMenu, FiX, FiLogOut } from "react-icons/fi";
import { MdAdminPanelSettings } from "react-icons/md";
import { useAuth } from "../../context/AuthContext";
import { useCart } from "../../context/CartContext";
import { useSocket } from "../../context/SocketContext";

const Navbar = () => {
  const { user, isAuthenticated, isAdmin, logout } = useAuth();
  const { cartCount } = useCart();
  const { unreadCount, markAllRead, notifications } = useSocket() || {};
  const navigate = useNavigate();

  const [menuOpen,   setMenuOpen]   = useState(false);
  const [searchOpen, setSearchOpen] = useState(false);
  const [keyword,    setKeyword]    = useState("");
  const [showNotifs, setShowNotifs] = useState(false);
  const [showUser,   setShowUser]   = useState(false);

  const handleSearch = (e) => {
    e.preventDefault();
    if (keyword.trim()) {
      navigate(`/products?keyword=${encodeURIComponent(keyword)}`);
      setSearchOpen(false);
      setKeyword("");
    }
  };

  const handleLogout = () => {
    logout();
    navigate("/");
    setShowUser(false);
  };

  return (
    <nav className="bg-white shadow-md sticky top-0 z-50">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex items-center justify-between h-16">

          {/* Logo */}
          <Link to="/" className="text-2xl font-bold text-orange-500 flex items-center gap-1">
            🛒 ShopSphere
          </Link>

          {/* Desktop Nav Links */}
          <div className="hidden md:flex items-center gap-6 text-sm font-medium text-gray-600">
            <Link to="/products" className="hover:text-orange-500 transition">Products</Link>
            <Link to="/products?category=Electronics" className="hover:text-orange-500 transition">Electronics</Link>
            <Link to="/products?category=Fashion" className="hover:text-orange-500 transition">Fashion</Link>
          </div>

          {/* Search Bar */}
          <form onSubmit={handleSearch} className="hidden md:flex items-center bg-gray-100 rounded-full px-4 py-2 w-64">
            <FiSearch className="text-gray-400 mr-2" />
            <input
              type="text"
              placeholder="Search products..."
              value={keyword}
              onChange={(e) => setKeyword(e.target.value)}
              className="bg-transparent outline-none text-sm w-full"
            />
          </form>

          {/* Right Icons */}
          <div className="flex items-center gap-3">

            {/* Search (mobile) */}
            <button className="md:hidden" onClick={() => setSearchOpen(!searchOpen)}>
              <FiSearch size={20} />
            </button>

            {isAuthenticated ? (
              <>
                {/* Cart */}
                <Link to="/cart" className="relative">
                  <FiShoppingCart size={22} className="text-gray-600 hover:text-orange-500" />
                  {cartCount > 0 && (
                    <span className="absolute -top-2 -right-2 bg-orange-500 text-white text-xs rounded-full w-5 h-5 flex items-center justify-center">
                      {cartCount > 9 ? "9+" : cartCount}
                    </span>
                  )}
                </Link>

                {/* Wishlist */}
                <Link to="/wishlist">
                  <FiHeart size={22} className="text-gray-600 hover:text-red-500" />
                </Link>

                {/* Notifications */}
                <div className="relative">
                  <button onClick={() => { setShowNotifs(!showNotifs); markAllRead?.(); }} className="relative">
                    <FiBell size={22} className="text-gray-600 hover:text-orange-500" />
                    {unreadCount > 0 && (
                      <span className="absolute -top-2 -right-2 bg-red-500 text-white text-xs rounded-full w-5 h-5 flex items-center justify-center">
                        {unreadCount}
                      </span>
                    )}
                  </button>
                  {showNotifs && (
                    <div className="absolute right-0 mt-2 w-80 bg-white shadow-xl rounded-xl border z-50 max-h-96 overflow-y-auto">
                      <div className="p-3 font-semibold border-b text-sm">Notifications</div>
                      {(notifications?.length === 0) ? (
                        <p className="p-4 text-gray-500 text-sm text-center">No notifications</p>
                      ) : (
                        notifications?.slice(0, 10).map((n) => (
                          <div key={n.id} className={`p-3 border-b text-sm ${!n.read ? "bg-orange-50" : ""}`}>
                            <p className="font-medium">{n.title}</p>
                            <p className="text-gray-500 text-xs">{n.body}</p>
                          </div>
                        ))
                      )}
                    </div>
                  )}
                </div>

                {/* Admin */}
                {isAdmin && (
                  <Link to="/admin" title="Admin Panel">
                    <MdAdminPanelSettings size={24} className="text-purple-600 hover:text-purple-800" />
                  </Link>
                )}

                {/* User Menu */}
                <div className="relative">
                  <button onClick={() => setShowUser(!showUser)} className="flex items-center gap-2">
                    <div className="w-8 h-8 rounded-full bg-orange-100 flex items-center justify-center text-orange-600 font-bold text-sm">
                      {user?.name?.charAt(0).toUpperCase()}
                    </div>
                  </button>
                  {showUser && (
                    <div className="absolute right-0 mt-2 w-48 bg-white shadow-xl rounded-xl border z-50">
                      <div className="p-3 border-b">
                        <p className="font-semibold text-sm">{user?.name}</p>
                        <p className="text-gray-400 text-xs">{user?.email}</p>
                      </div>
                      <Link to="/profile"  onClick={() => setShowUser(false)} className="flex items-center gap-2 px-4 py-2 text-sm hover:bg-gray-50"><FiUser size={14} /> Profile</Link>
                      <Link to="/orders"   onClick={() => setShowUser(false)} className="flex items-center gap-2 px-4 py-2 text-sm hover:bg-gray-50">📦 My Orders</Link>
                      <Link to="/wishlist" onClick={() => setShowUser(false)} className="flex items-center gap-2 px-4 py-2 text-sm hover:bg-gray-50"><FiHeart size={14} /> Wishlist</Link>
                      <button onClick={handleLogout} className="flex items-center gap-2 px-4 py-2 text-sm text-red-500 hover:bg-red-50 w-full"><FiLogOut size={14} /> Logout</button>
                    </div>
                  )}
                </div>
              </>
            ) : (
              <div className="flex gap-2">
                <Link to="/login"    className="px-4 py-1.5 text-sm border border-orange-500 text-orange-500 rounded-full hover:bg-orange-50">Login</Link>
                <Link to="/register" className="px-4 py-1.5 text-sm bg-orange-500 text-white rounded-full hover:bg-orange-600">Sign Up</Link>
              </div>
            )}

            {/* Mobile Menu Toggle */}
            <button className="md:hidden" onClick={() => setMenuOpen(!menuOpen)}>
              {menuOpen ? <FiX size={22} /> : <FiMenu size={22} />}
            </button>
          </div>
        </div>

        {/* Mobile Search */}
        {searchOpen && (
          <form onSubmit={handleSearch} className="md:hidden pb-3">
            <input
              type="text"
              placeholder="Search products..."
              value={keyword}
              onChange={(e) => setKeyword(e.target.value)}
              className="w-full border rounded-full px-4 py-2 text-sm outline-none"
            />
          </form>
        )}

        {/* Mobile Menu */}
        {menuOpen && (
          <div className="md:hidden border-t py-3 space-y-2">
            <Link to="/products"                       className="block px-4 py-2 text-sm hover:bg-gray-50">Products</Link>
            <Link to="/products?category=Electronics"  className="block px-4 py-2 text-sm hover:bg-gray-50">Electronics</Link>
            <Link to="/products?category=Fashion"      className="block px-4 py-2 text-sm hover:bg-gray-50">Fashion</Link>
          </div>
        )}
      </div>
    </nav>
  );
};

export default Navbar;
