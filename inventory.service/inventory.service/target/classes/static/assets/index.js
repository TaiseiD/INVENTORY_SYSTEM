let isEditMode = false;
let currentEditId = null;

async function loadInventory() {
    try {
        const response = await fetch('/api/inventory/items');
        if (!response.ok) throw new Error("Fetch failed");
        const items = await response.json();
        const body = document.getElementById('inventory-body');
        body.innerHTML = '';

        items.forEach(item => {
            const isLow = item.quantity <= item.reorderLevel;
            body.innerHTML += `
                <tr>
                    <td>${item.name}</td>
                    <td>${item.quantity}</td>
                    <td>${item.unit}</td>
                    <td style="color: ${isLow ? 'red' : 'green'}; font-weight: bold;">
                        ${isLow ? 'REORDER' : 'OK'}
                    </td>
                    <td>
                        <button onclick='prepareEdit(${JSON.stringify(item)})'
                            style="background:orange;
                            color:white;
                            border:none;
                            border-radius:4px;
                            cursor:pointer;
                            padding: 5px;"> UPDATE </button>
                    </td>
                    <td>
                        <button onclick="deleteItem(${item.id})"
                            style="background:red;
                            color:white;
                            border:none;
                            border-radius:4px;
                            cursor:pointer;
                            padding: 5px;"> DELETE </button>
                    </td>
                </tr>`;
        });
    } catch (error) {
        console.error("Error loading inventory:", error);
    }
}

function prepareEdit(item) {
    isEditMode = true;
    currentEditId = item.id;
    document.getElementById('name').value = item.name;
    document.getElementById('qty').value = item.quantity;
    document.getElementById('unit').value = item.unit;
    document.getElementById('reorder').value = item.reorderLevel;
    document.getElementById('submit-btn').innerText = "Update Item";
}

async function handleSubmit() {
    const item = {
        name: document.getElementById('name').value,
        quantity: parseFloat(document.getElementById('qty').value) || 0,
        unit: document.getElementById('unit').value,
        reorderLevel: parseFloat(document.getElementById('reorder').value) || 0
    };

    const url = isEditMode ? `/api/inventory/items/${currentEditId}` : '/api/inventory/items';
    const method = isEditMode ? 'PUT' : 'POST';

    try {
        const response = await fetch(url, {
            method: method,
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(item)
        });

        if (response.ok) {
            resetForm();
            loadInventory();
        } else {
            alert("Action failed. Check console for details.");
        }
    } catch (err) {
        console.error("Network error:", err);
    }
}

async function deleteItem(id) {
    if (confirm("Delete this item?")) {
        const response = await fetch(`/api/inventory/items/${id}`, { method: 'DELETE' });
        if (response.ok) loadInventory();
    }
}

function resetForm() {
    isEditMode = false;
    currentEditId = null;
    document.getElementById('name').value = '';
    document.getElementById('qty').value = '';
    document.getElementById('unit').value = "";
    document.getElementById('reorder').value = '';
    document.getElementById('submit-btn').innerText = "Add Item";
}

loadInventory();