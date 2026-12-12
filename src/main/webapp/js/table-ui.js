/* Table helpers: add a class when a table has no data rows. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("table").forEach(function (table) {
      const body = table.tBodies[0];
      if (body && body.rows.length === 0) table.classList.add("is-empty");
    });
  });
})();
