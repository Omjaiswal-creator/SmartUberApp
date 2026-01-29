let activeRides = [];
let map, driverMarker;

function loginDriver() {
  let name = document.getElementById("driverName").value;
  if (name === "") return alert("Enter driver name");
  document.getElementById("ridesSection").style.display = "block";

  // Dummy ride data
  activeRides = [
    {
      rider: "Om Jaiswal",
      pickup: "City Center",
      drop: "Airport",
      distance: 12,
      fare: 180,
      status: "ONGOING",
      lat: 28.6139,
      lng: 77.209,
    },
    {
      rider: "Anita Sharma",
      pickup: "Station",
      drop: "Mall",
      distance: 8,
      fare: 120,
      status: "PENDING",
      lat: 28.62,
      lng: 77.21,
    },
  ];
  showRides();
  initMap();
}

function showRides() {
  let table = document.getElementById("ridesTable");
  table.innerHTML =
    "<tr><th>Rider</th><th>Pickup</th><th>Drop</th><th>Distance</th><th>Fare</th><th>Status</th></tr>";
  activeRides.forEach((ride) => {
    let row = table.insertRow();
    row.insertCell(0).innerText = ride.rider;
    row.insertCell(1).innerText = ride.pickup;
    row.insertCell(2).innerText = ride.drop;
    row.insertCell(3).innerText = ride.distance;
    row.insertCell(4).innerText = ride.fare;
    row.insertCell(5).innerText = ride.status;
  });
}

function initMap() {
  map = new google.maps.Map(document.getElementById("map"), {
    zoom: 12,
    center: { lat: 28.6139, lng: 77.209 },
  });
  driverMarker = new google.maps.Marker({
    position: { lat: 28.6139, lng: 77.209 },
    map: map,
    title: "Driver",
  });

  // Simulate live movement
  setInterval(() => {
    let pos = driverMarker.getPosition();
    driverMarker.setPosition({
      lat: pos.lat() + 0.0005,
      lng: pos.lng() + 0.0005,
    });
    map.panTo(driverMarker.getPosition());
  }, 2000);
}
