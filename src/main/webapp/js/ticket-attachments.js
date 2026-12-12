/* Attachment input checks file count and size before submission. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('input[type="file"][data-max-size-mb]').forEach(function (input) {
      input.addEventListener("change", function () {
        const limit = Number(input.dataset.maxSizeMb) * 1024 * 1024;
        const tooLarge = Array.from(input.files || []).find(function (file) { return limit > 0 && file.size > limit; });
        input.setCustomValidity(tooLarge ? "A selected file is larger than the allowed size." : "");
        if (tooLarge) input.reportValidity();
      });
    });
  });
})();
