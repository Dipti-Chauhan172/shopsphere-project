import React from "react";
import { useLocation } from "react-router-dom";

const productsData = [
  // Electronics
  { id: 1, name: "Laptop", price: 50000, category: "Electronics", image: "https://via.placeholder.com/200?text=Laptop" },
  { id: 2, name: "Mobile", price: 20000, category: "Electronics", image: "https://via.placeholder.com/200?text=Mobile" },
  { id: 3, name: "Headphones", price: 3000, category: "Electronics", image: "https://via.placeholder.com/200?text=Headphones" },
  { id: 4, name: "Smart Watch", price: 7000, category: "Electronics", image: "https://via.placeholder.com/200?text=Watch" },

  // Fashion
  { id: 5, name: "T-Shirt", price: 800, category: "Fashion", image: "https://via.placeholder.com/200?text=T-Shirt" },
  { id: 6, name: "Jeans", price: 1500, category: "Fashion", image: "https://via.placeholder.com/200?text=Jeans" },
  { id: 7, name: "Shoes", price: 2500, category: "Fashion", image: "https://via.placeholder.com/200?text=Shoes" },
  { id: 8, name: "Jacket", price: 3500, category: "Fashion", image: "https://via.placeholder.com/200?text=Jacket" },

  // Home
  { id: 9, name: "Sofa", price: 12000, category: "Home", image: "https://via.placeholder.com/200?text=Sofa" },
  { id: 10, name: "Chair", price: 3000, category: "Home", image: "https://via.placeholder.com/200?text=Chair" },
  { id: 11, name: "Table", price: 5000, category: "Home", image: "https://via.placeholder.com/200?text=Table" },
  { id: 12, name: "Bed", price: 15000, category: "Home", image: "https://via.placeholder.com/200?text=Bed" },

  // Sports
  { id: 13, name: "Football", price: 700, category: "Sports", image: "https://via.placeholder.com/200?text=Football" },
  { id: 14, name: "Bat", price: 1200, category: "Sports", image: "https://via.placeholder.com/200?text=Bat" },
  { id: 15, name: "Tennis Racket", price: 2500, category: "Sports", image: "https://via.placeholder.com/200?text=Racket" },

  // Books
  { id: 16, name: "Novel", price: 400, category: "Books", image: "https://via.placeholder.com/200?text=Book" },
  { id: 17, name: "Comics", price: 300, category: "Books", image: "https://via.placeholder.com/200?text=Comics" },

  // Health
  { id: 18, name: "Vitamins", price: 600, category: "Health", image: "https://via.placeholder.com/200?text=Vitamins" },

  // Beauty
  { id: 19, name: "Lipstick", price: 900, category: "Beauty", image: "https://via.placeholder.com/200?text=Lipstick" },

  // Grocery
  { id: 20, name: "Vegetables", price: 200, category: "Grocery", image: "https://via.placeholder.com/200?text=Veggies" },
];

const ProductsPage = () => {
  const location = useLocation();
  const query = new URLSearchParams(location.search);
  const category = query.get("category");

  const filteredProducts = category
    ? productsData.filter((p) => p.category === category)
    : productsData;

  return (
    <div className="p-6 bg-gray-50 min-h-screen">
      
      <h2 className="text-2xl font-bold mb-4">
        Products {category && `- ${category}`}
      </h2>

      <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
        
        {filteredProducts.map((product) => (
          <div
            key={product.id}
            className="bg-white p-4 rounded-xl shadow hover:shadow-lg transition"
          >
            <img
              src={product.image}
              alt={product.name}
              className="h-40 w-full object-cover rounded mb-3"
            />

            <h3 className="font-semibold text-lg">{product.name}</h3>
            <p className="text-orange-500 font-bold">₹{product.price}</p>

            <button className="mt-3 w-full bg-orange-500 text-white py-2 rounded hover:bg-orange-600">
              Add to Cart
            </button>
          </div>
        ))}

      </div>
    </div>
  );
};

export default ProductsPage;