import React from 'react'
import Dropbox from './Dropbox'

function Csv() {
  return (
    <div className="min-h-screen flex flex-col items-center justify-center bg-gray-100">
      <Dropbox />
      <a
        href="/pdf"
        className="mt-8 px-6 py-2 bg-emerald-500 text-white font-semibold rounded-lg shadow hover:bg-emerald-600 transition-colors duration-200"
      >
        Click here to Download PDF
      </a>
    </div>
  )
}

export default Csv