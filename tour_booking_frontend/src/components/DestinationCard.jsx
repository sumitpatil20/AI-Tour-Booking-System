function DestinationCard({ destination }) {

  return (

    <div className="card h-100 shadow-sm">

      <div className="card-body">

        <h5>
          {destination.destinationName}
        </h5>

        <p>
          {destination.city},
          {" "}
          {destination.state}
        </p>

        <p>
          {destination.country}
        </p>

        <p>
          {destination.description}
        </p>

        <span className="badge bg-success">
          Best Season:
          {" "}
          {destination.bestSeason}
        </span>

      </div>

    </div>
  );
}

export default DestinationCard;