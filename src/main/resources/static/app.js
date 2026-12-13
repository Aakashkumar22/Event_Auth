const API_URL = 'http://localhost:8081/api';
let token = localStorage.getItem('token') || null;
let userRole = localStorage.getItem('role') || null;
let isRegisterMode = false;

// --- INITIALIZATION ---
window.onload = () => {
    if (token) {
        showApp();
    } else {
        document.getElementById('auth-section').classList.remove('hidden');
    }
};

// --- AUTHENTICATION ---
function toggleAuthMode() {
    isRegisterMode = !isRegisterMode;
    document.getElementById('auth-title').innerText = isRegisterMode ? 'Register' : 'Login';
    document.getElementById('auth-submit-btn').innerText = isRegisterMode ? 'Register' : 'Login';
    document.getElementById('name-field').style.display = isRegisterMode ? 'block' : 'none';
    document.getElementById('toggle-auth').innerText = isRegisterMode ? 'Already have an account? Login' : 'Need an account? Register';
    document.getElementById('auth-error').classList.add('hidden');
}

//async function handleAuth(e) {
//    e.preventDefault();
//    const email = document.getElementById('email').value;
//    const password = document.getElementById('password').value;
//    const name = document.getElementById('name').value;
//
//    const endpoint = isRegisterMode ? '/auth/register' : '/auth/login';
//    const body = isRegisterMode ? { name, email, password } : { email, password };
//
//    try {
//        const res = await fetch(`${API_URL}${endpoint}`, {
//            method: 'POST',
//            headers: { 'Content-Type': 'application/json' },
//            body: JSON.stringify(body)
//        });
//
//        const data = await res.json();
//
//        if (!res.ok) throw new Error(data.message || 'Authentication failed');
//
//        if (!isRegisterMode) {
//            // Login successful
//            token = data.token;
//            userRole = data.role;
//            localStorage.setItem('token', token);
//            localStorage.setItem('role', userRole);
//            showApp();
//        } else {
//            alert('Registration successful! Please login.');
//            toggleAuthMode();
//        }
//    } catch (err) {
//        const errEl = document.getElementById('auth-error');
//        errEl.innerText = err.message;
//        errEl.classList.remove('hidden');
//    }
//}

