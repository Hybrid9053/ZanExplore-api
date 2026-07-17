var user = requireLogin();
renderHeader();

var allServices = [];
var allReviews = [];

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
  allReviews = await apiGet("/reviews");

  var select = document.getElementById("reviewServiceId");
  var options = "";
  for (var i = 0; i < allServices.length; i++) {
    var s = allServices[i];
    options += "<option value='" + s.serviceId + "'>" + s.category + "</option>";
  }
  select.innerHTML = options;

  renderMyReviews();
}

function renderMyReviews() {
  var html = "";
  if (allReviews.length == 0) {
    html = "<p>No reviews yet.</p>";
  }
  for (var i = 0; i < allReviews.length; i++) {
    var r = allReviews[i];
    html += "<div class='card'>";
    html += "<h4>" + getServiceName(r.serviceId) + "</h4>";
    html += "<p>Rating: " + r.rating + "/5</p>";
    html += "<p>" + (r.comment || "") + "</p>";
    html += "<button class='danger' onclick=\"deleteReview(" + r.reviewId + ")\">Delete</button>";
    html += "</div>";
  }
  document.getElementById("myReviewsGrid").innerHTML = html;
}

document.getElementById("reviewForm").addEventListener("submit", async function (e) {
  e.preventDefault();

  var serviceId = document.getElementById("reviewServiceId").value;
  var rating = document.getElementById("reviewRating").value;
  var comment = document.getElementById("reviewComment").value;

  try {
    await apiPost("/reviews", {
      serviceId: Number(serviceId),
      rating: Number(rating),
      comment: comment
    });
    e.target.reset();
    showToast("Review submitted");
    allReviews = await apiGet("/reviews");
    renderMyReviews();
  } catch (err) {
    showToast(err.message, true);
  }
});

async function deleteReview(id) {
  try {
    await apiDelete("/reviews/" + id);
    showToast("Review deleted");
    allReviews = await apiGet("/reviews");
    renderMyReviews();
  } catch (err) {
    showToast("Could not delete review", true);
  }
}

init();
