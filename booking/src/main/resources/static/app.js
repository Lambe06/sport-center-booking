const COURTS_API = '/api/courts';
const BOOKINGS_API = '/api/bookings';

async function loadClientCourts(){
try {
    const response = await fetch(COURTS_API); 
    const courts = await response.json(); //trasform in json

    const courtSelect = document.getElementById('courtSelect');
    const tableBody = document.getElementById('clientsCourtsTableBody');


        tableBody.innerHTML = '';

        courts.forEach(court => {
            // Add option to the dropdown menu
            const option = document.createElement('option');
            option.value = court.id;
            option.textContent = `${court.name} (${court.sport} - €${court.hourlyPrice.toFixed(2)}/h)`;
            courtSelect.appendChild(option);

            // Add row to the read-only rates table
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${court.name}</td>
                <td>${court.sport}</td>
                <td>${court.surfaceType}</td>
                <td>€ ${court.hourlyPrice.toFixed(2)}</td>
                <td>${court.indoor ? 'Indoor' : 'Outdoor'}</td>
            `;
            tableBody.appendChild(row);
        });
    } catch (error) {
        console.error('Error loading courts:', error);
    }
}

document.getElementById('bookingForm').addEventListener('submit', async function (event) {
    event.preventDefault();

    const selectedCourtId = document.getElementById('courtSelect').value;

    const newBooking = {
        court: { id: parseInt(selectedCourtId) },
        customerName: document.getElementById('customerName').value,
        bookingDate: document.getElementById('bookingDate').value,
        startTime: document.getElementById('startTime').value,
        endTime: document.getElementById('endTime').value
    };

    try {
        const response = await fetch(BOOKINGS_API, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(newBooking)
        });

        if (response.ok) {
            alert('Booking confirmed successfully!');
            document.getElementById('bookingForm').reset();
        } else {
            const errorMessage = await response.text();
            alert('Booking failed: ' + errorMessage);
        }
    } catch (error) {
        console.error('Error creating booking:', error);
    }
});

// Initialize the page
loadClientCourts();