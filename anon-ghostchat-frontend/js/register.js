document.querySelector('.login-form').addEventListener('submit', async function(e) {
  e.preventDefault();

  const username = this.querySelector('input[type="text"]').value;
  const password = this.querySelector('input[type="password"]').value;

  const response = await fetch("http://192.168.100.74:7676/auth/register", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ username, password })
  });

  if (response.ok) {
    alert("Registered! Please login.");
    window.location.href = "/html/login.html";
  } else {
    alert("Registration failed");
  }
});
