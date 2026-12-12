/* Client-side filtering for tables/lists when matching data attributes are present. */
(function () {
    "use strict";

    document.addEventListener("DOMContentLoaded", function () {
        document.querySelectorAll("[data-filter-target]").forEach(function (input) {
            const selector = input.getAttribute("data-filter-target");
            let target;
            try { target = document.querySelector(selector); } catch (_) { return; }
            if (!target) return;

            input.addEventListener("input", function () {
                const query = input.value.trim().toLowerCase();
                target.querySelectorAll("[data-filter-item], tr, .card").forEach(function (item) {
                    const text = (item.textContent || "").toLowerCase();
                    item.hidden = query !== "" && !text.includes(query);
                });
            });
        });
    });
})();