async function handleAuth(e) {
    e.preventDefault();
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    const name = document.getElementById('name').value;

    const endpoint = isRegisterMode ? '/auth/register' : '/auth/login';
    const body = isRegisterMode ? { name, email, password } : { email, password };

    try {
        const res = await fetch(`${API_URL}${endpoint}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });

        // NEW FIX: If the response is not OK, don't try to parse JSON
        if (!res.ok) {
            let errorMessage = 'Authentication failed';
            try {
                const errorData = await res.json();
                errorMessage = errorData.message || errorMessage;
            } catch (e) {
                // If the backend sent an empty body, we just use the default message
                if (res.status === 500) errorMessage = "Email already exists or server error";
            }
            throw new Error(errorMessage);
        }

        const data = await res.json(); // This is safe now

        if (!isRegisterMode) {
            token = data.token;
            userRole = data.role;
            localStorage.setItem('token', token);
            localStorage.setItem('role', userRole);
            showApp();
        } else {
            alert('Registration successful! Please login.');
            toggleAuthMode();
        }
    } catch (err) {
        const errEl = document.getElementById('auth-error');
        errEl.innerText = err.message;
        errEl.classList.remove('hidden');
    }
}

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    window.location.reload();
}

function showApp() {
    document.getElementById('auth-section').classList.add('hidden');
    document.getElementById('nav-links').classList.remove('hidden');
    if (userRole === 'ADMIN') {
        document.getElementById('admin-nav-btn').classList.remove('hidden');
    }
    showSection('events');
}

///// --- NAVIGATION ---
   function showSection(section) {
       document.getElementById('events-section').classList.add('hidden');
       document.getElementById('bookings-section').classList.add('hidden');
       document.getElementById('admin-section').classList.add('hidden');

       if (section === 'events') {
           document.getElementById('events-section').classList.remove('hidden');
           loadEvents();
       } else if (section === 'bookings') {
           document.getElementById('bookings-section').classList.remove('hidden');
           loadBookings();
       } else if (section === 'admin') {
           document.getElementById('admin-section').classList.remove('hidden');
       }
   }

   // --- EVENTS & ADMIN CONTROLS ---
   async function loadEvents() {
       const res = await fetch(`${API_URL}/events`, {
           headers: { 'Authorization': `Bearer ${token}` }
       });
       const events = await res.json();

       const grid = document.getElementById('events-grid');
       grid.innerHTML = '';

       events.forEach(event => {
           const isPast = new Date(event.dateTime) < new Date();
           const formattedDate = new Date(event.dateTime).toISOString().slice(0, 16);

           let adminControls = '';
           if (userRole === 'ADMIN') {
               adminControls = `
                   <div class="mt-4 pt-4 border-t border-gray-200 grid grid-cols-2 gap-2">
                       <button onclick="showUpdateForm(${event.id}, '${event.eventCode}', '${event.name}', '${event.venue}', '${event.category}', '${formattedDate}', ${event.ticketPrice}, ${event.seatsAvailable})"
                           class="bg-yellow-100 text-yellow-700 font-bold py-2 rounded hover:bg-yellow-200 text-sm">Update</button>
                       <button onclick="addSeats(${event.id})"
                           class="bg-blue-100 text-blue-700 font-bold py-2 rounded hover:bg-blue-200 text-sm">Add Seats</button>
                       <button onclick="deleteEvent(${event.id})"
                           class="col-span-2 bg-red-100 text-red-700 font-bold py-2 rounded hover:bg-red-200 text-sm">Delete Event</button>
                   </div>
               `;
           }

           const card = document.createElement('div');
           card.className = 'bg-white rounded-lg shadow-md p-6 border-t-4 border-indigo-500';
           card.innerHTML = `
               <h3 class="text-xl font-bold text-gray-800">${event.name}</h3>
               <p class="text-gray-600 text-sm mb-2">${event.venue} | ${event.category}</p>
               <p class="text-gray-500 text-sm mb-4">${new Date(event.dateTime).toLocaleString()}</p>
               <p class="text-xs text-gray-400 mb-4">Code: ${event.eventCode}</p>
               <div class="flex justify-between items-center mb-4">
                   <span class="text-lg font-bold text-indigo-600">$${event.ticketPrice}</span>
                   <span class="text-sm ${event.seatsAvailable > 0 ? 'text-green-600' : 'text-red-600'}">${event.seatsAvailable} seats left</span>
               </div>
               <button onclick="bookTicket(${event.id})" ${isPast || event.seatsAvailable === 0 ? 'disabled' : ''}
                   class="w-full ${isPast || event.seatsAvailable === 0 ? 'bg-gray-400' : 'bg-indigo-600 hover:bg-indigo-700'} text-white font-bold py-2 rounded transition">
                   ${isPast ? 'Event Passed' : (event.seatsAvailable === 0 ? 'Sold Out' : 'Book Ticket')}
               </button>
               ${adminControls}
           `;
           grid.appendChild(card);
       });
   }

   function showUpdateForm(id, code, name, venue, category, date, price, seats) {
       document.getElementById('update-event-container').classList.remove('hidden');
       document.getElementById('upd-ev-id').value = id;
       document.getElementById('upd-ev-code').value = code;
       document.getElementById('upd-ev-name').value = name;
       document.getElementById('upd-ev-venue').value = venue;
       document.getElementById('upd-ev-category').value = category;
       document.getElementById('upd-ev-date').value = date;
       document.getElementById('upd-ev-price').value = price;
       document.getElementById('upd-ev-seats').value = seats;
       document.getElementById('update-event-container').scrollIntoView({ behavior: 'smooth' });
   }

   function cancelUpdate() {
       document.getElementById('update-event-container').classList.add('hidden');
   }

   async function updateEvent(e) {
       e.preventDefault();
       const id = document.getElementById('upd-ev-id').value;

       const eventData = {
           eventCode: document.getElementById('upd-ev-code').value,
           name: document.getElementById('upd-ev-name').value,
           venue: document.getElementById('upd-ev-venue').value,
           category: document.getElementById('upd-ev-category').value,
           dateTime: document.getElementById('upd-ev-date').value,
           ticketPrice: parseFloat(document.getElementById('upd-ev-price').value),
           seatsAvailable: parseInt(document.getElementById('upd-ev-seats').value)
       };

       try {
           const res = await fetch(`${API_URL}/events/${id}`, {
               method: 'PUT',
               headers: { 'Content-Type': 'application/json', 'Authorization': `Bearer ${token}` },
               body: JSON.stringify(eventData)
           });

           if (!res.ok) {
               const err = await res.json();
               throw new Error(err.message || 'Failed to update event');
           }

           alert('Event updated successfully!');
           cancelUpdate();
           loadEvents();
       } catch (err) {
           alert(err.message);
       }
   }

   async function deleteEvent(id) {
       if (!confirm("Are you sure you want to delete this event? This will also delete all associated bookings.")) return;

       try {
           const res = await fetch(`${API_URL}/events/${id}`, {
               method: 'DELETE',
               headers: { 'Authorization': `Bearer ${token}` }
           });

           if (!res.ok) throw new Error('Failed to delete event');

           alert('Event deleted.');
           loadEvents();
       } catch (err) {
           alert(err.message);
       }
   }

   async function addSeats(id) {
       const seats = prompt("How many seats do you want to add?", "10");
       if (!seats || isNaN(seats) || seats <= 0) return;

       try {
           const res = await fetch(`${API_URL}/events/${id}/add-seats`, {
               method: 'POST',
               headers: { 'Content-Type': 'application/json', 'Authorization': `Bearer ${token}` },
               body: JSON.stringify({ seats: parseInt(seats) })
           });

           if (!res.ok) throw new Error('Failed to add seats');

           alert('Seats added successfully!');
           loadEvents();
       } catch (err) {
           alert(err.message);
       }
   }

   // --- BOOKINGS ---
   async function bookTicket(eventId) {
       const tickets = prompt("How many tickets do you want to book?", "1");
       if (!tickets) return;

       try {
           const res = await fetch(`${API_URL}/events/${eventId}/book`, {
               method: 'POST',
               headers: { 'Content-Type': 'application/json', 'Authorization': `Bearer ${token}` },
               body: JSON.stringify({ tickets: parseInt(tickets) })
           });

           if (!res.ok) {
               const err = await res.json();
               throw new Error(err.message || 'Booking failed');
           }

           alert('Booking successful!');
           loadEvents();
       } catch (err) {
           alert(err.message);
       }
   }
async function bookTicket(eventId) {
    const tickets = prompt("How many tickets do you want to book?", "1");
    if (!tickets) return;

    try {
        const res = await fetch(`${API_URL}/events/${eventId}/book`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify({ tickets: parseInt(tickets) })
        });

        if (!res.ok) {
            const err = await res.json();
            throw new Error(err.message || 'Booking failed');
        }

        alert('Booking successful!');
        loadEvents();
    } catch (err) {
        alert(err.message);
    }
}

// --- BOOKINGS ---
async function loadBookings() {
    const res = await fetch(`${API_URL}/bookings/me`, {
        headers: { 'Authorization': `Bearer ${token}` }
    });
    const bookings = await res.json();

    const list = document.getElementById('bookings-list');
    list.innerHTML = '';

    if (bookings.length === 0) {
        list.innerHTML = '<p class="text-gray-500">You have no bookings yet.</p>';
        return;
    }

    bookings.forEach(booking => {
        const canCancel = booking.status === 'CONFIRMED' && new Date(booking.event.dateTime) > new Date();
        const item = document.createElement('div');
        item.className = 'bg-white p-4 rounded-lg shadow border-l-4 border-indigo-500 flex justify-between items-center';
        item.innerHTML = `
            <div>
                <h4 class="font-bold text-gray-800">${booking.event.name}</h4>
                <p class="text-sm text-gray-600">${booking.numberOfTickets} tickets | Total: $${booking.totalPrice}</p>
                <p class="text-xs text-gray-500 mt-1">Status: <span class="${booking.status === 'CONFIRMED' ? 'text-green-600' : 'text-red-600'}">${booking.status}</span></p>
            </div>
            ${canCancel ? `<button onclick="cancelBooking(${booking.id})" class="bg-red-100 text-red-600 px-4 py-2 rounded hover:bg-red-200 transition">Cancel</button>` : ''}
        `;
        list.appendChild(item);
    });
}

async function cancelBooking(bookingId) {
    if (!confirm("Are you sure you want to cancel this booking?")) return;

    try {
        const res = await fetch(`${API_URL}/bookings/${bookingId}/cancel`, {
            method: 'POST',
            headers: { 'Authorization': `Bearer ${token}` }
        });

        if (!res.ok) throw new Error('Cancellation failed');

        alert('Booking cancelled.');
        loadBookings();
    } catch (err) {
        alert(err.message);
    }
}

// --- ADMIN ---
async function createEvent(e) {
    e.preventDefault();

    const eventData = {
        eventCode: document.getElementById('ev-code').value,
        name: document.getElementById('ev-name').value,
        venue: document.getElementById('ev-venue').value,
        category: document.getElementById('ev-category').value,
        dateTime: document.getElementById('ev-date').value,
        ticketPrice: parseFloat(document.getElementById('ev-price').value),
        seatsAvailable: parseInt(document.getElementById('ev-seats').value)
    };

    try {
        const res = await fetch(`${API_URL}/events`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify(eventData)
        });

        if (!res.ok) {
            const err = await res.json();
            throw new Error(err.message || 'Failed to create event');
        }

        alert('Event created successfully!');
        document.getElementById('create-event-form').reset();
        showSection('events');
    } catch (err) {
        alert(err.message);
    }
}