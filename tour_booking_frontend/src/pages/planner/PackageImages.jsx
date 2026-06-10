import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";

import PlannerNavbar from "../../components/planner/PlannerNavbar";

import { addImage, getImages, deleteImage } from "../../services/imageService";

import { toast } from "react-toastify";
import Footer from "../../components/Footer";

function PackageImages() {
  const { id } = useParams();

  const [images, setImages] = useState([]);

  const [imageUrl, setImageUrl] = useState("");

  useEffect(() => {
    loadImages();
  }, []);

  const loadImages = async () => {
    try {
      const data = await getImages(id);

      setImages(data);
    } catch (error) {
      console.error(error);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await addImage(id, {
        imageUrl,
      });

      toast.success("Image Added");

      setImageUrl("");

      loadImages();
    } catch (error) {
      toast.error("Failed To Add Image");
    }
  };

  const handleDelete = async (imageId) => {
    try {
      await deleteImage(imageId);

      toast.success("Image Deleted");

      loadImages();
    } catch (error) {
      toast.error("Delete Failed");
    }
  };

  return (
    <>
      <PlannerNavbar />

      <div className="container my-5">
        <h2>Package Images</h2>

        <div className="card shadow mb-4">
          <div className="card-body">
            <form onSubmit={handleSubmit}>
              <input
                type="text"
                placeholder="Image URL"
                className="form-control mb-3"
                value={imageUrl}
                onChange={(e) => setImageUrl(e.target.value)}
              />

              <button className="btn btn-primary">Add Image</button>
            </form>
          </div>
        </div>

        <div className="row">
          {images.map((image) => (
            <div key={image.id} className="col-md-4 mb-4">
              <div className="card">
                <img
                  src={image.imageUrl}
                  alt="Package"
                  className="card-img-top"
                  style={{
                    height: "220px",
                    objectFit: "cover",
                  }}
                />

                <div className="card-body text-center">
                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() => handleDelete(image.id)}
                  >
                    Delete
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
    </>
  );
}

export default PackageImages;
