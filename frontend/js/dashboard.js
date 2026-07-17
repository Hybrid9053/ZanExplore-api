var user = requireLogin();
renderHeader();

if (user != null) {
  if (user.role == "TOURIST") {
    document.getElementById("touristSummary").style.display = "block";
  }
  if (user.role == "PROVIDER") {
    document.getElementById("providerSummary").style.display = "block";
  }
  if (user.role == "ADMIN") {
    document.getElementById("adminSummary").style.display = "block";
    loadAdminOverview();
  }
}

async function loadAdminOverview() {
  var users = await apiGet("/users");
  var services = await apiGet("/services");
  var bookings = await apiGet("/bookings");
  var payments = await apiGet("/payments");
  var reviews = await apiGet("/reviews");

  var usersHtml = "";
  for (var i = 0; i < users.length; i++) {
    var u = users[i];
    usersHtml += "<tr><td>" + u.userId + "</td><td>" + u.fullName + "</td><td>" + u.email + "</td><td>" + u.role + "</td>";
    usersHtml += "<td><button class='danger' onclick=\"deleteUser(" + u.userId + ")\">Delete</button></td></tr>";
  }
  document.getElementById("adminUsersBody").innerHTML = usersHtml;

  var servicesHtml = "";
  for (var i = 0; i < services.length; i++) {
    var s = services[i];
    var providerName = "Unknown";
    for (var j = 0; j < users.length; j++) {
      if (users[j].userId == s.providerId) {
        providerName = users[j].fullName;
      }
    }
    servicesHtml += "<tr><td>" + s.serviceId + "</td><td>" + providerName + "</td><td>" + s.category + "</td><td>" + s.price + "</td>";
    servicesHtml += "<td><button class='danger' onclick=\"deleteService(" + s.serviceId + ")\">Delete</button></td></tr>";
  }
  document.getElementById("adminServicesBody").innerHTML = servicesHtml;

  var bookingsHtml = "";
  for (var i = 0; i < bookings.length; i++) {
    var b = bookings[i];
    var touristName = "Unknown";
    var serviceName = "Unknown";
    for (var j = 0; j < users.length; j++) {
      if (users[j].userId == b.touristId) {
        touristName = users[j].fullName;
      }
    }
    for (var j = 0; j < services.length; j++) {
      if (services[j].serviceId == b.serviceId) {
        serviceName = services[j].category;
      }
    }
    bookingsHtml += "<tr><td>" + b.bookingId + "</td><td>" + touristName + "</td><td>" + serviceName + "</td><td>" + b.bookingDate + "</td>";
    bookingsHtml += "<td><button class='danger' onclick=\"deleteBooking(" + b.bookingId + ")\">Delete</button></td></tr>";
  }
  document.getElementById("adminBookingsBody").innerHTML = bookingsHtml;

  var paymentsHtml = "";
  for (var i = 0; i < payments.length; i++) {
    var p = payments[i];
    paymentsHtml += "<tr><td>" + p.paymentId + "</td><td>" + p.bookingId + "</td><td>" + p.amount + "</td>";
    paymentsHtml += "<td><button class='danger' onclick=\"deletePayment(" + p.paymentId + ")\">Delete</button></td></tr>";
  }
  document.getElementById("adminPaymentsBody").innerHTML = paymentsHtml;

  var reviewsHtml = "";
  for (var i = 0; i < reviews.length; i++) {
    var r = reviews[i];
    var serviceName2 = "Unknown";
    for (var j = 0; j < services.length; j++) {
      if (services[j].serviceId == r.serviceId) {
        serviceName2 = services[j].category;
      }
    }
    reviewsHtml += "<tr><td>" + r.reviewId + "</td><td>" + serviceName2 + "</td><td>" + r.rating + "</td><td>" + (r.comment || "") + "</td>";
    reviewsHtml += "<td><button class='danger' onclick=\"deleteReview(" + r.reviewId + ")\">Delete</button></td></tr>";
  }
  document.getElementById("adminReviewsBody").innerHTML = reviewsHtml;
}

async function deleteUser(id) {
  try {
    await apiDelete("/users/" + id);
    showToast("User deleted");
    loadAdminOverview();
  } catch (err) {
    showToast("Could not delete user", true);
  }
}

async function deleteService(id) {
  try {
    await apiDelete("/services/" + id);
    showToast("Service deleted");
    loadAdminOverview();
  } catch (err) {
    showToast("Could not delete service", true);
  }
}

async function deleteBooking(id) {
  try {
    await apiDelete("/bookings/" + id);
    showToast("Booking deleted");
    loadAdminOverview();
  } catch (err) {
    showToast("Could not delete booking", true);
  }
}

async function deletePayment(id) {
  try {
    await apiDelete("/payments/" + id);
    showToast("Payment deleted");
    loadAdminOverview();
  } catch (err) {
    showToast("Could not delete payment", true);
  }
}

async function deleteReview(id) {
  try {
    await apiDelete("/reviews/" + id);
    showToast("Review deleted");
    loadAdminOverview();
  } catch (err) {
    showToast("Could not delete review", true);
  }
}
