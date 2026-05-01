async function fetchProducts() {
    try {
        const response = await fetch("http://localhost:8080/api/products");

        // Manual HTTP error handling
        if (!response.ok) {
            throw new Error(`HTTP Error! Status: ${response.status}`);
        }

        const data = await response.json();

        return data;

    } catch (error) {
        console.error("❌ Failed to fetch products:", error.message);
        return [];
    }
}