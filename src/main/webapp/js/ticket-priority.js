/* Ticket priority label styling based on data-priority values. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-priority]").forEach(function (element) {
      const priority = (element.getAttribute("data-priority") || "").toLowerCase().replace(/[^a-z0-9_-]/g, "");
      if (priority) element.classList.add("priority-" + priority);
    });
  });
})();
