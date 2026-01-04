const apiUrl = 'http://localhost:8080';

// Donor form submission
document.addEventListener('DOMContentLoaded', () => {
    const donorForm = document.getElementById('donorForm');
    if (donorForm) {
        donorForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const donor = {
                name: document.getElementById('name').value,
                age: parseInt(document.getElementById('age').value),
                gender: document.getElementById('gender').value,
                bloodGroup: document.getElementById('bloodGroup').value,
                phone: document.getElementById('phone').value,
                email: document.getElementById('email').value,
                address: document.getElementById('address').value,
                lastDonationDate: document.getElementById('lastDonationDate').value
            };
            const res = await fetch(`${apiUrl}/donors/register`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(donor)
            });
            if (res.ok) {
                alert('Donor registered successfully!');
                loadDonors();
                donorForm.reset();
            } else {
                alert('Error registering donor');
            }
        });

        // Load donors
        async function loadDonors() {
            const res = await fetch(`${apiUrl}/donors`);
            const donors = await res.json();
            const list = document.getElementById('donorList');
            list.innerHTML = '';
            donors.forEach(d => {
                const li = document.createElement('li');
                li.textContent = `${d.id} - ${d.name} (${d.bloodGroup})`;
                list.appendChild(li);
            });
        }
        loadDonors();
    }
});
