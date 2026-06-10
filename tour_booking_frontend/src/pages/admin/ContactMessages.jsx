import { useEffect, useState } from "react";

import { toast } from "react-toastify";

import AdminNavbar from "../../components/admin/AdminNavbar";

import {
  getContactMessages,
  deleteContactMessage,
} from "../../services/adminService";
import Footer from "../../components/Footer";

function ContactMessages() {
  const [messages, setMessages] = useState([]);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadMessages();
  }, []);

  const loadMessages = async () => {
    try {
      const data = await getContactMessages();

      setMessages(data);
    } catch (error) {
      console.error(error);

      toast.error("Failed To Load Messages");
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    const confirmDelete = window.confirm("Delete This Message?");

    if (!confirmDelete) return;

    try {
      await deleteContactMessage(id);

      toast.success("Message Deleted");

      loadMessages();
    } catch (error) {
      console.error(error);

      toast.error("Delete Failed");
    }
  };

  if (loading) {
    return (
      <>
        <AdminNavbar />

        <div className="container mt-5">
          <h4>Loading Messages...</h4>
        </div>
      </>
    );
  }

  return (
    <>
      <AdminNavbar />

      <div className="container my-5">
        <h2 className="mb-4">Contact Messages</h2>

        {messages.length === 0 ? (
          <div className="alert alert-info">No Messages Found</div>
        ) : (
          <div className="row">
            {messages.map((message, index) => (
              <div key={index} className="col-lg-6 mb-4">
                <div className="card shadow h-100">
                  <div className="card-body">
                    <h5>{message.name}</h5>

                    <hr />

                    <p>
                      <strong>Email:</strong> {message.email}
                    </p>

                    <p>
                      <strong>Mobile:</strong> {message.mobile}
                    </p>

                    <p>
                      <strong>Message:</strong>
                    </p>

                    <div className="border rounded p-3 bg-light">
                      {message.message}
                    </div>

                    <button
                      className="btn btn-danger mt-3"
                      onClick={() => handleDelete(message.contactId)}
                    >
                      Delete
                    </button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
      <Footer/>
    </>
  );
}

export default ContactMessages;
