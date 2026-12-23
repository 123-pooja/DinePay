const payment = JSON.parse(
    localStorage.getItem("dinePayPayment")
);

const resultIcon = document.getElementById("resultIcon");
const resultTitle = document.getElementById("resultTitle");
const resultMessage = document.getElementById("resultMessage");
const transactionId = document.getElementById("transactionId");
const paymentMethod = document.getElementById("paymentMethod");
const paymentStatus = document.getElementById("paymentStatus");
const paymentAmount = document.getElementById("paymentAmount");

if (!payment) {
    alert("No order or payment information found.");
    window.location.href = "index.html";
} else {

    paymentAmount.textContent = `₹${payment.amount}`;
    paymentMethod.textContent = payment.method;

    if (payment.status === "COD") {

        // Cash on Delivery confirmation
        const orderId = "DINE" + Date.now();

        payment.orderId = orderId;

        localStorage.setItem(
            "dinePayPayment",
            JSON.stringify(payment)
        );

        resultIcon.textContent = "📦";
        resultTitle.textContent = "Order Placed Successfully!";
        resultMessage.textContent =
            "Your food order has been placed. Please pay the delivery partner when your order arrives.";

        transactionId.textContent = orderId;
        paymentStatus.textContent = "PAY ON DELIVERY";

        // Clear cart after placing the order
        localStorage.removeItem("dinePayCart");

    } else if (payment.status === "SUCCESS") {

        // Online payment success
        resultIcon.textContent = "✅";
        resultTitle.textContent = "Payment Successful!";
        resultMessage.textContent =
            "Your payment was completed successfully. Your food order is confirmed.";

        transactionId.textContent =
            payment.transactionId || "Not Available";

        paymentStatus.textContent = "SUCCESS";

        localStorage.removeItem("dinePayCart");

    } else {

        // Online payment failure
        resultIcon.textContent = "❌";
        resultTitle.textContent = "Payment Failed!";
        resultMessage.textContent =
            "Your payment could not be completed. Please try again.";

        transactionId.textContent = "Not Generated";
        paymentStatus.textContent = "FAILED";
    }
}