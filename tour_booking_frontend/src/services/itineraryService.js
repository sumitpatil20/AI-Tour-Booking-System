import API from "../api/axiosConfig";

/*
 * Itinerary
 */

export const addItinerary = async (packageId, itineraryData) => {
  const response = await API.post(
    `/planner/packages/${packageId}/itinerary`,
    itineraryData,
  );

  return response.data;
};

export const getItinerary = async (packageId) => {
  const response = await API.get(`/planner/packages/${packageId}/itinerary`);

  return response.data;
};

export const updateItinerary = async (itineraryId, itineraryData) => {
  const response = await API.put(
    `/planner/itinerary/${itineraryId}`,
    itineraryData,
  );

  return response.data;
};

export const deleteItinerary = async (itineraryId) => {
  const response = await API.delete(`/planner/itinerary/${itineraryId}`);

  return response.data;
};
