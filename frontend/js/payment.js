var user = requireLogin();
renderHeader();

var allServices = [];
var allBookings = [];
var allPayments = [];

function getServiceName(id) {
  for (var i = 0; i < allServices.length; i++) {
    if (allServices[i].serviceId == id) {
      return allServices[i].category;
    }
  }
  return "Unknown";
}

async function init() {
  allServices = await apiGet("/services");
  allBookings = await apiGet("/bookings");
  allPayments = await apiGet("/payments");

  var myBookings = [];
  for (var i = 0; i < allBookings.length; i++) {
    if (allBookings[i].touristId == user.userId) {
      myBookings.push(allBookings[i]);
    }
  }

  var unpaidHtml = "";
  var unpaidCount = 0;
  var paymentRows = "";
  var myPaymentsCount = 0;

  for (var i = 0; i < myBookings.length; i++) {
    var b = myBookings[i];
    var isPaid = false;
    for (var j = 0; j < allPayments.length; j++) {
      if (allPayments[j].bookingId == b.bookingId) {
        isPaid = true;
      }
    }

    var price = 0;
    for (var j = 0; j < allServices.length; j++) {
      if (allServices[j].serviceId == b.serviceId) {
        price = allServices[j].price;
      }
    }

    if (!isPaid) {
      unpaidCount = unpaidCount + 1;
      unpaidHtml += "<div class='card'>";
      unpaidHtml += "<h4>" + getServiceName(b.serviceId) + "</h4>";
      unpaidHtml += "<p>Date: " + b.bookingDate + "</p>";
      unpaidHtml += "<p>Amount due: " + price + " TZS</p>";
      unpaidHtml += "<button class='primary' onclick=\"payBooking(" + b.bookingId + ", " + price + ")\">Pay Now</button>";
      unpaidHtml += "</div>";
    }
  }

  if (unpaidCount == 0) {
    unpaidHtml = "<p>Nothing awaiting payment.</p>";
  }
  document.getElementById("unpaidGrid").innerHTML = unpaidHtml;

  for (var i = 0; i < allPayments.length; i++) {
    var p = allPayments[i];
    var relatedBooking = null;
    for (var j = 0; j < allBookings.length; j++) {
      if (allBookings[j].bookingId == p.bookingId) {
        relatedBooking = allBookings[j];
      }
    }
    if (relatedBooking != null && relatedBooking.touristId == user.userId) {
      myPaymentsCount = myPaymentsCount + 1;
      paymentRows += "<tr><td>" + p.paymentId + "</td><td>" + getServiceName(relatedBooking.serviceId) + "</td><td>" + p.amount + "</td><td>" + relatedBooking.bookingDate + "</td></tr>";
    }
  }

  if (myPaymentsCount == 0) {
    paymentRows = "<tr><td colspan='4'>No payments yet</td></tr>";
  }
  document.getElementById("paymentsBody").innerHTML = paymentRows;
}

async function payBooking(bookingId, amount) {
  try {
    await apiPost("/payments", { bookingId: bookingId, amount: amount });
    showToast("Payment successful");
    init();
  } catch (err) {
    showToast(err.message, true);
  }
}

init();
