import React from 'react';

const ItemCard = ({ item }) => {
  return (
    <div className="bg-white rounded-lg shadow-md p-4 mb-4">
      <h3 className="text-lg font-semibold mb-2">{item.title}</h3>
      <p className="text-gray-600 mb-2">{item.description}</p>
      <div className="flex justify-between items-center text-sm text-gray-500">
        <span>Location: {item.location}</span>
        <span className={`px-2 py-1 rounded ${
          item.status === 'LOST' ? 'bg-red-100 text-red-800' :
          item.status === 'FOUND' ? 'bg-green-100 text-green-800' :
          'bg-blue-100 text-blue-800'
        }`}>
          {item.status}
        </span>
      </div>
      {item.photoUrl && (
        <img src={item.photoUrl} alt={item.title} className="w-full h-32 object-cover mt-2 rounded" />
      )}
    </div>
  );
};

export default ItemCard;