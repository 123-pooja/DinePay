const cart = JSON.parse(localStorage.getItem("dinePayCart")) || [];

const checkoutItems = document.getElementById("checkoutItems");
const checkoutAmount = document.getElementById("checkoutAmount");
const checkoutForm = document.getElementById("checkoutForm");

function displayOrderSummary() {
    const totalItems = cart.reduce(
        (total, item) => total + item.quantity, 0
    );

    const totalAmount = cart.reduce(
        (total, item) => total + item.price * item.quantity, 0
    );

    checkoutItems.textContent = totalItems;
    checkoutAmount.textContent = totalAmount;
}

checkoutForm.addEventListener("submit", function(event) {
    event.preventDefault();

    if (cart.length === 0) {
        alert("Your cart is empty. Please add items first.");
        window.location.href = "index.html";
        return;
    }

    const customer = {
        name: document.getElementById("customerName").value.trim(),
        mobile: document.getElementById("mobile").value.trim(),
        email: document.getElementById("email").value.trim(),
        address: document.getElementById("address").value.trim(),
        city: document.getElementById("city").value.trim(),
        pincode: document.getElementById("pincode").value.trim()
    };

    localStorage.setItem("dinePayCustomer", JSON.stringify(customer));

    window.location.href = "payment.html";
});

displayOrderSummary();