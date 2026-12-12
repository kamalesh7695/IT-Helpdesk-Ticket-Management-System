/* Sort table rows by a selected column; opt in with data-sort-table. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-sort-table]").forEach(function (button) {
      button.addEventListener("click", function () {
        const table = document.querySelector(button.dataset.sortTable);
        const body = table && table.tBodies[0];
        if (!body) return;
        const column = Number(button.dataset.sortColumn || 0);
        const rows = Array.from(body.rows);
        const ascending = button.dataset.sortDirection !== "asc";
        rows.sort(function (a, b) {
          const av = (a.cells[column]?.textContent || "").trim();
          const bv = (b.cells[column]?.textContent || "").trim();
          return av.localeCompare(bv, undefined, { numeric: true, sensitivity: "base" }) * (ascending ? 1 : -1);
        });
        rows.forEach(function (row) { body.appendChild(row); });
        button.dataset.sortDirection = ascending ? "asc" : "desc";
      });
    });
  });
})();
