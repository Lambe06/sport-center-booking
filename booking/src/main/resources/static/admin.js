const API_URL = '/api/courts';


async function loadCourts() {
    try {
        const response = await fetch(API_URL);
        const courts = await response.json();

        const tableBody = document.getElementById('courtsTableBody');
        tableBody.innerHTML = ''; 
        courts.forEach(court => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${court.name}</td>
                <td>${court.sport}</td>
                <td>${court.surfaceType}</td>
                <td>€ ${court.hourlyPrice.toFixed(2)}</td>
                <td>${court.indoor ? 'Indoor' : 'Outdoor'}</td>
                <td>
                    <button class="btn-delete" onclick="deleteCourt(${court.id})">Delete</button>
                </td>
            `;
            tableBody.appendChild(row);
        });
    } catch (error) {
        console.error('Error loading courts:', error);
    }
}


document.getElementById('courtForm').addEventListener('submit', async function (event) {
    event.preventDefault(); // Prevent the browser from reloading the page

    
    const newCourt = {
        name: document.getElementById('name').value,
        sport: document.getElementById('sport').value,
        surfaceType: document.getElementById('surfaceType').value,
        hourlyPrice: parseFloat(document.getElementById('hourlyPrice').value),
        indoor: document.getElementById('indoor').checked
    };

    try {
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(newCourt)
        });

        if (response.ok) {
            document.getElementById('courtForm').reset(); // Clear the form inputs
            loadCourts(); // Refresh the table with the new court
        }
    } catch (error) {
        console.error('Error creating court:', error);
    }
});


async function deleteCourt(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            loadCourts(); // Refresh the table after deletion
        }
    } catch (error) {
        console.error('Error deleting court:', error);
    }
}

// Load courts automatically when the page opens
loadCourts();
