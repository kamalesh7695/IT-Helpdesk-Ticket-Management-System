/* Registration form helpers; does not create accounts in the browser. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('input[name="email"]').forEach(function (field) {
      field.autocomplete = "email";
    });
    document.querySelectorAll('input[name="fullName"], input[name="name"]').forEach(function (field) {
      field.autocomplete = "name";
    });
  });
})();
