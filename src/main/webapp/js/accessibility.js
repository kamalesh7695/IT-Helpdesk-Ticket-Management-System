/* Accessibility enhancements that do not alter page content. */
(function () {
    "use strict";

    document.addEventListener("DOMContentLoaded", function () {
        document.querySelectorAll("img").forEach(function (image) {
            if (!image.hasAttribute("alt")) image.setAttribute("alt", "");
        });

        document.querySelectorAll("a[target='_blank']").forEach(function (link) {
            const rel = new Set((link.getAttribute("rel") || "").split(/\s+/).filter(Boolean));
            rel.add("noopener");
            rel.add("noreferrer");
            link.setAttribute("rel", Array.from(rel).join(" "));
        });

        document.querySelectorAll("button").forEach(function (button) {
            if (!button.getAttribute("aria-label") && !button.textContent.trim()) {
                button.setAttribute("aria-label", "Action button");
            }
        });
    });
})();
