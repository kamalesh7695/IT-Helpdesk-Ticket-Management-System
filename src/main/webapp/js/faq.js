/* Accessible FAQ accordion for sections marked with data-faq-item. */
(function () {
    "use strict";

    document.addEventListener("DOMContentLoaded", function () {
        document.querySelectorAll("[data-faq-item]").forEach(function (item) {
            const trigger = item.querySelector("[data-faq-trigger]");
            const panel = item.querySelector("[data-faq-panel]");
            if (!trigger || !panel) return;

            trigger.setAttribute("aria-expanded", "false");
            panel.hidden = true;

            trigger.addEventListener("click", function () {
                const open = trigger.getAttribute("aria-expanded") === "true";
                trigger.setAttribute("aria-expanded", String(!open));
                panel.hidden = open;
            });
        });
    });
})();
