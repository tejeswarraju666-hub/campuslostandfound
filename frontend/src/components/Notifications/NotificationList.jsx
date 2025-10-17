import React from 'react';

const NotificationList = ({ notifications, onMarkAsRead }) => {
  const formatTimestamp = (timestamp) => {
    return new Date(timestamp).toLocaleString();
  };

  return (
    <div className="max-w-2xl mx-auto bg-white rounded-lg shadow-md">
      <div className="p-4 border-b">
        <h2 className="text-xl font-bold">Notifications</h2>
      </div>
      
      <div className="divide-y divide-gray-200">
        {notifications.length > 0 ? (
          notifications.map(notification => (
            <div 
              key={notification.id} 
              className={`p-4 ${notification.isRead ? 'bg-white' : 'bg-blue-50 border-l-4 border-blue-500'}`}
            >
              <div className="flex justify-between items-start">
                <div className="flex-1">
                  <h3 className={`font-semibold ${notification.isRead ? 'text-gray-800' : 'text-blue-800'}`}>
                    {notification.title}
                  </h3>
                  <p className="text-gray-600 mt-1">
                    {notification.message}
                  </p>
                  <p className="text-sm text-gray-400 mt-2">
                    {formatTimestamp(notification.timestamp)}
                  </p>
                </div>
                
                {!notification.isRead && (
                  <button
                    onClick={() => onMarkAsRead(notification.id)}
                    className="ml-4 px-3 py-1 bg-blue-500 text-white text-sm rounded hover:bg-blue-600 transition-colors"
                  >
                    Mark as Read
                  </button>
                )}
              </div>
            </div>
          ))
        ) : (
          <div className="p-8 text-center text-gray-500">
            No notifications available
          </div>
        )}
      </div>
    </div>
  );
};

export default NotificationList;