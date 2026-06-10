import { useEffect, useState } from "react";

import { toast } from "react-toastify";

import AdminNavbar from "../../components/admin/AdminNavbar";

import {
  getNotifications,
  createNotification,
  deleteNotification,
} from "../../services/adminService";
import Footer from "../../components/Footer";

function ManageNotifications() {
  const [notifications, setNotifications] = useState([]);

  const [formData, setFormData] = useState({
    title: "",

    message: "",
  });

  useEffect(() => {
    loadNotifications();
  }, []);

  const loadNotifications = async () => {
    try {
      const data = await getNotifications();

      setNotifications(data);
    } catch (error) {
      console.error(error);

      toast.error("Failed To Load Notifications");
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,

      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await createNotification(formData);

      toast.success("Notification Created");

      setFormData({
        title: "",

        message: "",
      });

      loadNotifications();
    } catch (error) {
      console.error(error);

      toast.error("Failed To Create Notification");
    }
  };

  const handleDelete = async (id) => {
    const confirmDelete = window.confirm("Delete Notification?");

    if (!confirmDelete) return;

    try {
      await deleteNotification(id);

      toast.success("Notification Deleted");

      loadNotifications();
    } catch (error) {
      console.error(error);

      toast.error("Delete Failed");
    }
  };

  return (
    <>
      <AdminNavbar />

      <div className="container my-5">
        <h2 className="mb-4">Manage Notifications</h2>

        <div className="card shadow mb-5">
          <div className="card-body">
            <form onSubmit={handleSubmit}>
              <div className="mb-3">
                <label>Title</label>

                <input
                  type="text"
                  name="title"
                  className="form-control"
                  value={formData.title}
                  onChange={handleChange}
                  required
                />
              </div>

              <div className="mb-3">
                <label>Message</label>

                <textarea
                  rows="4"
                  name="message"
                  className="form-control"
                  value={formData.message}
                  onChange={handleChange}
                  required
                />
              </div>

              <button className="btn btn-primary">Create Notification</button>
            </form>
          </div>
        </div>

        <div className="row">
          {notifications.map((notification) => (
            <div key={notification.id} className="col-md-6 mb-4">
              <div className="card shadow-sm h-100">
                <div className="card-body">
                  <h5>{notification.title}</h5>

                  <p>{notification.message}</p>

                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() => handleDelete(notification.id)}
                  >
                    Delete
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
      <Footer/>
    </>
  );
}

export default ManageNotifications;
