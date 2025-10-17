import React from 'react';
import { Link } from 'react-router-dom';

const Navbar = ({ user, onLogout }) => {
  return (
    <nav className="bg-blue-600 text-white shadow-lg">
      <div className="container mx-auto px-4">
        <div className="flex justify-between items-center py-4">
          <Link to="/" className="text-xl font-bold">
            Campus Lost & Found
          </Link>
          
          <div className="flex space-x-4">
            <Link 
              to="/" 
              className="hover:bg-blue-700 px-3 py-2 rounded transition-colors"
            >
              Home
            </Link>
            
            {user ? (
              <>
                <Link 
                  to="/post-item" 
                  className="hover:bg-blue-700 px-3 py-2 rounded transition-colors"
                >
                  Post Item
                </Link>
                
                {user.role === 'ADMIN' && (
                  <Link 
                    to="/admin" 
                    className="hover:bg-blue-700 px-3 py-2 rounded transition-colors"
                  >
                    Admin Panel
                  </Link>
                )}
                
                <span className="px-3 py-2 text-blue-200">
                  Welcome, {user.name}
                </span>
                
                <button 
                  onClick={onLogout}
                  className="hover:bg-blue-700 px-3 py-2 rounded transition-colors"
                >
                  Logout
                </button>
              </>
            ) : (
              <>
                <Link 
                  to="/login" 
                  className="hover:bg-blue-700 px-3 py-2 rounded transition-colors"
                >
                  Login
                </Link>
                
                <Link 
                  to="/register" 
                  className="hover:bg-blue-700 px-3 py-2 rounded transition-colors"
                >
                  Register
                </Link>
              </>
            )}
          </div>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;