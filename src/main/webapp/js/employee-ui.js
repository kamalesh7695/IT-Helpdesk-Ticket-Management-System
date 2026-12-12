/* Employee management UI enhancements. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-account-action]").forEach(function (control) {
      control.addEventListener("change", function () {
        control.setAttribute("aria-label", "Account action: " + control.value);
      });
    });
  });
})();
