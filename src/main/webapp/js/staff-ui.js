/* Staff management UI: optional role-specific field visibility. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-role-source]").forEach(function (select) {
      const target = document.querySelector(select.dataset.roleSource);
      if (!target) return;
      function update() {
        target.hidden = !["support", "it_support", "staff"].includes((select.value || "").toLowerCase());
      }
      select.addEventListener("change", update);
      update();
    });
  });
})();
