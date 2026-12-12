/* Password visibility and confirmation helpers. */
(function () {
    "use strict";

    function addToggle(input) {
        if (input.dataset.passwordToggleReady === "true") return;
        input.dataset.passwordToggleReady = "true";

        const button = document.createElement("button");
        button.type = "button";
        button.className = "password-toggle";
        button.textContent = "Show";
        button.setAttribute("aria-label", "Show password");

        button.addEventListener("click", function () {
            const visible = input.type === "text";
            input.type = visible ? "password" : "text";
            button.textContent = visible ? "Show" : "Hide";
            button.setAttribute("aria-label", visible ? "Show password" : "Hide password");
        });

        input.insertAdjacentElement("afterend", button);
    }

    document.addEventListener("DOMContentLoaded", function () {
        document.querySelectorAll('input[type="password"][data-toggle-password]')
            .forEach(addToggle);

        document.querySelectorAll('input[name="confirmPassword"]').forEach(function (confirmInput) {
            confirmInput.addEventListener("input", function () {
                const form = confirmInput.form;
                const password = form && form.querySelector('input[name="password"]');
                if (password && confirmInput.value && confirmInput.value !== password.value) {
                    confirmInput.setCustomValidity("Passwords do not match.");
                } else {
                    confirmInput.setCustomValidity("");
                }
            });
        });
    });
})();
