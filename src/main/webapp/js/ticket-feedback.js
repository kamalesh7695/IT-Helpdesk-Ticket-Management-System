/* Feedback rating selection accessibility. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('input[type="radio"][name="rating"]').forEach(function (radio) {
      radio.addEventListener("change", function () {
        document.querySelectorAll('input[type="radio"][name="rating"]').forEach(function (item) {
          const label = document.querySelector('label[for="' + CSS.escape(item.id) + '"]');
          if (label) label.classList.toggle("is-selected", item.checked);
        });
      });
    });
  });
})();
