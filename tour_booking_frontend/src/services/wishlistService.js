import API from "../api/axiosConfig";

export const addToWishlist = async (packageId) => {
  const response = await API.post(`/customer/wishlist/${packageId}`);

  return response.data;
};

export const getWishlist = async () => {
  const response = await API.get("/customer/wishlist");

  return response.data;
};

export const removeWishlist = async (wishlistId) => {
  const response = await API.delete(`/customer/wishlist/${wishlistId}`);

  return response.data;
};
