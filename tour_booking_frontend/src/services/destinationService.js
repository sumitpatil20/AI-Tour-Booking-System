import API from "../api/axiosConfig";

export const getAllDestinations =
async () => {

    const response =
      await API.get("/destinations");

    return response.data;
};