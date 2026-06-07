import API from "../api/axiosConfig";

export const generateTripPlan = async (
  requestData
) => {

  const response = await API.post(
    "/customer/ai/trip-plan",
    requestData
  );

  return response.data;
};