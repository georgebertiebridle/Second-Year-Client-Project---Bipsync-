function rotateOpenChevron() {
    let chevron = document.getElementById("chevron-open");
    if (chevron.classList.contains("rotate-chevron")) {
        chevron.classList.remove("rotate-chevron");
    } else {
        chevron.classList.add("rotate-chevron")
    }
}

function rotateClosedChevron() {
    let chevron = document.getElementById("chevron-closed");
    if (chevron.classList.contains("rotate-chevron")) {
        chevron.classList.remove("rotate-chevron");
    } else {
        chevron.classList.add("rotate-chevron")
    }
}