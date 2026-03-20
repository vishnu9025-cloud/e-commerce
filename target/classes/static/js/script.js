document.addEventListener('DOMContentLoaded', function() {
    console.log("Welcome to SportZone!");

    // Login/Register Toggle
    const showRegisterBtn = document.getElementById('show-register');
    const showLoginBtn = document.getElementById('show-login');
    const loginSide = document.getElementById('login-side');
    const registerSide = document.getElementById('register-side');

    if (showRegisterBtn && showLoginBtn && loginSide && registerSide) {
        showRegisterBtn.addEventListener('click', (e) => {
            e.preventDefault();
            loginSide.classList.add('hidden');
            registerSide.classList.remove('hidden');
            registerSide.classList.add('fade-in');
        });

        showLoginBtn.addEventListener('click', (e) => {
            e.preventDefault();
            registerSide.classList.add('hidden');
            loginSide.classList.remove('hidden');
            loginSide.classList.add('fade-in');
        });
    }

    // Product Quantity Controls
    const decrementBtn = document.getElementById('btn-minus');
    const incrementBtn = document.getElementById('btn-plus');
    const qtyInput = document.getElementById('qty-input');

    if (qtyInput) {
        if(decrementBtn) {
            decrementBtn.addEventListener('click', () => {
                let currentVal = parseInt(qtyInput.value);
                if(currentVal > 1) {
                    qtyInput.value = currentVal - 1;
                }
            });
        }
        if(incrementBtn) {
            incrementBtn.addEventListener('click', () => {
                let currentVal = parseInt(qtyInput.value);
                qtyInput.value = currentVal + 1;
            });
        }
    }

    // Size Selection
    const sizeBtns = document.querySelectorAll('.size-select-btn');
    if (sizeBtns.length > 0) {
        sizeBtns.forEach(btn => {
            btn.addEventListener('click', (e) => {
                sizeBtns.forEach(b => b.classList.remove('active'));
                e.target.classList.add('active');
            });
        });
    }
});
