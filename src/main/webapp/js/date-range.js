/* Date range validation for forms containing data-date-range. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("form[data-date-range]").forEach(function (form) {
      form.addEventListener("submit", function (event) {
        const start = form.querySelector('[name="startDate"]');
        const end = form.querySelector('[name="endDate"]');
        if (start && end && start.value && end.value && start.value > end.value) {
          event.preventDefault();
          end.setCustomValidity("End date must be on or after the start date.");
          end.reportValidity();
        }
      });
    });
  });
})();
