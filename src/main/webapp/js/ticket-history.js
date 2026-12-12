/* Ticket history timeline: allow optional chronological reversal. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-reverse-history]").forEach(function (button) {
      button.addEventListener("click", function () {
        const list = document.querySelector(button.getAttribute("data-reverse-history"));
        if (list) Array.from(list.children).reverse().forEach(function (item) { list.appendChild(item); });
      });
    });
  });
})();
