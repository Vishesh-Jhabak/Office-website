import React from 'react'

export default function Home(){
  return (
    <div className="container mx-auto px-4 py-12">
      <section className="grid md:grid-cols-2 gap-8 items-center">
        <div>
          <h1 className="text-5xl font-extrabold mb-4 text-slate-900">Vishesh & Associates</h1>
          <p className="mb-6 text-lg">Trusted Chartered Accountants delivering taxation, compliance and advisory services to help businesses grow.</p>
          <div className="space-x-3">
            <a href="/contact" className="inline-block bg-gradient-to-r from-rose-500 to-orange-400 text-white px-6 py-3 rounded shadow">Book Appointment</a>
            <a href="/services" className="inline-block border border-rose-400 text-rose-600 px-6 py-3 rounded shadow-sm">Our Services</a>
          </div>
        </div>
        <div>
          <div className="bg-white p-6 rounded shadow">
            <h3 className="font-semibold mb-3">Key Statistics</h3>
            <div className="grid grid-cols-2 gap-4">
              <div className="p-4 rounded stat-badge">Clients<br/><strong>1200+</strong></div>
              <div className="p-4 rounded bg-indigo-50">Years<br/><strong>15</strong></div>
              <div className="p-4 rounded bg-amber-50">Revenue<br/><strong>₹5Cr+</strong></div>
              <div className="p-4 rounded bg-emerald-50">Professionals<br/><strong>20</strong></div>
            </div>
          </div>
        </div>
      </section>

      <section className="mt-12">
        <h2 className="text-2xl font-bold mb-4">Services Overview</h2>
        <div className="grid md:grid-cols-3 gap-6">
          <div className="p-6 bg-white rounded shadow">
            <h4 className="font-semibold">Income Tax Filing</h4>
            <p className="mt-2 text-sm">Personal and corporate ITR preparation and filing.</p>
          </div>
          <div className="p-6 bg-white rounded shadow">
            <h4 className="font-semibold">GST Registration</h4>
            <p className="mt-2 text-sm">End-to-end GST registration and advisory.</p>
          </div>
          <div className="p-6 bg-white rounded shadow">
            <h4 className="font-semibold">Audit & Assurance</h4>
            <p className="mt-2 text-sm">Statutory audits and assurance services.</p>
          </div>
        </div>
      </section>

      <section className="mt-12">
        <h2 className="text-2xl font-bold mb-4">Testimonials</h2>
        <div className="grid md:grid-cols-3 gap-6">
          <blockquote className="p-6 bg-white rounded shadow">"Excellent service and timely filings."<div className="mt-3 text-sm">— Client A</div></blockquote>
          <blockquote className="p-6 bg-white rounded shadow">"Professional team and great support."<div className="mt-3 text-sm">— Client B</div></blockquote>
          <blockquote className="p-6 bg-white rounded shadow">"Helped our startup with compliance from day one."<div className="mt-3 text-sm">— Client C</div></blockquote>
        </div>
      </section>
    </div>
  )
}
