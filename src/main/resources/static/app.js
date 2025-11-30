const API = "/api/products";

async function loadCategories() {
  const res = await fetch(`${API}/categories`);
  const categories = await res.json();
  const select = document.getElementById("categoryFilter");
  categories.forEach(cat => {
    const opt = document.createElement("option");
    opt.value = cat;
    opt.textContent = cat.charAt(0).toUpperCase() + cat.slice(1);
    select.appendChild(opt);
  });
}

async function loadProducts(category = "") {
  const url = category ? `${API}/category/${category}` : API;
  const res = await fetch(url);
  const products = await res.json();

  const container = document.getElementById("products");
  container.innerHTML = products.map(p => `
    <div class="card">
      <img src="${p.image}" alt="${p.title}">
      <div class="card-body">
        <h3>${p.title.length > 50 ? p.title.substring(0,50)+'...' : p.title}</h3>
        <div class="price">$${p.price}</div>
        <div class="category">${p.category}</div>
      </div>
    </div>
  `).join("");
}

// Event listener
document.getElementById("categoryFilter").addEventListener("change", (e) => {
  loadProducts(e.target.value);
});

// Initial load
loadCategories();
loadProducts();