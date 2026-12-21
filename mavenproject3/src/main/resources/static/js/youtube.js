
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








  // 1. Load the YouTube IFrame Player API code asynchronously
 let tag = document.createElement('script');
  tag.src = "https://youtube.com";
  document.head.appendChild(tag);

  let player;

  // 2. This function runs automatically once the API is ready
  function onYouTubeIframeAPIReady() {
    const card = document.querySelector('.video-card');
    const videoId = card.dataset.videoId;

    player = new YT.Player('yt-player-1', {
      height: '315',
      width: '640',
      videoId: videoId,
      playerVars: {
        mute: 1,        // Required by browsers for hover autoplay
        controls: 0,    // Optional: hides player controls for a cleaner preview
        rel: 0          // Optional: prevents related videos from other channels
      },
      events: {
        onReady: () => setupHoverEvents(card, player)
      }
    });
  }

  // 3. Play on mouseenter, pause on mouseleave
  function setupHoverEvents(container, ytPlayer) {
    container.addEventListener('mouseenter', () => {
      ytPlayer.playVideo();
    });

    container.addEventListener('mouseleave', () => {
      ytPlayer.pauseVideo();
    });
  }

