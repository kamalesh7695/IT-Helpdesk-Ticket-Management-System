/* Optional loading indicator for elements marked data-loading-on-click. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-loading-on-click]").forEach(function (button) {
      button.addEventListener("click", function () {
        if (button.disabled) return;
        button.dataset.originalLabel = button.textContent;
        button.textContent = button.dataset.loadingLabel || "Loading...";
        button.setAttribute("aria-busy", "true");
      });
    });
  });
})();
