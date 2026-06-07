import API from "../api/axiosConfig";

export const createBooking = async (bookingData) => {

  const response = await API.post(
    "/customer/bookings",
    bookingData
  );

  return response.data;
};

export const getMyBookings = async () => {

  const response =
    await API.get("/customer/bookings");

  return response.data;
};

export const cancelBooking =
async (bookingId) => {

  const response =
    await API.put(
      `/customer/bookings/${bookingId}/cancel`
    );

  return response.data;
};