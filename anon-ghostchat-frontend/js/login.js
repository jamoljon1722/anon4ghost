document.querySelector('.login-form').addEventListener('submit', async function(e) {
  e.preventDefault();

  const username = this.querySelector('input[type="text"]').value;
  const password = this.querySelector('input[type="password"]').value;

  const response = await fetch("http://192.168.100.74:7676/auth/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ username, password })
  });

  if (response.ok) {
    const data = await response.json();
    localStorage.setItem("token", data.token);
    localStorage.setItem("username", username);
    window.location.href = "../html/home.html";
  } else {
    alert("Login failed");
  }
});
