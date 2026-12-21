// DinePay - Food Delivery Application

// Get all food cards
const foodCards = document.querySelectorAll(".food-card");

// Get cart button
const cartButton = document.getElementById("cartButton");

// Load saved cart items
let cart = JSON.parse(localStorage.getItem("dinePayCart")) || [];


// Update cart count
function updateCartCount() {

    const totalItems = cart.reduce(
        (total, item) => total + item.quantity,
        0
    );

    cartButton.textContent = `Cart (${totalItems})`;

}


// Add food item to cart
foodCards.forEach((card) => {

    const addButton = card.querySelector(".add-cart");

    addButton.addEventListener("click", () => {

        const foodName = card.querySelector("h3").textContent;

        const foodPrice = Number(
            card.querySelector("p").textContent.replace("₹", "").trim()
        );

        const foodImage = card.querySelector("img").getAttribute("src");


        // Check whether food item already exists
        const existingItem = cart.find(
            item => item.name === foodName
        );


        if (existingItem) {

            existingItem.quantity++;

        } else {

            cart.push({

                name: foodName,
                price: foodPrice,
                image: foodImage,
                quantity: 1

            });

        }


        // Save cart in localStorage
        localStorage.setItem(
            "dinePayCart",
            JSON.stringify(cart)
        );


        // Update cart count
        updateCartCount();


        alert(foodName + " added to your cart!");

    });

});


// Open dedicated shopping cart page
cartButton.addEventListener("click", () => {

    window.location.href = "cart.html";

});


// Explore food section
function exploreFood() {

    document.getElementById("popular").scrollIntoView({

        behavior: "smooth"

    });

}


// Load cart count when homepage opens
updateCartCount();