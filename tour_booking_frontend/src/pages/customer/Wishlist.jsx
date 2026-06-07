import {
  useEffect,
  useState
} from "react";

import {
  getWishlist,
  removeWishlist
} from "../../services/wishlistService";

import {
  toast
} from "react-toastify";

import Navbar
from "../../components/Navbar";

import Footer
from "../../components/Footer";

function Wishlist() {

  const [
    wishlist,
    setWishlist
  ] = useState([]);

  useEffect(() => {

    loadWishlist();

  }, []);

  const loadWishlist =
    async () => {

      try {

        const data =
          await getWishlist();

        console.log(
          "Wishlist",
          data
        );

        setWishlist(data);

      } catch (error) {

        console.error(error);

        toast.error(
          "Unable To Load Wishlist"
        );
      }
    };

  const handleRemove =
    async (wishlistId) => {

      try {

        await removeWishlist(
          wishlistId
        );

        toast.success(
          "Removed Successfully"
        );

        loadWishlist();

      } catch (error) {

        toast.error(
          "Remove Failed"
        );
      }
    };

  return (

    <>
      <Navbar />

      <div className="container my-5">

        <h2>
          My Wishlist
        </h2>

        {
          wishlist.length === 0
          ?

          <div
            className=
            "alert alert-info"
          >

            No Packages In Wishlist

          </div>

          :

          <div className="row">

            {
              wishlist.map(
                item => (

                <div
                  key={
                    item.wishlistId
                  }

                  className=
                  "col-md-4 mb-4"
                >

                  <div
                    className=
                    "card shadow"
                  >

                    <div
                      className=
                      "card-body"
                    >

                      <h5>

                        {
                          item.packageName
                        }

                      </h5>

                      <p>

                        Destination:
                        {" "}
                        {
                          item.destinationName
                        }

                      </p>

                      <p>

                        ₹
                        {
                          item.price
                        }

                      </p>

                      <button
                        className=
                        "btn btn-danger"

                        onClick={
                          () =>
                          handleRemove(
                            item.wishlistId
                          )
                        }
                      >

                        Remove

                      </button>

                    </div>

                  </div>

                </div>
              ))
            }

          </div>
        }

      </div>

      <Footer />

    </>
  );
}

export default Wishlist;