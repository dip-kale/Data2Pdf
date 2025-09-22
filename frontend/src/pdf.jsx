import React from 'react'

function Pdf() {
  const handleOpenPdf = () => {
    window.open('http://localhost:8080/openpdf/employee', '_blank')
  }

  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-gray-100">
      <h2 className="text-2xl font-bold mb-6">Your PDF is ready!</h2>
      <button
        onClick={handleOpenPdf}
        className="px-6 py-2 bg-blue-600 text-white font-semibold rounded-lg shadow hover:bg-blue-700 transition-colors duration-200"
      >
        Open PDF
      </button>
    </div>
  )
}

export default Pdf