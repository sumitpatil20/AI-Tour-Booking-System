import API from "../api/axiosConfig";

/*
 * Package Images
 */

export const addImage = async (packageId, imageData) => {
  const response = await API.post(
    `/planner/packages/${packageId}/images`,
    imageData,
  );

  return response.data;
};

export const getImages = async (packageId) => {
  const response = await API.get(`/planner/packages/${packageId}/images`);

  return response.data;
};

export const deleteImage = async (imageId) => {
  const response = await API.delete(`/planner/images/${imageId}`);

  return response.data;
};
