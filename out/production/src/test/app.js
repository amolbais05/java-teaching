// HTML: <button id="check-monitors-btn">Check Connected Monitors</button>

document.getElementById('check-monitors-btn').addEventListener('click', async () => {
    if ('getScreenDetails' in window) {
        try {
            const screenDetails = await window.getScreenDetails();
            console.log(`Total connected monitors: ${screenDetails.screens.length}`);

            screenDetails.addEventListener('screenschange', () => {
                console.log(`Updated monitor count: ${screenDetails.screens.length}`);
            });
        } catch (err) {
            console.error('Permission denied or failed:', err);
        }
    }
});
