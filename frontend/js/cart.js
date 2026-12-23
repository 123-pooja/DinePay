// DinePay Shopping Cart

let cart = JSON.parse(localStorage.getItem("dinePayCart")) || [];

// Save cart to LocalStorage
function saveCart() {
    localStorage.setItem("dinePayCart", JSON.stringify(cart));
}

// Display cart items
function displayCart() {
    const cartItems = document.getElementById("cartItems");

    cartItems.innerHTML = "";

    let totalAmount = 0;
    let totalItems = 0;

    if (cart.length === 0) {
        cartItems.innerHTML = `
            <div class="empty-cart">
                <h3>Your cart is empty!</h3>
                <p>Add some delicious food to continue.</p>
            </div>
        `;
    }

    cart.forEach((item, index) => {
        const subtotal = item.price * item.quantity;

        totalAmount += subtotal;
        totalItems += item.quantity;

        const cartCard = document.createElement("div");
        cartCard.className = "food-card";

        cartCard.innerHTML = `
            <img src="${item.image}" alt="${item.name}">

            <div class="food-details">
                <h3>${item.name}</h3>

                <p>Price: ₹${item.price}</p>

                <p>Quantity: ${item.quantity}</p>

                <p>Subtotal: ₹${subtotal}</p>

                <div class="cart-actions">
                    <button onclick="decreaseQuantity(${index})">
                        -
                    </button>

                    <button onclick="increaseQuantity(${index})">
                        +
                    </button>

                    <button onclick="removeItem(${index})">
                        Remove
                    </button>
                </div>
            </div>
        `;

        cartItems.appendChild(cartCard);
    });

    document.getElementById("totalItems").textContent = totalItems;
    document.getElementById("totalAmount").textContent = totalAmount;
}

// Increase item quantity
function increaseQuantity(index) {
    cart[index].quantity++;

    saveCart();
    displayCart();
}

// Decrease item quantity
function decreaseQuantity(index) {
    cart[index].quantity--;

    if (cart[index].quantity <= 0) {
        cart.splice(index, 1);
    }

    saveCart();
    displayCart();
}

// Remove item from cart
function removeItem(index) {
    cart.splice(index, 1);

    saveCart();
    displayCart();
}

// Proceed to checkout
function proceedToCheckout() {
    if (cart.length === 0) {
        alert("Please add food items to your cart!");
        return;
    }

    window.location.href = "checkout.html";
}

// Display cart when page loads
displayCart();