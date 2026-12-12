/* Final initialization event for page-specific scripts. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.documentElement.classList.add("js-enabled");
    document.dispatchEvent(new CustomEvent("helpdesk:page-initialized"));
  });
})();
