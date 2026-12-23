const cart = JSON.parse(localStorage.getItem("dinePayCart")) || [];

const paymentForm = document.getElementById("paymentForm");
const paymentAmount = document.getElementById("paymentAmount");
const codAmount = document.getElementById("codAmount");

const upiSection = document.getElementById("upiSection");
const cardSection = document.getElementById("cardSection");
const netBankingSection = document.getElementById("netBankingSection");
const codSection = document.getElementById("codSection");

let totalAmount = 0;

cart.forEach(item => {
    totalAmount += item.price * item.quantity;
});

if (cart.length === 0) {
    alert("Your cart is empty!");
    window.location.href = "index.html";
} else {
    paymentAmount.textContent = `₹${totalAmount}`;
    codAmount.textContent = `₹${totalAmount}`;
}

const sections = [
    upiSection,
    cardSection,
    netBankingSection,
    codSection
];

function hideAllSections() {
    sections.forEach(section => {
        section.hidden = true;
    });

    document.querySelectorAll(
        "#upiSection input, #cardSection input, #netBankingSection select"
    ).forEach(field => {
        field.required = false;
    });
}

// Display the selected payment method
document.querySelectorAll(
    'input[name="paymentMethod"]'
).forEach(radio => {

    radio.addEventListener("change", function () {

        hideAllSections();

        if (this.value === "UPI") {
            upiSection.hidden = false;
        }

        else if (this.value === "Debit Card") {
            cardSection.hidden = false;

            document.getElementById("cardName").required = true;
            document.getElementById("cardNumber").required = true;
            document.getElementById("expiry").required = true;
            document.getElementById("cvv").required = true;
        }

        else if (this.value === "Net Banking") {
            netBankingSection.hidden = false;

            document.getElementById("bankName").required = true;
        }

        else if (this.value === "COD") {
            codSection.hidden = false;
        }
    });
});

// Handle payment submission
paymentForm.addEventListener("submit", function (event) {

    event.preventDefault();

    if (cart.length === 0) {
        alert("Your cart is empty!");
        window.location.href = "index.html";
        return;
    }

    const selectedMethod = document.querySelector(
        'input[name="paymentMethod"]:checked'
    );

    if (!selectedMethod) {
        alert("Please select a payment method.");
        return;
    }

    const method = selectedMethod.value;

    const payment = {
        amount: totalAmount,
        method: method,
        status: "PENDING",
        bank: null,
        transactionId: null
    };

    // Debit Card validation
    if (method === "Debit Card") {

        const cardName =
            document.getElementById("cardName").value.trim();

        const cardNumber =
            document.getElementById("cardNumber").value.replace(/\s/g, "");

        const expiry =
            document.getElementById("expiry").value;

        const cvv =
            document.getElementById("cvv").value;

        if (!cardName) {
            alert("Please enter the cardholder name.");
            return;
        }

        if (!/^\d{12,19}$/.test(cardNumber)) {
            alert("Please enter valid demo card details.");
            return;
        }

        if (!expiry) {
            alert("Please select the expiry date.");
            return;
        }

        if (!/^\d{3}$/.test(cvv)) {
            alert("Please enter a valid demo CVV.");
            return;
        }
    }

    // Net Banking validation
    if (method === "Net Banking") {

        const bank = document.getElementById("bankName").value;

        if (!bank) {
            alert("Please select a bank.");
            return;
        }

        payment.bank = bank;
    }

    // Save payment information
    localStorage.setItem(
        "dinePayPayment",
        JSON.stringify(payment)
    );

    // Cash on Delivery
    if (method === "COD") {

        payment.status = "COD";

        localStorage.setItem(
            "dinePayPayment",
            JSON.stringify(payment)
        );

        window.location.href = "payment-result.html";
    }

    // Net Banking
    else if (method === "Net Banking") {

        window.location.href = "bank-login.html";
    }

    // UPI and Debit Card
    else {

        window.location.href = "verify-payment.html";
    }
});