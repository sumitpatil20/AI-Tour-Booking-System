import { Link } from "react-router-dom";
import {
  FaPlaneDeparture,
  FaEnvelope,
  FaPhoneAlt,
  FaMapMarkerAlt,
} from "react-icons/fa";
function Footer() {
  const role = localStorage.getItem("role");

  const customerLinks = [
    { name: "Home", path: "/home" },
    { name: "My Bookings", path: "/my-bookings" },
    { name: "Wishlist", path: "/wishlist" },
    { name: "AI Planner", path: "/ai-planner" },
    { name: "Contact", path: "/contact" },
  ];

  const plannerLinks = [
    { name: "Dashboard", path: "/planner/dashboard" },
    { name: "My Packages", path: "/planner/packages" },
    { name: "Create Package", path: "/planner/packages/create" },
    { name: "Bookings", path: "/planner/bookings" },
  ];

  const adminLinks = [
    { name: "Dashboard", path: "/admin/dashboard" },
    { name: "Approvals", path: "/admin/packages/pending" },
    { name: "Destinations", path: "/admin/destinations" },
    { name: "Notifications", path: "/admin/notifications" },
    { name: "Messages", path: "/admin/messages" },
  ];

  const getLinks = () => {
    if (role === "ADMIN") return adminLinks;
    if (role === "PLANNER") return plannerLinks;
    return customerLinks;
  };

  const getTitle = () => {
    if (role === "ADMIN") return "Admin Portal";
    if (role === "PLANNER") return "Planner Workspace";
    return "AI Tour Booking System";
  };

  const getDescription = () => {
    if (role === "ADMIN")
      return "Manage platform operations, destinations, packages, notifications and customer queries.";

    if (role === "PLANNER")
      return "Create and manage travel packages, itineraries and customer experiences.";

    return "Discover amazing destinations, plan trips with AI assistance and create unforgettable travel experiences.";
  };

  return (
    <footer
      className="text-white mt-5"
      style={{
        background: "linear-gradient(135deg, #0d6efd, #084298)",
      }}
    >
      <div className="container py-5">
        <div className="row g-4">
          {/* Brand Section */}
          <div className="col-lg-5 col-md-12">
            <h4 className="fw-bold mb-3 d-flex align-items-center gap-2">
              <FaPlaneDeparture className="footer-brand-icon" />
              {getTitle()}
            </h4>
            <p className="text-light">{getDescription()}</p>
          </div>

          {/* Quick Links */}
          <div className="col-lg-4 col-md-6">
            <h5 className="fw-bold mb-3">Quick Links</h5>

            <ul className="list-unstyled">
              {getLinks().map((link) => (
                <li key={link.path} className="mb-2">
                  <Link
                    to={link.path}
                    className="text-white text-decoration-none"
                  >
                    {link.name}
                  </Link>
                </li>
              ))}
            </ul>
          </div>

          {/* Contact Info */}
          <div className="col-lg-3 col-md-6">
            <h5 className="fw-bold mb-3">Contact Us</h5>

            <p className="mb-2 d-flex align-items-center gap-2">
              <FaEnvelope color="var(--secondary)" />
              support@aitourbooking.com
            </p>

            <p className="mb-2 d-flex align-items-center gap-2">
              <FaPhoneAlt color="var(--secondary)" />
              +91 72490 72386
            </p>

            <p className="mb-0 d-flex align-items-center gap-2">
              <FaMapMarkerAlt color="var(--secondary)" />
              Mumbai, Maharashtra, India
            </p>
          </div>
        </div>

        <hr className="border-light mt-4" />

        <div className="text-center">
          <small>
            © {new Date().getFullYear()} AI Tour Booking System. All Rights
            Reserved.
          </small>
        </div>
      </div>
    </footer>
  );
}

export default Footer;
