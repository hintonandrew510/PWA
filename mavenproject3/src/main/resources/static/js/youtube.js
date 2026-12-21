
document.addEventListener('DOMContentLoaded', () => {
    const playButtons = document.querySelectorAll('.play');

    playButtons.forEach(button => {
        button.addEventListener('click', function () {
            // Retrieve custom data from the clicked element
            const videoId = this.getAttribute('data-video-id');
            playVideo(videoId);
        });
    });
});

function playVideo(id) {
    console.log('Playing video:', id);
    let finalUrl = "https://www.youtube.com/watch?v=" + id;
    window.location.href = finalUrl;

    // Add your logic here (e.g., open a Bootstrap modal or swap an iframe)
}








