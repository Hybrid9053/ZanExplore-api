var API = "http://localhost:8080/api";

function getCurrentUser() {
  var raw = localStorage.getItem("currentUser");
  if (raw) {
    return JSON.parse(raw);
  }
  return null;
}

function setCurrentUser(user) {
  localStorage.setItem("currentUser", JSON.stringify(user));
}

function logout() {
  localStorage.removeItem("currentUser");
  window.location.href = "login.html";
}

function requireLogin() {
  var user = getCurrentUser();
  if (user == null) {
    window.location.href = "login.html";
  }
  return user;
}

function showToast(message, isError) {
  var toast = document.getElementById("toast");
  toast.innerHTML = message;
  if (isError) {
    toast.className = "show error";
  } else {
    toast.className = "show";
  }
  setTimeout(function () {
    toast.className = "";
  }, 3000);
}

async function apiGet(path) {
  var response = await fetch(API + path);
  if (!response.ok) {
    throw new Error("Failed to load " + path);
  }
  var data = await response.json();
  return data;
}

async function apiPost(path, body) {
  var response = await fetch(API + path, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(body)
  });
  var data = await response.json();
  if (!response.ok) {
    if (data.errors) {
      var messages = [];
      for (var key in data.errors) {
        messages.push(data.errors[key]);
      }
      throw new Error(messages.join(", "));
    }
    throw new Error(data.detail || "Request failed");
  }
  return data;
}

async function apiDelete(path) {
  var response = await fetch(API + path, { method: "DELETE" });
  if (!response.ok) {
    throw new Error("Failed to delete");
  }
}

function renderHeader() {
  var user = getCurrentUser();
  var nav = document.getElementById("headerNav");
  if (nav == null) {
    return;
  }
  if (user == null) {
    nav.innerHTML = '<a href="login.html">Login</a><a href="register.html">Register</a>';
    return;
  }
  var html = "";
  html += "<span style='margin-right:10px'>" + user.fullName + " (" + user.role + ")</span>";
  html += '<a href="dashboard.html">Dashboard</a>';
  html += '<a href="services.html">Services</a>';
  html += '<a href="booking.html">Bookings</a>';
  html += '<a href="payment.html">Payments</a>';
  html += '<a href="review.html">Reviews</a>';
  html += '<button onclick="logout()">Logout</button>';
  nav.innerHTML = html;
}
