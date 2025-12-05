# Retro Digital Clock Tutorial

In this tutorial, we will build a "Retro Digital Clock" with a Neon Blue style using HTML, CSS, and JavaScript.

## Goal

Create a clock that looks like a retro screen. It will show the current time (hours and minutes) and the seconds on a separate line below.

## Step 1: Create the Folder

Create a new folder named `digital-clock` inside the `examples/` directory.

## Step 2: The Interface (HTML & CSS)

We use HTML for the structure and CSS to create the Neon Blue style.

Create an `index.html` file:

```html
<div id="app">
    <h1>DIGITAL CLOCK</h1>
    <div class="clock-container">
        <div id="time-display">--:-- --</div>
        
        <div id="seconds-container">
            <span class="slash">/</span>
            <span id="seconds-display">--</span> (seconds)
        </div>
    </div>
</div>

Note: We added CSS styles in the <head> of the file to give it the neon blue look, the scanlines effect, and the retro font.

Step 3: The Logic (JavaScript)
We use JavaScript to get the current time and update the screen every second.

Create a main.js file:

JavaScript

function updateClock() {
    const timeDisplay = document.getElementById("time-display");
    const secondsDisplay = document.getElementById("seconds-display");
    
    const now = new Date();

    // Calculate hours, minutes, and am/pm
    let hours = now.getHours();
    const ampm = hours >= 12 ? 'pm' : 'am';
    
    // Convert to 12-hour format
    hours = hours % 12;
    // If hour is 0 (midnight), change it to 12
    hours = hours ? hours : 12; 
    
    // Add "0" if the number is small
    const hoursStr = String(hours).padStart(2, '0');
    const minutes = String(now.getMinutes()).padStart(2, '0');
    const seconds = String(now.getSeconds()).padStart(2, '0');

    // Update the text on the screen
    timeDisplay.textContent = `${hoursStr}:${minutes} ${ampm}`;
    secondsDisplay.textContent = seconds;
}

// Start the clock immediately
updateClock();

// Update every second
setInterval(updateClock, 1000);
Conclusion
You have created a stylish Retro Clock! This example shows how to use Date() and setInterval() to handle time updates.