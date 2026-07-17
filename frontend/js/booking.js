var user = requireLogin();
renderHeader();

var allServices = [];
var allBookings = [];
var allUsers = [];

function getServiceName(id) {
  for (var i = 0; i < allServices.length; i++) {
    if (allServices[i].serviceId == id) {
      return allServices[i].category;
    }
  }
  return "Unknown";
}

function getUserName(id) {
  for (var i = 0; i < allUsers.length; i++) {
    if (allUsers[i].userId == id) {
      return allUsers[i].fullName;
    }
  }
  return "Unknown";
}

async function init() {
  allServices = await apiGet("/services");
  allUsers = await apiGet("/users");
  allBookings = await apiGet("/bookings");

  if (user.role == "TOURIST") {
    document.getElementById("touristBookingSection").style.display = "block";

    var select = document.getElementById("bookingServiceId");
    var options = "";
    for (var i = 0; i < allServices.length; i++) {
      var s = allServices[i];
      options += "<option value='" + s.serviceId + "'>" + s.category + " - " + s.price + " TZS</option>";
    }
    select.innerHTML = options;

    var params = new URLSearchParams(window.location.search);
    var preselect = params.get("serviceId");
    if (preselect) {
      select.value = preselect;
    }

    renderMyBookings();
  }

  if (user.role == "PROVIDER") {
    document.getElementById("providerBookingSection").style.display = "block";
    renderProviderBookings();
  }
}

function renderMyBookings() {
  var html = "";
  var count = 0;
  for (var i = 0; i < allBookings.length; i++) {
    var b = allBookings[i];
    if (b.touristId == user.userId) {
      count = count + 1;
      html += "<div class='card'>";
      html += "<h4>" + getServiceName(b.serviceId) + "</h4>";
      html += "<p>Date: " + b.bookingDate + "</p>";
      html += "<button class='danger' onclick=\"cancelBooking(" + b.bookingId + ")\">Cancel</button>";
      html += "</div>";
    }
  }
  if (count == 0) {
    html = "<p>You have no bookings yet.</p>";
  }
  document.getElementById("myBookingsGrid").innerHTML = html;
}

function renderProviderBookings() {
  var myServiceIds = [];
  for (var i = 0; i < allServices.length; i++) {
    if (allServices[i].providerId == user.userId) {
      myServiceIds.push(allServices[i].serviceId);
    }
  }

  var html = "";
  var count = 0;
  for (var i = 0; i < allBookings.length; i++) {
    var b = allBookings[i];
    if (myServiceIds.indexOf(b.serviceId) != -1) {
      count = count + 1;
      html += "<div class='card'>";
      html += "<h4>" + getServiceName(b.serviceId) + "</h4>";
      html += "<p>Booked by: " + getUserName(b.touristId) + "</p>";
      html += "<p>Date: " + b.bookingDate + "</p>";
      html += "</div>";
    }
  }
  if (count == 0) {
    html = "<p>No bookings yet for your services.</p>";
  }
  document.getElementById("providerBookingsGrid").innerHTML = html;
}

var bookingForm = document.getElementById("bookingForm");
if (bookingForm) {
  bookingForm.addEventListener("submit", async function (e) {
    e.preventDefault();

    var serviceId = document.getElementById("bookingServiceId").value;
    var bookingDate = document.getElementById("bookingDate").value;

    try {
      await apiPost("/bookings", {
        touristId: user.userId,
        serviceId: Number(serviceId),
        bookingDate: bookingDate
      });
      e.target.reset();
      showToast("Booking created");
      allBookings = await apiGet("/bookings");
      renderMyBookings();
    } catch (err) {
      showToast(err.message, true);
    }
  });
}

async function cancelBooking(id) {
  try {
    await apiDelete("/bookings/" + id);
    showToast("Booking cancelled");
    allBookings = await apiGet("/bookings");
    renderMyBookings();
  } catch (err) {
    showToast("Could not cancel, a payment may already exist", true);
  }
}

init();
