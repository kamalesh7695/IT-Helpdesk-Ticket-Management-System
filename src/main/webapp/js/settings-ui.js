/* Settings UI: reflect checkbox state in its optional output label. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-setting-output]").forEach(function (input) {
      const output = document.querySelector(input.dataset.settingOutput);
      if (!output) return;
      function update() { output.textContent = input.type === "checkbox" ? (input.checked ? "Enabled" : "Disabled") : input.value; }
      input.addEventListener("change", update);
      input.addEventListener("input", update);
      update();
    });
  });
})();
