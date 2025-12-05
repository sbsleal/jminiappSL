function updateClock() {
    const timeDisplay = document.getElementById("time-display");
    const secondsDisplay = document.getElementById("seconds-display");
    
    const now = new Date();

    // Get hours
    let hours = now.getHours();
    const ampm = hours >= 12 ? 'pm' : 'am';

    // Convert to 12-hour format
    hours = hours % 12;
    hours = hours ? hours : 12; 
    
    // Add zero if number is small (e.g., "9" becomes "09")
    const hoursStr = String(hours).padStart(2, '0');
    const minutes = String(now.getMinutes()).padStart(2, '0');
    const seconds = String(now.getSeconds()).padStart(2, '0');

    // Update screen
    timeDisplay.textContent = `${hoursStr}:${minutes} ${ampm}`;
    secondsDisplay.textContent = seconds;
}

// Update every second
setInterval(updateClock, 1000);
updateClock();