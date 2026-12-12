/* Login input convenience helpers. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    const email = document.querySelector('form[action$="/login"] input[type="email"]');
    if (email && !email.value) email.focus({ preventScroll: true });
  });
})();
