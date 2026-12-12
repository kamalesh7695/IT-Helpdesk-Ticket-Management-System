/* Shared DOM-ready helper event for future page-specific enhancements. */
(function () {
    "use strict";
    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", function () {
            document.dispatchEvent(new CustomEvent("helpdesk:dom-ready"));
        }, { once: true });
    } else {
        document.dispatchEvent(new CustomEvent("helpdesk:dom-ready"));
    }
})();
