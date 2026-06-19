import React from 'react'
import { Link } from 'react-router-dom'

export default function Navbar(){
  return (
    <header className="bg-gradient-to-r from-indigo-600 via-teal-500 to-emerald-400 shadow-lg">
      <div className="container mx-auto px-4 py-4 flex items-center justify-between">
        <Link to="/" className="text-2xl font-extrabold text-white tracking-wide">Vishesh & Associates</Link>
        <nav className="space-x-4">
          <Link to="/" className="text-white/90 hover:text-white px-3 py-2 rounded-md hover:bg-white/10">Home</Link>
          <Link to="/about" className="text-white/90 hover:text-white px-3 py-2 rounded-md hover:bg-white/10">About</Link>
          <Link to="/services" className="text-white/90 hover:text-white px-3 py-2 rounded-md hover:bg-white/10">Services</Link>
          <Link to="/contact" className="text-white/90 hover:text-white px-3 py-2 rounded-md hover:bg-white/10">Contact</Link>
        </nav>
      </div>
    </header>
  )
}
