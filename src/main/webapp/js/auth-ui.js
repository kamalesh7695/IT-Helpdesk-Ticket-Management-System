/* Login and authentication form presentation only; actual authentication is server-side. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('form[action$="/login"]').forEach(function (form) {
      form.setAttribute("autocomplete", "on");
    });
  });
})();
