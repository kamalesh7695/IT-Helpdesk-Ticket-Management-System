/* Print helpers. This uses the browser print dialog; it does not create a server report. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-export-print]").forEach(function (button) {
      button.addEventListener("click", function () { window.print(); });
    });
  });
})();
