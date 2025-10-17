import React, { useState, useEffect } from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import Navbar from './components/Layout/Navbar';
import Footer from './components/Layout/Footer';
import ItemList from './components/Items/ItemList';
import PostItemForm from './components/Items/PostItemForm';
import LoginForm from './components/Auth/LoginForm';
import RegisterForm from './components/Auth/RegisterForm';
import { api } from './services/api';

const App = () => {
  const [user, setUser] = useState(null);
  const [items, setItems] = useState([]);

  useEffect(() => {
    fetchItems();
  }, []);

  const fetchItems = async () => {
    try {
      const data = await api.getItems();
      setItems(data);
    } catch (error) {
      console.error('Failed to fetch items:', error);
    }
  };

  const handleLogin = (userData) => {
    setUser(userData);
  };

  const handleLogout = () => {
    setUser(null);
  };

  return (
    <BrowserRouter>
      <div className="min-h-screen flex flex-col bg-gray-100">
        <Navbar user={user} onLogout={handleLogout} />
        
        <main className="flex-1 container mx-auto px-4 py-8">
          <Routes>
            <Route 
              path="/" 
              element={<ItemList items={items} />} 
            />
            <Route 
              path="/post-item" 
              element={<PostItemForm onItemCreated={fetchItems} />} 
            />
            <Route 
              path="/login" 
              element={<LoginForm onLogin={handleLogin} />} 
            />
            <Route 
              path="/register" 
              element={<RegisterForm onRegister={handleLogin} />} 
            />
          </Routes>
        </main>
        
        <Footer />
      </div>
    </BrowserRouter>
  );
};

export default App;