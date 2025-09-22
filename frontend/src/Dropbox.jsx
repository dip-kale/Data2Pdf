import React, { useRef, useState } from 'react'
import axios from 'axios'

function Dropbox() {
  const [dragActive, setDragActive] = useState(false)
  const [fileName, setFileName] = useState('')
  const inputRef = useRef(null)

  const uploadFile = async (file) => {
    const formData = new FormData()
    formData.append('file', file)

    try {
      const response = await axios.post('http://localhost:8080/file/upload', formData, {
        headers: {
          'Content-Type': 'multipart/form-data',
        },
      })
      // Optionally handle response
      console.log('Upload success:', response.data)
    } catch (error) {
      console.error('Upload error:', error)
    }
  }

  const handleDrag = (e) => {
    e.preventDefault()
    e.stopPropagation()
    if (e.type === 'dragenter' || e.type === 'dragover') {
      setDragActive(true)
    } else if (e.type === 'dragleave') {
      setDragActive(false)
    }
  }

  const handleDrop = (e) => {
    e.preventDefault()
    e.stopPropagation()
    setDragActive(false)
    if (e.dataTransfer.files && e.dataTransfer.files[0]) {
      setFileName(e.dataTransfer.files[0].name)
      uploadFile(e.dataTransfer.files[0])
    }
  }

  const handleChange = (e) => {
    if (e.target.files && e.target.files[0]) {
      setFileName(e.target.files[0].name)
      uploadFile(e.target.files[0])
    }
  }

  const handleClick = () => {
    inputRef.current.click()
  }

  return (
    <div className="flex flex-col items-center justify-center bg-gray-100">
      <div
        className={`w-full max-w-md p-8 rounded-lg border-2 border-dashed transition-colors duration-200
          ${dragActive ? 'border-blue-500 bg-blue-50' : 'border-gray-300 bg-white'}
        `}
        onDragEnter={handleDrag}
        onDragOver={handleDrag}
        onDragLeave={handleDrag}
        onDrop={handleDrop}
        onClick={handleClick}
        style={{ cursor: 'pointer' }}
      >
        <input
          ref={inputRef}
          type="file"
          accept=".csv, application/vnd.openxmlformats-officedocument.spreadsheetml.sheet, application/vnd.ms-excel"
          className="hidden"
          onChange={handleChange}
        />
        <div className="flex flex-col items-center justify-center space-y-4">
          <svg className="w-12 h-12 text-blue-400" fill="none" stroke="currentColor" strokeWidth="2" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" d="M7 16v-4a4 4 0 018 0v4m-4 4v-4m0 0V4m0 8l-4-4m4 4l4-4" />
          </svg>
          <p className="text-gray-700 text-lg font-semibold">
            Drop CSV File here
          </p>
          <p className="text-gray-500 text-sm">or click to select a file</p>
          {fileName && (
            <div className="mt-2 text-green-600 font-medium">
              Selected: {fileName}
            </div>
          )}
        </div>
      </div>
    </div>
  )
}

export default Dropbox