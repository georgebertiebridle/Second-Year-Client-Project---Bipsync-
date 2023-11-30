function rotateOpenChevron() {
    let chevron = document.getElementById("chevron-open");
    if (chevron.classList.contains("rotate-chevron")) {
        chevron.classList.remove("rotate-chevron");
    } else {
        chevron.classList.add("rotate-chevron");
    }
}

function rotateClosedChevron() {
    let chevron = document.getElementById("chevron-closed");
    if (chevron.classList.contains("rotate-chevron")) {
        chevron.classList.remove("rotate-chevron");
    } else {
        chevron.classList.add("rotate-chevron");
    }
}

function checkItem(checkId) {

    let checklistRow = document.getElementById("checklist-row-" + checkId);

    if (checklistRow.classList.contains("border-dark")) {
        checklistRow.classList.remove("border-dark");
        let counter = document.getElementById("unsavedCheckCounter").value;
        counter--;
        document.getElementById("unsavedCheckCounter").value = counter;
        if (document.getElementById("unsavedCheckCounter").value <= 0) {
            document.getElementById("saveChanges").disabled = true;
            if (document.getElementById("saveChanges").classList.contains("btn-primary")) {
                document.getElementById("saveChanges").classList.remove("btn-primary");
                document.getElementById("saveChanges").classList.add("btn-secondary");

            }
        }
    } else {
        checklistRow.classList.add("border-dark");
        document.getElementById("saveChanges").disabled = false;
        if (!document.getElementById("saveChanges").classList.contains("btn-primary")) {
            document.getElementById("saveChanges").classList.add("btn-primary");
            document.getElementById("saveChanges").classList.remove("btn-secondary");

        }
        let counter = document.getElementById("unsavedCheckCounter").value;
        counter++;
        document.getElementById("unsavedCheckCounter").value = counter;
    }
}