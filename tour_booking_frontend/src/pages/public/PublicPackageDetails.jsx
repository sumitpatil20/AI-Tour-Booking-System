import { useEffect, useState } from "react";

import { useParams, useNavigate } from "react-router-dom";

import { getPackageDetails } from "../../services/packageService";
import GuestNavbar from "../../components/GuestNavbar";
function PublicPackageDetails() {
  const { id } = useParams();

  const navigate = useNavigate();

  const [pkg, setPkg] = useState(null);

  useEffect(() => {
    loadPackage();
  }, []);

  const loadPackage = async () => {
    const data = await getPackageDetails(id);

    setPkg(data);
  };

  const handleBookNow = () => {
    const token = localStorage.getItem("token");

    if (!token) {
      navigate("/login");

      return;
    }

    navigate(`/bookings/create/${id}`);
  };

  if (!pkg) return <h3>Loading...</h3>;

  return (
    <>
      <GuestNavbar />

      <div className="container my-5">
        <h2>{pkg.packageName}</h2>

        <p>{pkg.description}</p>

        <p>₹{pkg.price}</p>

        <p>{pkg.durationDays} Days</p>

        <button className="btn btn-success" onClick={handleBookNow}>
          Book Now
        </button>
      </div>
    </>
  );
}

export default PublicPackageDetails;
