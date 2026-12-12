/* Profile page editing convenience. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-edit-profile]").forEach(function (button) {
      button.addEventListener("click", function () {
        const target = document.querySelector(button.getAttribute("data-edit-profile"));
        if (target) target.focus();
      });
    });
  });
})();
