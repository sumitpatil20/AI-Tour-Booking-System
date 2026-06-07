import {
  useEffect,
  useState
} from "react";

import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";

import {
  getNotifications
} from "../../services/notificationService";

function Notifications() {

  const [
    notifications,
    setNotifications
  ] = useState([]);

  const [
    loading,
    setLoading
  ] = useState(true);

  useEffect(() => {

    loadNotifications();

  }, []);

  const loadNotifications =
    async () => {

      try {

        const data =
          await getNotifications();

        setNotifications(
          data
        );

      } catch(error) {

        console.error(error);

      } finally {

        setLoading(false);
      }
    };

  if(loading) {

    return (

      <>
        <Navbar />

        <div
          className="container mt-5"
        >

          <h4>
            Loading...
          </h4>

        </div>

        <Footer />
      </>
    );
  }

  return (

    <>
      <Navbar />

      <div className="container my-5">

        <h2 className="mb-4">

          Notifications

        </h2>

        {
          notifications.length === 0
          ?

          <div
            className=
            "alert alert-info"
          >

            No Notifications Found

          </div>

          :

          notifications.map(
            notification => (

            <div
              key={
                notification.id
              }

              className=
              "card mb-3 shadow-sm"
            >

              <div
                className=
                "card-body"
              >

                <h5>

                  {
                    notification.title
                  }

                </h5>

                <p>

                  {
                    notification.message
                  }

                </p>

              </div>

            </div>
          ))
        }

      </div>

      <Footer />

    </>
  );
}

export default Notifications;