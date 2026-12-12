/* Password reset form checks. Token verification and password updates belong on the server. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('form[action*="reset-password"]').forEach(function (form) {
      const password = form.querySelector('input[name="password"]');
      const confirm = form.querySelector('input[name="confirmPassword"]');
      if (!password || !confirm) return;
      function check() {
        confirm.setCustomValidity(confirm.value && confirm.value !== password.value
          ? "Passwords do not match." : "");
      }
      password.addEventListener("input", check);
      confirm.addEventListener("input", check);
    });
  });
})();
