import { useEffect, useState } from "react";

import { FaStar } from "react-icons/fa";

import { toast } from "react-toastify";

import { addReview, getReviewsByPackage } from "../services/reviewService";

function ReviewSection({ packageId }) {
  const [reviews, setReviews] = useState([]);

  const [rating, setRating] = useState(0);

  const [reviewText, setReviewText] = useState("");

  useEffect(() => {
    loadReviews();
  }, [packageId]);

  const loadReviews = async () => {
    try {
      const data = await getReviewsByPackage(packageId);

      setReviews(data);
    } catch (error) {
      console.error(error);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (rating === 0) {
      toast.error("Please select rating");

      return;
    }

    try {
      await addReview({
        packageId,

        rating,

        reviewText,
      });

      toast.success("Review Added");

      setRating(0);

      setReviewText("");

      loadReviews();
    } catch (error) {
      toast.error("Failed To Add Review");
    }
  };

  return (
    <div className="mt-5">
      <h3>Reviews & Ratings</h3>

      <div className="card shadow-sm mb-4">
        <div className="card-body">
          <form onSubmit={handleSubmit}>
            <div className="mb-3">
              {[1, 2, 3, 4, 5].map((star) => (
                <FaStar
                  key={star}
                  size={30}
                  style={{
                    cursor: "pointer",
                    marginRight: "5px",
                  }}
                  color={star <= rating ? "gold" : "lightgray"}
                  onClick={() => setRating(star)}
                />
              ))}
            </div>

            <div className="mb-3">
              <textarea
                className="form-control"
                rows="4"
                placeholder="Write your review"
                value={reviewText}
                onChange={(e) => setReviewText(e.target.value)}
              />
            </div>

            <button className="btn btn-primary">Submit Review</button>
          </form>
        </div>
      </div>

      {reviews.map((review) => (
        <div key={review.reviewId} className="card mb-3">
          <div className="card-body">
            <h6>{review.customerName}</h6>

            <div className="mb-2">
              {Array.from({
                length: review.rating,
              }).map((_, index) => (
                <FaStar key={index} color="gold" />
              ))}
            </div>

            <p>{review.reviewText}</p>
          </div>
        </div>
      ))}
    </div>
  );
}

export default ReviewSection;
