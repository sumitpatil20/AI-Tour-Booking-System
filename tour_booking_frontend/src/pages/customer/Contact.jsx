import React, { useState } from "react";
import axios from "axios";
import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";
const Contact = () => {
  const [contact, setContact] = useState({
    name: "",
    email: "",
    mobile: "",
    message: "",
  });

  const handleChange = (e) => {
    setContact({
      ...contact,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    console.log("Sending Data:", contact);

    try {
      const response = await axios.post(
        "http://localhost:8080/tour/contact",
        contact,
        {
          headers: {
            "Content-Type": "application/json",
          },
        },
      );

      console.log("Success:", response.data);

      alert("Message sent successfully!");

      setContact({
        name: "",
        email: "",
        mobile: "",
        message: "",
      });
    } catch (error) {
      console.error("Error:", error);

      if (error.response) {
        console.log(error.response.data);
        console.log(error.response.status);
      }

      alert("Failed to send message");
    }
  };

  return (
    <>
      <Navbar />

      <div className="container mt-5 mb-5">
        <div className="card shadow">
          <div className="card-header bg-primary text-white">
            <h3 className="mb-0">Contact Us</h3>
          </div>

          <div className="card-body">
            <form onSubmit={handleSubmit}>
              <div className="mb-3">
                <label>Name</label>
                <input
                  type="text"
                  className="form-control"
                  name="name"
                  value={contact.name}
                  onChange={handleChange}
                  required
                />
              </div>

              <div className="mb-3">
                <label>Email</label>
                <input
                  type="email"
                  className="form-control"
                  name="email"
                  value={contact.email}
                  onChange={handleChange}
                  required
                />
              </div>

              <div className="mb-3">
                <label>Mobile</label>
                <input
                  type="text"
                  className="form-control"
                  name="mobile"
                  value={contact.mobile}
                  onChange={handleChange}
                  required
                />
              </div>

              <div className="mb-3">
                <label>Message</label>
                <textarea
                  className="form-control"
                  rows="5"
                  name="message"
                  value={contact.message}
                  onChange={handleChange}
                  required
                />
              </div>

              <button type="submit" className="btn btn-primary">
                Send Message
              </button>
            </form>
          </div>
        </div>
      </div>
      <Footer />
    </>
  );
};

export default Contact;
