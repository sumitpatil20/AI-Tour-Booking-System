import { useEffect, useState } from "react";
import GuestNavbar from "../../components/GuestNavbar";
import {
  getAllPackages,
  searchPackagesByKeyword,
} from "../../services/packageService";

import PublicPackageCard from "./PublicPackageCard"; 

function PublicHome() {
  const [packages, setPackages] = useState([]);

  const [keyword, setKeyword] = useState("");

  useEffect(() => {
    loadPackages();
  }, []);

  const loadPackages = async () => {
    const data = await getAllPackages();

    setPackages(data);
  };

  const handleSearch = async () => {
    if (!keyword.trim()) {
      loadPackages();

      return;
    }

    const data = await searchPackagesByKeyword(keyword);

    setPackages(data);
  };

  return (
    <>
      {" "}
      <GuestNavbar />
      <div className="container my-5">
        <h1 className="mb-4">Explore Tours</h1>

        <div className="row mb-4">
          <div className="col-md-10">
            <input
              type="text"
              className="form-control"
              placeholder="Search Package"
              value={keyword}
              onChange={(e) => setKeyword(e.target.value)}
            />
          </div>

          <div className="col-md-2">
            <button className="btn btn-primary w-100" onClick={handleSearch}>
              Search
            </button>
          </div>
        </div>

        <div className="row">
          {packages.map((pkg) => (
            <div key={pkg.id} className="col-md-4 mb-4">
              <PublicPackageCard pkg={pkg} />
            </div>
          ))}
        </div>
      </div>
    </>
  );
}

export default PublicHome;
