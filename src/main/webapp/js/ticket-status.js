/* Ticket status label styling based on data-status values. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-status]").forEach(function (element) {
      const status = (element.getAttribute("data-status") || "").toLowerCase().replace(/[^a-z0-9_-]/g, "");
      if (status) element.classList.add("status-" + status);
    });
  });
})();
