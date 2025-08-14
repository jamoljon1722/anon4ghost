window.addEventListener("DOMContentLoaded", () => {
  const username = localStorage.getItem("username");
  const usernameEl = document.getElementById("username-display");

  if (username) {
    usernameEl.textContent = username;
  } else {
    window.location.href = "/html/login.html"; // Login bo‘lmagan bo‘lsa redirect
  }

  document.getElementById("logout-btn").addEventListener("click", () => {
    localStorage.removeItem("token");
    localStorage.removeItem("username");
    window.location.href = "../html/login.html";
  });
});
