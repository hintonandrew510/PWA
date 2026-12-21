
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


// 2. Load the IFrame Player API asynchronously
  const tag = document.createElement('script');
  tag.src = "https://www.youtube.com/iframe_api";
  document.head.appendChild(tag);

  let player;

  // 3. Create the player once the API is ready
  function onYouTubeIframeAPIReady() {
    player = new YT.Player('player', {
      height: '390',
      width: '640',
      videoId: 'uO5vPGFa2J0', // Replace with your video ID
      playerVars: {
        playsinline: 1
      }
    });
  }

  // 4. Start playback when your custom button is clicked
  document.getElementById('play-btn').addEventListener('click', () => {
    if (player && typeof player.playVideo === 'function') {
      player.playVideo();
    }
  });
