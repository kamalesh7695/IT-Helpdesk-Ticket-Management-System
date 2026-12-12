/* Keyboard shortcut: Alt+Shift+S focuses the first search field, if present. */
(function () {
  "use strict";
  document.addEventListener("keydown", function (event) {
    if (event.altKey && event.shiftKey && event.key.toLowerCase() === "s") {
      const search = document.querySelector('input[type="search"], input[data-search]');
      if (search) { event.preventDefault(); search.focus(); }
    }
  });
})();
