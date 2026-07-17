renderHeader();

if (getCurrentUser() != null) {
  window.location.href = "dashboard.html";
}

document.getElementById("loginForm").addEventListener("submit", async function (e) {
  e.preventDefault();

  var email = document.getElementById("loginEmail").value;
  var password = document.getElementById("loginPassword").value;

  try {
    var user = await apiPost("/auth/login", {
      email: email,
      password: password
    });
    setCurrentUser(user);
    window.location.href = "dashboard.html";
  } catch (err) {
    showToast(err.message, true);
  }
});
