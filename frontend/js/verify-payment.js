// DinePay - Demo OTP Verification

const payment = JSON.parse(
    localStorage.getItem("dinePayPayment")
);

const verifyForm = document.getElementById("verifyForm");
const otpInput = document.getElementById("otp");
const otpMessage = document.getElementById("otpMessage");

// Check payment details
if (!payment || payment.status !== "PENDING") {

    alert("No pending payment found.");
    window.location.href = "payment.html";

} else {

    document.getElementById("verifyAmount").textContent =
        payment.amount;

    document.getElementById("verifyMethod").textContent =
        payment.method;
}

// OTP verification
verifyForm.addEventListener("submit", function(event) {

    event.preventDefault();

    const enteredOTP = otpInput.value.trim();

    if (!/^[0-9]{6}$/.test(enteredOTP)) {

        otpMessage.textContent =
            "Please enter a valid 6-digit OTP.";

        otpMessage.style.color = "red";
        return;
    }

    if (enteredOTP === "123456") {

        payment.status = "SUCCESS";
        payment.transactionId = "DINE" + Date.now();

    } else {

        payment.status = "FAILED";
    }

    localStorage.setItem(
        "dinePayPayment",
        JSON.stringify(payment)
    );

    window.location.href = "payment-result.html";
});