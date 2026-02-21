document.addEventListener('DOMContentLoaded', function () {
    const usernameInput = document.getElementById('username');
    const emailInput = document.getElementById('email');
    const errorMessage = document.getElementById('errorMessage');
    const csrfToken = document.querySelector('input[name="_csrf"]').value;


    const fetchOptions = {
        method : 'GET',
        headers: {
            'Content-Type': 'application/json',
            'X-XSRF-TOKEN': csrfToken,
            'X-Requested-With': 'XMLHttpRequest'
        }
    };


    usernameInput.addEventListener('blur', function () {
        checkAvailability('username', this.value);
    });


    emailInput.addEventListener('blur', function () {
        checkAvailability('email', this.value);
    });

    function checkAvailability(field, value) {
        if (!value) return;

        const endpoint = `/api/check/${field}?${field}=${encodeURIComponent(value)}`;

        fetch(endpoint, fetchOptions)
            .then(response => {
                if (!response.ok) {
                    return response.json().then(errorData => {
                        throw new Error(errorData.message || `The ${field} is already in use.`);
                    });
                }
                return response.json();
            })
            .then(data => {
                    errorMessage.textContent = `${field.charAt(0).toUpperCase() + field.slice(1)} available!`;
                    errorMessage.style.color = 'green';

            })
            .catch(error => {
                errorMessage.textContent = error.message;
                errorMessage.style.color = 'red';
            });
    }


    document.getElementById('RegistrationForm').addEventListener('submit', function (e) {
        const errorElements = document.querySelectorAll('[style="color: red"]');
        if (errorElements.length > 0) {
            e.preventDefault();
            errorMessage.textContent = 'Please fix the mistakes before sending.';
            errorMessage.style.color = 'red';
        }
    });
});
