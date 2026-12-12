/* Ticket list row selection and optional empty-state helper. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-selectable-row]").forEach(function (row) {
      row.addEventListener("click", function (event) {
        if (event.target.closest("a,button,input,select,textarea")) return;
        row.classList.toggle("is-selected");
      });
    });
  });
})();
