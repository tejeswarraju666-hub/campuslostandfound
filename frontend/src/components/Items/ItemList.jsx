import React, { useState } from 'react';
import ItemCard from './ItemCard';

const ItemList = ({ items }) => {
  const [searchTerm, setSearchTerm] = useState('');
  const [filterType, setFilterType] = useState('all');

  const filteredItems = items.filter(item => {
    const matchesSearch = item.title.toLowerCase().includes(searchTerm.toLowerCase()) ||
                         item.location.toLowerCase().includes(searchTerm.toLowerCase()) ||
                         (item.category && item.category.name.toLowerCase().includes(searchTerm.toLowerCase()));
    
    const matchesFilter = filterType === 'all' || item.status === filterType;
    
    return matchesSearch && matchesFilter;
  });

  return (
    <div className="container mx-auto px-4">
      <div className="mb-6 flex gap-4">
        <input
          type="text"
          placeholder="Search by title, location, or category..."
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
          className="flex-1 px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-500"
        />
        
        <select
          value={filterType}
          onChange={(e) => setFilterType(e.target.value)}
          className="px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-500"
        >
          <option value="all">All Items</option>
          <option value="LOST">Lost</option>
          <option value="FOUND">Found</option>
          <option value="CLAIMED">Claimed</option>
        </select>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {filteredItems.length > 0 ? (
          filteredItems.map(item => (
            <ItemCard key={item.id} item={item} />
          ))
        ) : (
          <div className="col-span-full text-center text-gray-500 py-8">
            No items found matching your criteria.
          </div>
        )}
      </div>
    </div>
  );
};

export default ItemList;