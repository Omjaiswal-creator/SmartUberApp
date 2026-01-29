const BASE_URL = "http://localhost:8080";

document.getElementById("sendOtpBtn").onclick = sendOTP;
document.getElementById("verifyOtpBtn").onclick = verifyOTP;

function sendOTP() {
  const phone = document.getElementById("phone").value;

  fetch(BASE_URL + "/sendOTP", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ phone }),
  })
    .then((res) => res.json())
    .then((data) => {
      document.getElementById("status").innerText = data.message;
    });
}

function verifyOTP() {
  const phone = document.getElementById("phone").value;
  const otp = document.getElementById("otp").value;

  fetch(BASE_URL + "/verifyOTP", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ phone, otp }),
  })
    .then((res) => res.json())
    .then((data) => {
      document.getElementById("status").innerText = data.message;
    });
}
