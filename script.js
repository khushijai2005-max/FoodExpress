
let cart = [];

function addToCart(name, price) {
    let existing = cart.find(item => item.name === name);

    if (existing) {
        existing.quantity++;
    } else {
        cart.push({
            name: name,
            price: price,
            quantity: 1
        });
    }

    updateCart();
}

function updateCart() {
    let cartItems = document.getElementById("cart-items");
    let total = 0;
    let count = 0;

    cartItems.innerHTML = "";

    if (cart.length === 0) {
        cartItems.innerHTML = "<p>Your cart is empty.</p>";
    }

    cart.forEach((item, index) => {
        total += item.price * item.quantity;
        count += item.quantity;

        cartItems.innerHTML += `
            <div class="cart-row">
                <span>${item.name}</span>
                <span>₹${item.price}</span>
                <span>
                    <button class="quantity-btn"
                    onclick="changeQuantity(${index},-1)">-</button>

                    ${item.quantity}

                    <button class="quantity-btn"
                    onclick="changeQuantity(${index},1)">+</button>
                </span>
                <button class="remove-btn"
                onclick="removeItem(${index})">Remove</button>
            </div>
        `;
    });

    document.getElementById("total").innerText = total;
    document.getElementById("cart-count").innerText = count;
}

function changeQuantity(index, amount) {
    cart[index].quantity += amount;

    if (cart[index].quantity <= 0) {
        cart.splice(index, 1);
    }

    updateCart();
}

function removeItem(index) {
    cart.splice(index, 1);
    updateCart();
}

// Search food
document.getElementById("search").addEventListener("input", function() {
    let searchValue = this.value.toLowerCase();

    document.querySelectorAll(".food-card").forEach(card => {
        let foodName = card.dataset.name.toLowerCase();

        card.style.display =
            foodName.includes(searchValue) ? "block" : "none";
    });
});

// Open checkout
function showCheckout() {
    if (cart.length === 0) {
        alert("Please add food to your cart first!");
        return;
    }

    document.getElementById("checkout").style.display = "block";
    document.getElementById("checkout").scrollIntoView();
}

// Place order
document.getElementById("checkout-form")
.addEventListener("submit", function(event) {
    event.preventDefault();

    if (cart.length === 0) {
        alert("Your cart is empty!");
        return;
    }

    let orderId = "FE" + Date.now().toString().slice(-6);

    document.getElementById("order-id").innerText = orderId;

    document.getElementById("checkout").style.display = "none";
    document.getElementById("cart").style.display = "none";
    document.getElementById("menu").style.display = "none";

    document.getElementById("confirmation").style.display = "block";
    document.getElementById("confirmation").scrollIntoView();

    cart = [];
    updateCart();
});
