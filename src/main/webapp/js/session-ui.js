/* Session warning UI can be triggered by a server-rendered data-session-warning element. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    const warning = document.querySelector("[data-session-warning]");
    if (warning) warning.hidden = false;
  });
})();
