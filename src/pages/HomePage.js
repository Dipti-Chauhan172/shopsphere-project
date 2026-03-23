// src/pages/HomePage.js
import React, { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { productAPI } from "../services/api";
import ProductCard from "../components/product/ProductCard";
import { FiArrowRight } from "react-icons/fi";

const CATEGORIES = [
  { name: "Electronics",  icon: "💻", color: "bg-blue-50 text-blue-600" },
  { name: "Fashion",      icon: "👕", color: "bg-pink-50 text-pink-600" },
  { name: "Home",         icon: "🏠", color: "bg-yellow-50 text-yellow-600" },
  { name: "Sports",       icon: "⚽", color: "bg-green-50 text-green-600" },
  { name: "Books",        icon: "📚", color: "bg-purple-50 text-purple-600" },
  { name: "Health",       icon: "💊", color: "bg-red-50 text-red-600" },
  { name: "Beauty",       icon: "💄", color: "bg-rose-50 text-rose-600" },
  { name: "Grocery",      icon: "🥦", color: "bg-emerald-50 text-emerald-600" },
];

const HomePage = () => {
  const [featured, setFeatured] = useState([]);
  const [loading,  setLoading]  = useState(true);
  const [search,   setSearch]   = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    productAPI.getFeatured()
      .then(res => setFeatured(res.data.data || []))
      .catch(console.error)
      .finally(() => setLoading(false));
  }, []);

  const handleSearch = (e) => {
    e.preventDefault();
    if (search.trim()) navigate(`/products?keyword=${encodeURIComponent(search)}`);
  };

  return (
    <div className="bg-gray-50 min-h-screen">

      {/* ── Hero ─────────────────────────────────────────── */}
      <section className="bg-gradient-to-r from-orange-500 to-orange-600 text-white py-20 px-4">
        <div className="max-w-4xl mx-auto text-center">
          <h1 className="text-4xl md:text-5xl font-extrabold mb-4 leading-tight">
            Welcome to <span className="text-yellow-300">ShopSphere</span> 🛒
          </h1>
          <p className="text-orange-100 text-lg mb-8">
            AI-powered shopping with real-time deals, smart recommendations & instant delivery
          </p>
          <form onSubmit={handleSearch} className="flex max-w-xl mx-auto">
            <input
              type="text"
              placeholder="Search for products, brands..."
              value={search}
              onChange={(e) => setSearch(e.target.value)}
              className="flex-1 rounded-l-full px-6 py-3 text-gray-800 outline-none text-sm"
            />
            <button type="submit" className="bg-yellow-400 text-gray-900 font-semibold px-6 py-3 rounded-r-full hover:bg-yellow-500 transition text-sm">
              Search
            </button>
          </form>
        </div>
      </section>

      {/* ── Categories ───────────────────────────────────── */}
      <section className="max-w-7xl mx-auto px-4 py-12">
        <h2 className="text-2xl font-bold text-gray-800 mb-6">Shop by Category</h2>
        <div className="grid grid-cols-4 sm:grid-cols-8 gap-4">
          {CATEGORIES.map(cat => (
            <Link
              key={cat.name}
              to={`/products?category=${cat.name}`}
              className={`${cat.color} rounded-2xl p-4 flex flex-col items-center gap-2 hover:scale-105 transition-transform text-center`}
            >
              <span className="text-3xl">{cat.icon}</span>
              <span className="text-xs font-semibold">{cat.name}</span>
            </Link>
          ))}
        </div>
      </section>

      {/* ── AI Health Banner ─────────────────────────────── */}
      <section className="max-w-7xl mx-auto px-4 pb-8">
        <div className="bg-gradient-to-r from-green-500 to-emerald-600 rounded-2xl p-6 text-white flex items-center justify-between">
          <div>
            <h3 className="text-xl font-bold mb-1">🤖 AI Smart Health Shopping</h3>
            <p className="text-green-100 text-sm">Set your health profile and get personalized product recommendations</p>
          </div>
          <Link
            to="/profile"
            className="bg-white text-green-600 font-semibold px-5 py-2 rounded-full text-sm hover:bg-green-50 whitespace-nowrap"
          >
            Setup Profile →
          </Link>
        </div>
      </section>

      {/* ── Featured Products ────────────────────────────── */}
      <section className="max-w-7xl mx-auto px-4 pb-16">
        <div className="flex items-center justify-between mb-6">
          <h2 className="text-2xl font-bold text-gray-800">⭐ Featured Products</h2>
          <Link to="/products" className="text-orange-500 hover:text-orange-600 flex items-center gap-1 text-sm font-medium">
            View All <FiArrowRight />
          </Link>
        </div>

        {loading ? (
          <div className="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-4 gap-4">
            {[...Array(8)].map((_, i) => (
              <div key={i} className="bg-white rounded-2xl h-72 animate-pulse" />
            ))}
          </div>
        ) : featured.length > 0 ? (
          <div className="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-4 gap-4">
            {featured.map(product => (
              <ProductCard key={product.id} product={product} />
            ))}
          </div>
        ) : (
          <div className="text-center py-16 text-gray-400">
            <p className="text-5xl mb-4">🛍️</p>
            <p>No featured products yet. Check back soon!</p>
          </div>
        )}
      </section>
    </div>
  );
};

export default HomePage;
