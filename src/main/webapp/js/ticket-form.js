/* Ticket creation form helpers. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('form[action$="/ticket/create"], form[action="ticket/create"]').forEach(function (form) {
      const subject = form.querySelector('[name="subject"]');
      if (subject) subject.maxLength = subject.maxLength > 0 ? subject.maxLength : 150;
    });
  });
})();
