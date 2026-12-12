/* Show selected filenames beside file inputs with data-file-name-target. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('input[type="file"][data-file-name-target]').forEach(function (input) {
      const output = document.querySelector(input.dataset.fileNameTarget);
      if (!output) return;
      input.addEventListener("change", function () {
        output.textContent = Array.from(input.files || []).map(function (file) { return file.name; }).join(", ");
      });
    });
  });
})();
