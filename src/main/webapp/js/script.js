
// Check whether a form has empty required fields
function validateForm(form) {

    const inputs = form.querySelectorAll("[required]");

    for (let input of inputs) {

        if (input.value.trim() === "") {

            alert("Please fill in all required fields.");

            input.focus();

            return false;
        }
    }

    return true;
}

// Display a confirmation message
function confirmAction(message) {

    return confirm(message);
}

// Display success message
function showSuccess(message) {

    alert(message);
}
