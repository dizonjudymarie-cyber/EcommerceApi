async function renderProducts() {
    const products = await fetchProducts();

    const container = document.getElementById("product-grid");

    // EMPTY STATE HANDLING
    if (!products || products.length === 0) {
        container.innerHTML = `<p class="empty-state">No products available.</p>`;
        return;
    }

    // Build HTML dynamically
    let html = "";

    products.forEach(product => {
        html += `
            <div class="product-card">
                <h3>${product.name}</h3>
                <p>Price: ₱${product.price}</p>
                <p>Stock: ${product.stock}</p>
            </div>
        `;
    });

    container.innerHTML = html;
}