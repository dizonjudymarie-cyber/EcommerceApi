const BASE_URL = "http://localhost:8080/api/products";

// GET
async function fetchProducts() {
    try {
        const res = await fetch(BASE_URL);

        if (!res.ok) throw new Error("Failed to fetch");

        return await res.json();

    } catch (err) {
        console.error(err);
        return [];
    }
}

// POST
async function addProduct(product) {
    try {
        const res = await fetch(BASE_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(product)
        });

        if (!res.ok) throw new Error("Failed to add product");

        return await res.json();

    } catch (err) {
        console.error(err);
    }
}

// DELETE
async function deleteProduct(id) {
    try {
        const res = await fetch(`${BASE_URL}/${id}`, {
            method: "DELETE"
        });

        if (!res.ok) throw new Error("Failed to delete");

    } catch (err) {
        console.error(err);
    }
}