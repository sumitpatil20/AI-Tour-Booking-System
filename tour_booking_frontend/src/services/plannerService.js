import API from "../api/axiosConfig";

/*
 * Dashboard
 */

export const getPlannerDashboard = async () => {
  const response = await API.get("/planner/dashboard");

  return response.data;
};

/*
 * Packages
 */

export const createPackage = async (packageData) => {
  const response = await API.post("/planner/packages", packageData);

  return response.data;
};

export const getAllPackages = async () => {
  const response = await API.get("/planner/packages");

  return response.data;
};

export const getMyPackages = async () => {
  const response = await API.get("/planner/packages/my-packages");

  return response.data;
};

export const getPackageById = async (packageId) => {
  const response = await API.get(`/planner/packages/${packageId}`);

  return response.data;
};

export const updatePackage = async (packageId, packageData) => {
  const response = await API.put(`/planner/packages/${packageId}`, packageData);

  return response.data;
};

export const deletePackage = async (packageId) => {
  const response = await API.delete(`/planner/packages/${packageId}`);

  return response.data;
};

export const getPackageDetails = async (packageId) => {
  const response = await API.get(`/planner/packages/${packageId}`);

  return response.data;
};

export const getPlannerBookings = async () => {
  const response = await API.get("/planner/bookings");

  return response.data;
};
