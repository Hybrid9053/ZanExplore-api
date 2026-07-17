renderHeader();

document.getElementById("registerForm").addEventListener("submit", async function (e) {
  e.preventDefault();

  var fullName = document.getElementById("regFullName").value;
  var email = document.getElementById("regEmail").value;
  var password = document.getElementById("regPassword").value;
  var role = document.getElementById("regRole").value;

  try {
    await apiPost("/users", {
      fullName: fullName,
      email: email,
      password: password,
      role: role
    });
    showToast("Account created, please log in");
    setTimeout(function () {
      window.location.href = "login.html";
    }, 1000);
  } catch (err) {
    showToast(err.message, true);
  }
});
