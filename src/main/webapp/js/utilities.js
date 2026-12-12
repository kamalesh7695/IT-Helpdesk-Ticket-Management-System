/* General page utilities. */
(function () {
    "use strict";

    document.addEventListener("DOMContentLoaded", function () {
        document.querySelectorAll("[data-current-year]").forEach(function (element) {
            element.textContent = String(new Date().getFullYear());
        });

        document.querySelectorAll("[data-confirm]").forEach(function (element) {
            element.addEventListener("click", function (event) {
                if (!window.confirmAction(element.getAttribute("data-confirm"))) {
                    event.preventDefault();
                }
            });
        });

        document.querySelectorAll("[data-print]").forEach(function (button) {
            button.addEventListener("click", function () {
                window.print();
            });
        });
    });
})();
