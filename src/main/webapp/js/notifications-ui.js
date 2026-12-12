/* Notification read/unread presentation. Does not persist read state. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-mark-read]").forEach(function (button) {
      button.addEventListener("click", function () {
        const item = button.closest("[data-notification]");
        if (item) { item.classList.add("is-read"); item.setAttribute("aria-label", "Read notification"); }
      });
    });
  });
})();
