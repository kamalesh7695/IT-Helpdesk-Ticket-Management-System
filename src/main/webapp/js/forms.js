/* Form usability helpers. Form submission is left to the configured HTML action. */
(function () {
    "use strict";

    document.addEventListener("DOMContentLoaded", function () {
        document.querySelectorAll("form").forEach(function (form) {
            form.addEventListener("submit", function () {
                const submit = form.querySelector('button[type="submit"], input[type="submit"]');
                if (!submit) return;

                if (form.checkValidity()) {
                    submit.dataset.originalText = submit.textContent || submit.value || "";
                    submit.disabled = true;
                    if (submit.tagName === "BUTTON") submit.textContent = "Please wait...";
                    else submit.value = "Please wait...";
                }
            });
        });

        document.querySelectorAll("input, textarea").forEach(function (field) {
            field.addEventListener("input", function () {
                field.setCustomValidity("");
            });
        });
    });
})();
