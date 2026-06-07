import API from "../api/axiosConfig";

/*
 * Dashboard
 */

export const getAdminDashboard = async () => {
  const response = await API.get("/admin/dashboard");

  return response.data;
};

/*
 * Pending Packages
 */

export const getPendingPackages = async () => {
  const response = await API.get("/admin/packages/pending");

  return response.data;
};

export const approvePackage = async (packageId) => {
  const response = await API.put(`/admin/packages/${packageId}/approve`);

  return response.data;
};

export const rejectPackage = async (packageId) => {
  const response = await API.put(`/admin/packages/${packageId}/reject`);

  return response.data;
};

/*
 * Notifications
 */

export const getNotifications = async () => {
  const response = await API.get("/admin/notifications");

  return response.data;
};

export const createNotification = async (notificationData) => {
  const response = await API.post("/admin/notifications", notificationData);

  return response.data;
};

export const deleteNotification = async (id) => {
  const response = await API.delete(`/admin/admin/notifications/${id}`);

  return response.data;
};

/*
 * Contact Messages
 */

export const getContactMessages = async () => {
  const response = await API.get("/admin/contact-messages");

  return response.data;
};

export const deleteContactMessage = async (id) => {
  const response = await API.delete(`/admin/contact-messages/${id}`);

  return response.data;
};

/*
 * Destinations
 */

export const getDestinations = async () => {
  const response = await API.get("/admin/destinations");

  return response.data;
};

export const createDestination = async (destinationData) => {
  const response = await API.post("/admin/destinations", destinationData);

  return response.data;
};

export const updateDestination = async (destinationId, destinationData) => {
  const response = await API.put(
    `/admin/destinations/${destinationId}`,
    destinationData,
  );

  return response.data;
};

export const deleteDestination = async (destinationId) => {
  const response = await API.delete(`/admin/destinations/${destinationId}`);

  return response.data;
};
