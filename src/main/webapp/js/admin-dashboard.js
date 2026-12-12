/* Admin dashboard: optional metric count-up animation. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-count-to]").forEach(function (element) {
      const end = Number(element.dataset.countTo);
      if (!Number.isFinite(end)) return;
      element.textContent = end.toLocaleString();
    });
  });
})();
