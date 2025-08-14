// create-chat.js
async function createChat() {
    const token = localStorage.getItem("token");

    const response = await fetch("http://192.168.100.74:7676/unknown/generate-chat", {
        method: "POST",
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    if (response.ok) {
        const data = await response.json();
        showAlert("Chat created! Your code: <strong>" + data.code + "</strong>");
    } else {
        showAlert("Failed to create chat.");
    }
}

function showAlert(message) {
    const alert = document.createElement("div");
    alert.className = "custom-alert";
    alert.innerHTML = `
        <span class="close-alert" onclick="this.parentElement.remove()">×</span>
        ${message}
    `;
    document.body.appendChild(alert);
}
