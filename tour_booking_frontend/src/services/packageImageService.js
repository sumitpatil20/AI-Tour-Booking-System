import API from "../api/axiosConfig";

export const getPackageImages =
async (packageId) => {

  const response =
    await API.get(
      `/packages/${packageId}/images`
    );

  return response.data;
};