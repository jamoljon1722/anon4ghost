async function joinChat() {
  const code = document.getElementById("chatCodeInput").value;
  const token = localStorage.getItem("token");

  const response = await fetch("http://192.168.100.74:7676/chat/join", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      "Authorization": "Bearer " + token
    },
    body: JSON.stringify({ code })
  });

  if (response.ok) {
    localStorage.setItem("chatCode", code);


    window.location.href = `../html/chat.html?code=${code}`;
  } else {
    const errorText = await response.text();
    document.getElementById("error-message").innerText = errorText || "Chat not found";
  }
}
