/* Shared client-side validation. This does not replace server-side validation. */
(function () {
    "use strict";

    function showFieldError(field, message) {
        field.setCustomValidity(message || "");
        if (message) field.reportValidity();
    }

    window.validateForm = function (form) {
        if (!form) return false;

        const fields = form.querySelectorAll("input, select, textarea");
        for (const field of fields) {
            field.setCustomValidity("");

            if (field.disabled || field.type === "hidden") continue;

            if (field.required && !String(field.value || "").trim()) {
                showFieldError(field, "Please complete this field.");
                field.focus();
                return false;
            }

            if (field.type === "email" && field.value.trim()) {
                const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                if (!emailPattern.test(field.value.trim())) {
                    showFieldError(field, "Please enter a valid email address.");
                    field.focus();
                    return false;
                }
            }

            if (field.minLength > 0 && field.value && field.value.length < field.minLength) {
                showFieldError(field, "Please enter at least " + field.minLength + " characters.");
                field.focus();
                return false;
            }

            if (field.type === "password" && field.value && field.value.length < 8) {
                showFieldError(field, "Password must contain at least 8 characters.");
                field.focus();
                return false;
            }
        }

        return true;
    };

    document.addEventListener("submit", function (event) {
        const form = event.target;
        if (form.matches("form[data-validate]") && !window.validateForm(form)) {
            event.preventDefault();
        }
    });
})();
