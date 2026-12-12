/* Optional theme switch; current selection is stored only for this browser. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    const saved = document.documentElement.dataset.theme;
    if (saved) document.documentElement.setAttribute("data-theme", saved);
    document.querySelectorAll("[data-theme-choice]").forEach(function (button) {
      button.addEventListener("click", function () {
        const theme = button.dataset.themeChoice;
        document.documentElement.setAttribute("data-theme", theme);
      });
    });
  });
})();
