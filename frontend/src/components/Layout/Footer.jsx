import React from 'react';

const Footer = () => {
  return (
    <footer className="bg-gray-800 text-white py-6 mt-auto">
      <div className="container mx-auto px-4 text-center">
        <div className="mb-4">
          <p className="text-sm">
            © 2024 Campus Lost & Found. All rights reserved.
          </p>
        </div>
        
        <div className="text-sm text-gray-400">
          <p>Contact us: support@campuslostfound.com | (555) 123-4567</p>
          <p>Campus Security Office - Building A, Room 101</p>
        </div>
      </div>
    </footer>
  );
};

export default Footer;