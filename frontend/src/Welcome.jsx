import React from "react";


function Welcome() {
  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-gray-100">
      {/* Notice: we just use /pro.png since it's in public folder */}
      <img src="/pro.png" alt="Welcome Banner" className="w-200 mb-6" />
      
      <h1 className="text-3xl font-bold">Welcome to Data2PDF</h1>
      <p className="text-gray-600">Get started by uploading a file below.</p>

        <a
            href="/csv"
            className="bg-emerald-400 text-white-600 px-4 py-2 rounded hover:bg-blue-100 transition font-medium"
          >
            Click here to Upload
          </a>
    </div>
  )
}

export default Welcome