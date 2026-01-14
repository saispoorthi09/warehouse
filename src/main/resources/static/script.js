const API_BASE = '/api/warehouse';

async function loadSlots() {
    try {
        // Use a timestamp to bypass browser cache
        const response = await fetch(`${API_BASE}/slots?t=${Date.now()}`);
        const slots = await response.json();
        
        const container = document.getElementById('grid');
        if (!container) return;

        container.innerHTML = slots.map(s => {
            // Check if occupied via boolean OR presence of product object
            const occupied = s.occupied === true || s.currentProduct != null;
            
            // Safety: If product is null but occupied is true, show 'In Use'
            const productName = s.currentProduct?.name || (occupied ? "In Use" : "FREE");

            return `
                <div class="p-3 border rounded-md text-center transition-all 
                    ${occupied ? 'bg-indigo-600 text-white' : 'bg-gray-50 border-gray-200'}">
                    <div class="text-[10px] uppercase opacity-70 font-bold">${s.id}</div>
                    <div class="text-xs mt-1 font-semibold truncate">${productName}</div>
                    <div class="text-[8px] mt-1">${s.zone || 'N/A'}</div>
                </div>
            `;
        }).join('');
    } catch (err) {
        console.error("Failed to load inventory:", err);
    }
}

async function addProduct() {
    const data = {
        name: document.getElementById('name').value,
        size: document.getElementById('size').value,
        unit: document.getElementById('unit').value,
        demand: document.getElementById('demand').value,
        expiryDate: document.getElementById('expiry').value || null
    };

    try {
        const response = await fetch(`${API_BASE}/add`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });
        const result = await response.text();
        alert(result);
        
        // Refresh grid
        loadSlots();
    } catch (err) {
        console.error("Error adding product:", err);
    }
}

window.onload = loadSlots;