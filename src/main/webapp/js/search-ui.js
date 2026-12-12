/* Search field helper with clear button support. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-clear-search]").forEach(function (button) {
      button.addEventListener("click", function () {
        const input = document.querySelector(button.getAttribute("data-clear-search"));
        if (input) { input.value = ""; input.dispatchEvent(new Event("input", { bubbles: true })); input.focus(); }
      });
    });
  });
})();
