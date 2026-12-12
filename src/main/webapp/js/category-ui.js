/* Category form and list confirmation helpers. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('[data-category-delete]').forEach(function (button) {
      button.addEventListener("click", function (event) {
        if (!window.confirmAction || !window.confirmAction("Delete this category?")) event.preventDefault();
      });
    });
  });
})();
