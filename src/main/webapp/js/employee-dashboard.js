/* Employee dashboard helpers. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-greeting-name]").forEach(function (element) {
      const name = element.dataset.greetingName.trim();
      if (name) element.textContent = "Welcome, " + name;
    });
  });
})();
