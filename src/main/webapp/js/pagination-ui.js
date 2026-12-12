/* Frontend pagination for a list explicitly marked data-paginate. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-paginate]").forEach(function (container) {
      const size = Math.max(1, Number(container.dataset.pageSize || 10));
      const items = Array.from(container.children);
      if (items.length <= size) return;
      let page = 0;
      function render() {
        items.forEach(function (item, index) { item.hidden = index < page * size || index >= (page + 1) * size; });
      }
      render();
      container.dispatchEvent(new CustomEvent("helpdesk:pagechange", { detail: { page: page + 1, pages: Math.ceil(items.length / size) } }));
    });
  });
})();
