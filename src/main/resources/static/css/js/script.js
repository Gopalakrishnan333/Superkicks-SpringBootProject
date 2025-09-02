// SEARCH FUNCTION
const searchBox = document.querySelector(".search-box");
const products = document.querySelectorAll(".product-card");

searchBox.addEventListener("keyup", function () {
  let value = this.value.toLowerCase();
  products.forEach(product => {
    let name = product.getAttribute("data-name").toLowerCase();
    if (name.includes(value)) {
      product.style.display = "block";
    } else {
      product.style.display = "none";
    }
  });
});

// WISHLIST TOGGLE
const wishlists = document.querySelectorAll(".wishlist");
wishlists.forEach(heart => {
  heart.addEventListener("click", () => {
    heart.classList.toggle("active");
  });
});

// CART FUNCTIONALITY
const cartSidebar = document.getElementById("cart-sidebar");
const cartItems = document.getElementById("cart-items");
const cartTotal = document.getElementById("cart-total");
const closeCartBtn = document.getElementById("close-cart");
const addCartButtons = document.querySelectorAll(".add-cart");

let cart = [];
let total = 0;

// Add to cart
addCartButtons.forEach(btn => {
  btn.addEventListener("click", e => {
    const productCard = e.target.closest(".product-card");
    const name = productCard.querySelector("p").innerText;
    const price = parseFloat(productCard.querySelector("span").innerText.replace("$",""));

    cart.push({ name, price });
    total += price;

    updateCart();
    cartSidebar.classList.add("active");
  });
});

// Update cart UI
function updateCart() {
  cartItems.innerHTML = "";
  cart.forEach(item => {
    let li = document.createElement("li");
    li.textContent = `${item.name} - $${item.price.toFixed(2)}`;
    cartItems.appendChild(li);
  });
  cartTotal.textContent = `Total: $${total.toFixed(2)}`;
}

// Close cart
closeCartBtn.addEventListener("click", () => {
  cartSidebar.classList.remove("active");
});

// Open cart from navbar icon
document.querySelector(".fa-shopping-cart").addEventListener("click", () => {
  cartSidebar.classList.add("active");
});



let cartCount = 0;
const cartDisplay = document.getElementById("cart-count");

// Add to Cart
document.querySelectorAll(".add-cart").forEach(button => {
  button.addEventListener("click", () => {
    cartCount++;
    cartDisplay.textContent = cartCount;
    alert("Added to cart!");
  });
});

// Delete Product
document.querySelectorAll(".delete").forEach(button => {
  button.addEventListener("click", (e) => {
    const card = e.target.closest(".product-card");
    card.remove();
  });
});


