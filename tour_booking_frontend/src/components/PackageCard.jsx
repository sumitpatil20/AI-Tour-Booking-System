import { useNavigate } from "react-router-dom";
import { FaHeart } from "react-icons/fa";
import { useState } from "react";

import { addToWishlist } from "../services/wishlistService";
import { toast } from "react-toastify";

function PackageCard({ pkg }) {
  const navigate = useNavigate();

  const [liked, setLiked] = useState(false);

  const handleWishlist = async () => {
    try {
      await addToWishlist(pkg.id);

      setLiked(true);

      toast.success("Added To Wishlist");
    } catch (error) {
      toast.error("Already Added");
    }
  };

  return (
    <div className="card package-card shadow border-0">
      <div className="position-relative">
        <img
          src={
            pkg.thumbnailImage ||
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e"
          }
          alt={pkg.packageName}
          className="package-image"
        />

        <button className="wishlist-btn" onClick={handleWishlist}>
          <FaHeart color={liked ? "red" : "#ddd"} size={20} />
        </button>
      </div>

      <div className="card-body">
        <h5 className="fw-bold">{pkg.packageName}</h5>

        <p className="text-muted mb-2">📍 {pkg.destinationName}</p>

        <div className="d-flex justify-content-between mb-3">
          <span>⏳ {pkg.durationDays} Days</span>

          <span className="fw-bold text-success">₹{pkg.price}</span>
        </div>

        <button
          className="btn btn-primary w-100"
          onClick={() => navigate(`/customer/packages/${pkg.id}`)}
        >
          View Details
        </button>
      </div>
    </div>
  );
}

export default PackageCard;
