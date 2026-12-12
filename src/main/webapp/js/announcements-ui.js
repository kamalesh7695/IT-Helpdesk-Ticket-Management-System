/* Announcement dismiss control; dismissal is page-local only. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-dismiss-announcement]").forEach(function (button) {
      button.addEventListener("click", function () {
        const announcement = button.closest("[data-announcement]");
        if (announcement) announcement.hidden = true;
      });
    });
  });
})();
