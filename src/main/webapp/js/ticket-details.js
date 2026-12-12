/* Ticket detail page: expand/collapse optional detail sections. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-toggle-panel]").forEach(function (button) {
      const panel = document.querySelector(button.getAttribute("data-toggle-panel"));
      if (!panel) return;
      button.setAttribute("aria-expanded", String(!panel.hidden));
      button.addEventListener("click", function () {
        panel.hidden = !panel.hidden;
        button.setAttribute("aria-expanded", String(!panel.hidden));
      });
    });
  });
})();
