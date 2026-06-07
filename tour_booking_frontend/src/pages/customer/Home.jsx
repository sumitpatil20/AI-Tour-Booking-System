import { useEffect, useState } from "react";

import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";

import DestinationCard from "../../components/DestinationCard";
import PackageCard from "../../components/PackageCard";

import { getAllDestinations } from "../../services/destinationService";
import { getAllPackages } from "../../services/packageService";

import { getWishlist } from "../../services/wishlistService";
function Home() {
  const [destinations, setDestinations] = useState([]);
  const [packages, setPackages] = useState([]);

  const [loading, setLoading] = useState(true);

  const [error, setError] = useState("");

  const [wishlistIds, setWishlistIds] = useState([]);

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      setLoading(true);

      const destinationResponse = await getAllDestinations();

      const packageResponse = await getAllPackages();

      const wishlistData = await getWishlist();

      setDestinations(destinationResponse);

      setPackages(packageResponse);

      setWishlistIds(wishlistData.map((item) => item.packageId));
    } catch (err) {
      console.error(err);

      setError("Unable to load data from server");
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <>
        <Navbar />

        <div className="container mt-5 text-center">
          <div className="spinner-border" role="status"></div>

          <p className="mt-3">Loading...</p>
        </div>

        <Footer />
      </>
    );
  }

  if (error) {
    return (
      <>
        <Navbar />

        <div className="container mt-5">
          <div className="alert alert-danger">{error}</div>
        </div>

        <Footer />
      </>
    );
  }

  return (
    <>
      <Navbar />

      {/* Hero Section */}

      <section className="hero py-5">
        <div className="container text-center">
          <h1 className="display-4 fw-bold">Discover Amazing Destinations</h1>

          <p className="mt-3">
              Discover beautiful places,
              amazing packages and
              unforgettable journeys.          
          </p>
        </div>
      </section>

      {/* Destinations */}

      <section className="container my-5">
        <div className="d-flex justify-content-between align-items-center mb-4">
          <h2>Popular Destinations</h2>
        </div>

        <div className="row">
          {destinations.length > 0 ? (
            destinations.map((destination) => (
              <div key={destination.id} className="col-lg-4 col-md-6 mb-4">
                <DestinationCard destination={destination} />
              </div>
            ))
          ) : (
            <div className="col-12">
              <div className="alert alert-info">No destinations available</div>
            </div>
          )}
        </div>
      </section>

      {/* Packages */}

      <section className="container my-5">
        <div className="d-flex justify-content-between align-items-center mb-4">
          <h2>Featured Packages</h2>
        </div>

        <div className="row">
          {packages.length > 0 ? (
            packages.map((pkg) => (
              <div key={pkg.id} className="col-lg-4 col-md-6 mb-4">
                <PackageCard pkg={pkg} />
              </div>
            ))
          ) : (
            <div className="col-12">
              <div className="alert alert-info">No packages available</div>
            </div>
          )}
        </div>
      </section>

      {/* Why Choose Us */}

      <section className="bg-light py-5">
        <div className="container">
          <h2 className="text-center mb-5">Why Choose Us</h2>

          <div className="row text-center">
            <div className="col-md-4">
              <h4>Trusted Packages</h4>

              <p>Verified travel planners and quality packages.</p>
            </div>

            <div className="col-md-4">
              <h4>Secure Booking</h4>

              <p>Safe and secure booking experience.</p>
            </div>

            <div className="col-md-4">
              <h4>AI Travel Planner</h4>

              <p>Personalized travel plans powered by AI.</p>
            </div>
          </div>
        </div>
      </section>

      <Footer />
    </>
  );
}

export default Home;
