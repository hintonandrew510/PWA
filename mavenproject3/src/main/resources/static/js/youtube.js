
document.addEventListener('DOMContentLoaded', () => {
    const playButtons = document.querySelectorAll('.play');

    playButtons.forEach(button => {
        button.addEventListener('click', function () {
            // Retrieve custom data from the clicked element
            const videoId = this.getAttribute('data-video-id');
            //playVideo(videoId);
            playFullScreenVideo(videoId);
        });
    });
});

function playVideo(id) {
    console.log('Playing video:', id);
    let finalUrl = "https://www.youtube.com/watch?v=" + id;
    window.location.href = finalUrl;

    // Add your logic here (e.g., open a Bootstrap modal or swap an iframe)
}

//first video
/*
 *****************************************************************
 */
// 2. Asynchronously load the IFrame Player API script
const tag = document.createElement('script');
tag.src = "https://www.youtube.com/iframe_api";
const firstScriptTag = document.getElementsByTagName('script')[0];
firstScriptTag.parentNode.insertBefore(tag, firstScriptTag);
// 3. Global callback required by the API once loaded
let player;
let isApiReady = false;
function onYouTubeIframeAPIReady() {
    isApiReady = true;
    player = new YT.Player('player', {
        height: '360',
        width: '100%',
        videoId: firstVideoId, // Replace with your YouTube video ID
        playerVars: {
            'autoplay': 1,
            'mute': 1, // Required by most browsers for autoplay on load
            'playsinline': 1  // Prevents forced fullscreen on iOS devices
        },
        events: {
            'onReady': onPlayerReady
        }
    });
}


// 4. Explicitly mute and start playback when the player is ready
function onPlayerReady(event) {
    event.target.mute();
    event.target.playVideo();
}


// Close and stop video
document.getElementById('close-btn').addEventListener('click', () => {
    //document.getElementById('video-overlay').style.display = 'none';
    if (document.fullscreenElement) {
        document.exitFullscreen().catch(() => {
        });
    }
    if (player) {
        player.stopVideo();
    }
});

// Call this function and pass any video ID
function playFullScreenVideo(videoId) {
    if (!isApiReady)
        return;
    const overlay = document.getElementById('video-overlay');
    overlay.style.display = 'block';
    // Optional: Request true browser/OS fullscreen (works because this runs on click)
    if (overlay.requestFullscreen) {
        overlay.requestFullscreen().catch(() => {
        });
    }

    if (player) {
        // Reuse the existing player if another video was already played
        player.loadVideoById(videoId);
    } else {
        player = new YT.Player('player', {
            width: '100%',
            height: '100%',
            videoId: videoId,
            playerVars: {
                autoplay: 1,
                rel: 0
            },
            events: {
                onReady: (event) => event.target.playVideo()
            }
        });
    }
}

  // Attach click listeners to any element with a data-video-id
  document.querySelectorAll('.play-btn').forEach(btn => {
    btn.addEventListener('click', () => {
      const videoId = btn.getAttribute('data-video-id');
      playFullScreenVideo(videoId);
    });
  });







