import API from "../api/axiosConfig";

export const getNotifications =
async () => {

  const response =
    await API.get(
      "/customer/notifications"
    );

  return response.data;
};