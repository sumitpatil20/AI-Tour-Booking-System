import API from "../api/axiosConfig";

export const makePayment = async (
  paymentData
) => {

  const response = await API.post(
    "/customer/payments",
    paymentData
  );

  return response.data;
};

export const getPaymentByBooking =
async (bookingId) => {

  const response = await API.get(
    `/customer/payments/booking/${bookingId}`
  );

  return response.data;
};