const payment = JSON.parse(
    localStorage.getItem("dinePayPayment")
);

const selectedBank = document.getElementById("selectedBank");
const bankAmount = document.getElementById("bankAmount");
const bankLoginForm = document.getElementById("bankLoginForm");

if (!payment || payment.method !== "Net Banking") {
    alert("Please select Net Banking first.");
    window.location.href = "payment.html";
} else {
    selectedBank.textContent = payment.bank;
    bankAmount.textContent = `₹${payment.amount}`;
}

bankLoginForm.addEventListener("submit", function (event) {

    event.preventDefault();

    const username =
        document.getElementById("bankUsername").value.trim();

    const password =
        document.getElementById("bankPassword").value.trim();

    // Demo credentials only
    if (username === "demoUser" && password === "demo123") {

        payment.bankAuthentication = "SUCCESS";

        localStorage.setItem(
            "dinePayPayment",
            JSON.stringify(payment)
        );

        window.location.href = "verify-payment.html";

    } else {
        alert("Invalid demo banking credentials. Please try again.");
    }
});