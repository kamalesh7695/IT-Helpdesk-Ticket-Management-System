/* Small-screen navigation and active-page highlighting. */
(function () {
    "use strict";

    document.addEventListener("DOMContentLoaded", function () {
        const currentPage = location.pathname.split("/").pop() || "index.html";

        document.querySelectorAll('a[href]').forEach(function (link) {
            const href = link.getAttribute("href");
            if (!href || href.startsWith("#") || href.startsWith("http")) return;

            const target = href.split("?")[0].split("/").pop();
            if (target === currentPage) {
                link.classList.add("active");
                link.setAttribute("aria-current", "page");
            }
        });

        document.querySelectorAll("[data-menu-toggle]").forEach(function (toggle) {
            const targetId = toggle.getAttribute("data-menu-toggle");
            const menu = document.getElementById(targetId);
            if (!menu) return;

            toggle.addEventListener("click", function () {
                const expanded = toggle.getAttribute("aria-expanded") === "true";
                toggle.setAttribute("aria-expanded", String(!expanded));
                menu.hidden = expanded;
            });
        });
    });
})();
