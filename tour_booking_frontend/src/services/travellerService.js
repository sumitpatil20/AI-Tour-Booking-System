import API from "../api/axiosConfig";

export const addTraveller = async (
  bookingId,
  travellerData
) => {

  const response = await API.post(
    `/customer/bookings/${bookingId}/travellers`,
    travellerData
  );

  return response.data;
};

export const getTravellersByBooking =
async (bookingId) => {

  const response = await API.get(
    `/customer/bookings/${bookingId}/travellers`
  );

  return response.data;
};