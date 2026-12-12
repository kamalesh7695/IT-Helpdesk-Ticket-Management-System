/* Confirmation prompts and lightweight status messages. */
(function () {
    "use strict";

    window.confirmAction = function (message) {
        return window.confirm(message || "Are you sure you want to continue?");
    };

    window.showHelpdeskMessage = function (message, type) {
        const notice = document.createElement("div");
        notice.className = "helpdesk-message " + (type || "info");
        notice.setAttribute("role", "status");
        notice.textContent = message;
        document.body.insertBefore(notice, document.body.firstChild);

        window.setTimeout(function () {
            notice.remove();
        }, 4000);
    };
})();
