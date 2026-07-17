var user = requireLogin();
renderHeader();

var allServices = [];
var allUsers = [];

async function init() {
  allUsers = await apiGet("/users");
  allServices = await apiGet("/services");

  if (user.role == "PROVIDER") {
    document.getElementById("providerAddSection").style.display = "block";
    renderMyServices();
  }

  renderAllServices();
}

function getProviderName(id) {
  for (var i = 0; i < allUsers.length; i++) {
    if (allUsers[i].userId == id) {
      return allUsers[i].fullName;
    }
  }
  return "Unknown";
}

function renderAllServices() {
  var html = "";
  if (allServices.length == 0) {
    html = "<p>No services found.</p>";
  }
  for (var i = 0; i < allServices.length; i++) {
    var s = allServices[i];
    html += "<div class='card'>";
    html += "<h4>" + s.category + "</h4>";
    html += "<p>Provider: " + getProviderName(s.providerId) + "</p>";
    html += "<p>Price: " + s.price + " TZS</p>";
    if (user.role == "TOURIST") {
      html += "<button class='primary' onclick=\"goBook(" + s.serviceId + ")\">Book Now</button>";
    }
    html += "</div>";
  }
  document.getElementById("allServicesGrid").innerHTML = html;
}

function goBook(serviceId) {
  window.location.href = "booking.html?serviceId=" + serviceId;
}

function renderMyServices() {
  var html = "";
  var count = 0;
  for (var i = 0; i < allServices.length; i++) {
    var s = allServices[i];
    if (s.providerId == user.userId) {
      count = count + 1;
      html += "<div class='card'>";
      html += "<h4>" + s.category + "</h4>";
      html += "<p>Price: " + s.price + " TZS</p>";
      html += "<button class='danger' onclick=\"deleteMyService(" + s.serviceId + ")\">Delete</button>";
      html += "</div>";
    }
  }
  if (count == 0) {
    html = "<p>You haven't listed any services yet.</p>";
  }
  document.getElementById("myServicesGrid").innerHTML = html;
}

document.getElementById("serviceForm").addEventListener("submit", async function (e) {
  e.preventDefault();

  var category = document.getElementById("serviceCategory").value;
  var price = document.getElementById("servicePrice").value;

  try {
    await apiPost("/services", {
      providerId: user.userId,
      category: category,
      price: Number(price)
    });
    e.target.reset();
    showToast("Service added");
    allServices = await apiGet("/services");
    renderMyServices();
    renderAllServices();
  } catch (err) {
    showToast(err.message, true);
  }
});

async function deleteMyService(id) {
  try {
    await apiDelete("/services/" + id);
    showToast("Service removed");
    allServices = await apiGet("/services");
    renderMyServices();
    renderAllServices();
  } catch (err) {
    showToast("Could not delete, it may already have bookings", true);
  }
}

init();
