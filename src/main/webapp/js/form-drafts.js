/* Optional local form drafts. Enable only on forms with data-save-draft. */
(function () {
  "use strict";
  document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("form[data-save-draft]").forEach(function (form, index) {
      const key = "helpdesk-draft-" + (form.id || form.getAttribute("action") || index);
      try {
        const saved = JSON.parse(localStorage.getItem(key) || "{}");
        Object.keys(saved).forEach(function (name) {
          const field = form.elements.namedItem(name);
          if (field && !["password", "hidden"].includes(field.type)) field.value = saved[name];
        });
        form.addEventListener("input", function () {
          const draft = {};
          Array.from(form.elements).forEach(function (field) {
            if (field.name && !["password", "hidden", "file"].includes(field.type)) draft[field.name] = field.value;
          });
          localStorage.setItem(key, JSON.stringify(draft));
        });
        form.addEventListener("submit", function () { localStorage.removeItem(key); });
      } catch (error) { console.warn("Draft saving is unavailable in this browser."); }
    });
  });
})();
