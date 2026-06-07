import { useNavigate } from "react-router-dom";

function PublicPackageCard({ pkg }) {
  const navigate = useNavigate();

  return (
    <div className="card shadow h-100 border-0">
      <div className="card-body d-flex flex-column">
        <h5 className="card-title fw-bold">{pkg.packageName}</h5>

        <p
          className="text-muted"
          style={{
            minHeight: "70px",
          }}
        >
          {pkg.description}
        </p>

        <div className="mb-2">
          <strong>Destination:</strong> {pkg.destinationName}
        </div>

        <div className="mb-2">
          <strong>Duration:</strong> {pkg.durationDays} Days
        </div>

        <div className="mb-3">
          <strong>Price:</strong> ₹{pkg.price}
        </div>

        <div className="mt-auto">
          <button
            className="btn btn-primary w-100"
            onClick={() => navigate(`/packages/${pkg.id}`)}
          >
            View Details
          </button>
        </div>
      </div>
    </div>
  );
}

export default PublicPackageCard;
