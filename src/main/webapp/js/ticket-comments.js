/* Ticket comment text helper. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('textarea[name="comment"], textarea[name="message"]').forEach(function (area) {
      area.maxLength = area.maxLength > 0 ? area.maxLength : 2000;
    });
  });
})();
