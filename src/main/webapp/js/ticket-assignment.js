/* Assignment UI: reveals an optional assignment field group. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-assignment-toggle]").forEach(function (button) {
      const panel = document.querySelector(button.getAttribute("data-assignment-toggle"));
      if (!panel) return;
      button.addEventListener("click", function () {
        panel.hidden = !panel.hidden;
        button.setAttribute("aria-expanded", String(!panel.hidden));
      });
    });
  });
})();
