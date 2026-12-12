/* Character counters for fields marked data-max-counter. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-max-counter]").forEach(function (field) {
      const output = document.querySelector(field.dataset.maxCounter);
      if (!output) return;
      function update() { output.textContent = field.value.length + (field.maxLength > 0 ? " / " + field.maxLength : ""); }
      field.addEventListener("input", update);
      update();
    });
  });
})();
