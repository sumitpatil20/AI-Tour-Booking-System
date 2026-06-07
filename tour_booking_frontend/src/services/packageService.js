import API from "../api/axiosConfig";

export const getAllPackages = async () => {
  const response = await API.get("/packages");

  return response.data;
};

export const getPackageById = async (packageId) => {
  const response = await API.get(`/packages/${packageId}`);

  return response.data;
};

export const getPackageDetails = async (id) => {
  const response = await API.get(`/packages/${id}`);

  return response.data;
};

export const searchPackagesByKeyword = async (keyword) => {
  const response = await API.get(`/packages/search/name?keyword=${keyword}`);

  return response.data;
};
