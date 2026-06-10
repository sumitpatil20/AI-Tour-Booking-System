import { Routes, Route } from "react-router-dom";
import { ToastContainer } from "react-toastify";

import ProtectedRoute from "./components/ProtectedRoute";

/* Auth */
import Login from "./pages/auth/Login";
import Register from "./pages/auth/Register";

/* Public */
import PublicHome from "./pages/public/PublicHome";
import PublicPackageDetails from "./pages/public/PublicPackageDetails";

/* Customer */
import Home from "./pages/customer/Home";
import PackageDetails from "./pages/customer/PackageDetails";
import BookingCreate from "./pages/customer/BookingCreate";
import TravellerCreate from "./pages/customer/TravellerCreate";
import PaymentCreate from "./pages/customer/PaymentCreate";
import PaymentSuccess from "./pages/customer/PaymentSuccess";
import MyBookings from "./pages/customer/MyBookings";
import Wishlist from "./pages/customer/Wishlist";
import AIPlanner from "./pages/customer/AIPlanner";
import Contact from "./pages/customer/Contact.jsx";
import Notifications from "./pages/customer/Notifications";

/* Planner */
import PlannerDashboard from "./pages/planner/PlannerDashboard";
import MyPackages from "./pages/planner/MyPackages";
import CreatePackage from "./pages/planner/CreatePackage";
import EditPackage from "./pages/planner/EditPackage";
import PackageItinerary from "./pages/planner/PackageItinerary";
import PackageImages from "./pages/planner/PackageImages";
import PlannerBookings from "./pages/planner/PlannerBookings";
/* Admin */
import AdminDashboard from "./pages/admin/AdminDashboard";
import PendingPackages from "./pages/admin/PendingPackages";
import ManageDestinations from "./pages/admin/ManageDestinations";
import ManageNotifications from "./pages/admin/ManageNotifications";
import ContactMessages from "./pages/admin/ContactMessages";

function App() {
  return (
    <>
      <Routes>
        {/* ================= PUBLIC ================= */}

        <Route path="/" element={<PublicHome />} />

        <Route path="/login" element={<Login />} />

        <Route path="/register" element={<Register />} />

        <Route path="/packages/:id" element={<PublicPackageDetails />} />

        {/* ================= CUSTOMER ================= */}

        <Route
          path="/home"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <Home />
            </ProtectedRoute>
          }
        />

        <Route
          path="/customer/packages/:id"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <PackageDetails />
            </ProtectedRoute>
          }
        />

        <Route
          path="/bookings/create/:packageId"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <BookingCreate />
            </ProtectedRoute>
          }
        />

        <Route
          path="/travellers/add/:bookingId"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <TravellerCreate />
            </ProtectedRoute>
          }
        />

        <Route
          path="/payment/:bookingId"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <PaymentCreate />
            </ProtectedRoute>
          }
        />

        <Route
          path="/payment-success/:paymentId"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <PaymentSuccess />
            </ProtectedRoute>
          }
        />

        <Route
          path="/my-bookings"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <MyBookings />
            </ProtectedRoute>
          }
        />

        <Route
          path="/wishlist"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <Wishlist />
            </ProtectedRoute>
          }
        />

        <Route
          path="/ai-planner"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <AIPlanner />
            </ProtectedRoute>
          }
        />
        <Route
          path="/contact"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <Contact />
            </ProtectedRoute>
          }
        />

        <Route
          path="/notifications"
          element={
            <ProtectedRoute allowedRoles={["CUSTOMER"]}>
              <Notifications />
            </ProtectedRoute>
          }
        />

        {/* ================= PLANNER ================= */}

        <Route
          path="/planner/dashboard"
          element={
            <ProtectedRoute allowedRoles={["PLANNER"]}>
              <PlannerDashboard />
            </ProtectedRoute>
          }
        />

        <Route
          path="/planner/packages"
          element={
            <ProtectedRoute allowedRoles={["PLANNER"]}>
              <MyPackages />
            </ProtectedRoute>
          }
        />

        <Route
          path="/planner/packages/create"
          element={
            <ProtectedRoute allowedRoles={["PLANNER"]}>
              <CreatePackage />
            </ProtectedRoute>
          }
        />

        <Route
          path="/planner/packages/edit/:id"
          element={
            <ProtectedRoute allowedRoles={["PLANNER"]}>
              <EditPackage />
            </ProtectedRoute>
          }
        />

        <Route
          path="/planner/packages/:id/itinerary"
          element={
            <ProtectedRoute allowedRoles={["PLANNER"]}>
              <PackageItinerary />
            </ProtectedRoute>
          }
        />

        <Route
          path="/planner/packages/:id/images"
          element={
            <ProtectedRoute allowedRoles={["PLANNER"]}>
              <PackageImages />
            </ProtectedRoute>
          }
        />
        <Route
          path="/planner/bookings"
          element={
            <ProtectedRoute allowedRoles={["PLANNER"]}>
              <PlannerBookings />
            </ProtectedRoute>
          }
        />

        {/* ================= ADMIN ================= */}

        <Route
          path="/admin/dashboard"
          element={
            <ProtectedRoute allowedRoles={["ADMIN"]}>
              <AdminDashboard />
            </ProtectedRoute>
          }
        />

        <Route
          path="/admin/packages/pending"
          element={
            <ProtectedRoute allowedRoles={["ADMIN"]}>
              <PendingPackages />
            </ProtectedRoute>
          }
        />

        <Route
          path="/admin/destinations"
          element={
            <ProtectedRoute allowedRoles={["ADMIN"]}>
              <ManageDestinations />
            </ProtectedRoute>
          }
        />

        <Route
          path="/admin/notifications"
          element={
            <ProtectedRoute allowedRoles={["ADMIN"]}>
              <ManageNotifications />
            </ProtectedRoute>
          }
        />

        <Route
          path="/admin/messages"
          element={
            <ProtectedRoute allowedRoles={["ADMIN"]}>
              <ContactMessages />
            </ProtectedRoute>
          }
        />
      </Routes>

      <ToastContainer position="top-right" autoClose={3000} />
    </>
  );
}

export default App;
