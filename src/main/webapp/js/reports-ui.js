/* Reports page: submit a selected report filter form when explicitly requested. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("form[data-auto-submit-filter] select").forEach(function (select) {
      select.addEventListener("change", function () {
        if (select.form && select.form.requestSubmit) select.form.requestSubmit();
      });
    });
  });
})();
