// src/components/product/ProductCard.js
import React from "react";
import { Link } from "react-router-dom";
import { FiHeart, FiShoppingCart, FiStar } from "react-icons/fi";
import { useCart } from "../../context/CartContext";
import { wishlistAPI } from "../../services/api";
import { useAuth } from "../../context/AuthContext";
import { toast } from "react-toastify";

const ProductCard = ({ product }) => {
  const { addToCart }      = useCart();
  const { isAuthenticated } = useAuth();

  const handleAddToCart = (e) => {
    e.preventDefault();
    if (!isAuthenticated) { toast.info("Please login to add to cart"); return; }
    addToCart(product.id, 1);
  };

  const handleWishlist = async (e) => {
    e.preventDefault();
    if (!isAuthenticated) { toast.info("Please login to use wishlist"); return; }
    try {
      await wishlistAPI.toggle(product.id);
      toast.success("Wishlist updated!");
    } catch {
      toast.error("Failed to update wishlist");
    }
  };

  const discount = product.discountPrice > 0
    ? Math.round(((product.price - product.discountPrice) / product.price) * 100)
    : 0;

  const displayPrice = product.discountPrice > 0 ? product.discountPrice : product.price;

  return (
    <Link to={`/products/${product.id}`} className="group">
      <div className="bg-white rounded-2xl shadow-sm hover:shadow-md transition-all duration-300 overflow-hidden border border-gray-100">

        {/* Image */}
        <div className="relative overflow-hidden h-52 bg-gray-50">
          <img
            src={product.images?.[0] || "https://via.placeholder.com/300x200?text=No+Image"}
            alt={product.name}
            className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300"
          />
          {discount > 0 && (
            <span className="absolute top-2 left-2 bg-red-500 text-white text-xs font-bold px-2 py-1 rounded-full">
              -{discount}%
            </span>
          )}
          {product.stock === 0 && (
            <div className="absolute inset-0 bg-black/40 flex items-center justify-center">
              <span className="text-white font-semibold text-sm">Out of Stock</span>
            </div>
          )}
          <button
            onClick={handleWishlist}
            className="absolute top-2 right-2 bg-white rounded-full p-1.5 shadow opacity-0 group-hover:opacity-100 transition-opacity"
          >
            <FiHeart size={16} className="text-gray-500 hover:text-red-500" />
          </button>
        </div>

        {/* Info */}
        <div className="p-4">
          <p className="text-xs text-orange-500 font-medium mb-1 uppercase tracking-wide">{product.brand}</p>
          <h3 className="text-sm font-semibold text-gray-800 line-clamp-2 mb-2">{product.name}</h3>

          {/* Rating */}
          <div className="flex items-center gap-1 mb-3">
            <div className="flex">
              {[1,2,3,4,5].map(i => (
                <FiStar key={i} size={12} className={i <= Math.round(product.averageRating) ? "text-yellow-400 fill-yellow-400" : "text-gray-300"} />
              ))}
            </div>
            <span className="text-xs text-gray-500">({product.totalReviews})</span>
          </div>

          {/* Price + Cart */}
          <div className="flex items-center justify-between">
            <div>
              <span className="text-lg font-bold text-gray-900">₹{displayPrice.toLocaleString()}</span>
              {discount > 0 && (
                <span className="text-xs text-gray-400 line-through ml-2">₹{product.price.toLocaleString()}</span>
              )}
            </div>
            <button
              onClick={handleAddToCart}
              disabled={product.stock === 0}
              className="bg-orange-500 hover:bg-orange-600 text-white rounded-full p-2 transition disabled:opacity-50 disabled:cursor-not-allowed"
            >
              <FiShoppingCart size={16} />
            </button>
          </div>

          {/* Health Tags */}
          {product.healthTags?.length > 0 && (
            <div className="flex flex-wrap gap-1 mt-2">
              {product.healthTags.slice(0, 2).map(tag => (
                <span key={tag} className="text-xs bg-green-50 text-green-600 px-2 py-0.5 rounded-full border border-green-200">
                  🌿 {tag}
                </span>
              ))}
            </div>
          )}
        </div>
      </div>
    </Link>
  );
};

export default ProductCard;
