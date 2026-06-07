import API from "../api/axiosConfig";

export const addReview = async (
  reviewData
) => {

  const response =
    await API.post(
      "/customer/reviews",
      reviewData
    );

  return response.data;
};

export const getReviewsByPackage =
async (packageId) => {

  const response =
    await API.get(
      `/packages/${packageId}/reviews`
    );

  return response.data;
};

export const deleteReview =
async (reviewId) => {

  const response =
    await API.delete(
      `/customer/reviews/${reviewId}`
    );

  return response.data;
};