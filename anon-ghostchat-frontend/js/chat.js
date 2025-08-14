let stompClient = null;
let connected = false;

const chatCode = new URLSearchParams(window.location.search).get("code");
const username = localStorage.getItem("username");
const token = localStorage.getItem("token");

function connect() {
  console.log("📡 Opening Web Socket...");

  const socket = new WebSocket(`ws://192.168.100.74:7676/ws?token=${token}`);
  stompClient = Stomp.over(socket);

  stompClient.connect({}, frame => {
    console.log("✅ WebSocket connected: " + frame);
    connected = true;


    stompClient.subscribe("/topic/chat/" + chatCode, message => {
      const msg = JSON.parse(message.body);
      showMessage(msg);
    });


    stompClient.subscribe("/topic/chat/" + chatCode + "/users", message => {
      const users = JSON.parse(message.body);
      showOnlineUsers(users);
    });


    stompClient.send("/app/chat.addUser", {}, JSON.stringify({
      sender: username,
      chatCode: chatCode,
      messageType: "JOIN"
    }));
  }, error => {
    console.error("❌ WebSocket connection failed", error);
    connected = false;
  });
}

function sendMessage() {
  const input = document.getElementById("message-input");
  const messageText = input.value.trim();

  if (!connected || !stompClient || stompClient.ws.readyState !== WebSocket.OPEN) {
    console.warn("⚠️ WebSocket hali ulanmagan yoki yopilgan!");
    return;
  }

  if (messageText) {
    const message = {
      sender: username,
      chatCode: chatCode,
      content: messageText,
      messageType: "CHAT"
    };
    stompClient.send("/app/chat.sendMessage", {}, JSON.stringify(message));
    input.value = "";
  }
}

function showMessage(msg) {
  const msgBox = document.getElementById("messages");
  const div = document.createElement("div");
  div.classList.add("msg");

  if (msg.messageType === "JOIN") {
    div.innerText = `👋 ${msg.sender} joined the chat`;
  } else if (msg.messageType === "LEAVE") {
    div.innerText = `👋 ${msg.sender} left the chat`;
  } else if (msg.messageType === "CHAT") {
    div.innerText = `${msg.sender}: ${msg.content}`;
  }

  msgBox.appendChild(div);
  msgBox.scrollTop = msgBox.scrollHeight;
}

function showOnlineUsers(users) {
  const list = document.getElementById("user-list");
  list.innerHTML = "";
  users.forEach(user => {
    const li = document.createElement("li");
    li.innerText = user;
    list.appendChild(li);
  });
}


window.addEventListener("beforeunload", () => {
  if (connected && stompClient) {
    stompClient.send("/app/chat.removeUser", {}, JSON.stringify({
      sender: username,
      chatCode: chatCode,
      messageType: "LEAVE"
    }));
    stompClient.disconnect();
  }
});

// Start
document.getElementById("send-button").addEventListener("click", sendMessage);
document.addEventListener("DOMContentLoaded", connect);
