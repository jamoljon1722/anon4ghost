document.addEventListener("DOMContentLoaded", () => {
  const audio = document.getElementById("audio-player");
  const trackName = document.getElementById("track-name");
  const playPauseBtn = document.getElementById("playPauseBtn");
  const playPauseIcon = document.getElementById("playPauseIcon");
  const nextBtn = document.getElementById("nextBtn");
  const prevBtn = document.getElementById("prevBtn");

  const musicFiles = [
    "../music/anonymousqwerrandomHtm123.m4a",
    "../music/amonanonpraia.m4a",
    "../music/Mitski Washing machine heart (slowed).m4a",
    "../music/SEQUÊNCIA DO MADRUGADA ( SUPER SLOWED ).m4a",
    "../music/IVOXYGEN - ASTRO ft. Slowboy x Zaichkou888.mp3",
    "../music/IVOXYGEN - FRENZY ft. zaichkou888, Daedra.mp3",
    "../music/IVOXYGEN URBAN MELODY.m4a"
  ];

  let currentTrack = Math.floor(Math.random() * musicFiles.length);
  let isPlaying = false;

  function loadTrack(index) {
    const file = musicFiles[index];
    audio.src = file;
    trackName.textContent = file.split("/").pop();

    audio.play().then(() => {
      isPlaying = true;
      updatePlayPauseIcon();
    }).catch((err) => {
      console.error("Auto play failed:", err);
    });
  }

  function togglePlayPause() {
    if (audio.paused) {
      audio.play();
      isPlaying = true;
    } else {
      audio.pause();
      isPlaying = false;
    }
    updatePlayPauseIcon();
  }

  function updatePlayPauseIcon() {
    if (isPlaying) {
      playPauseIcon.src = "../icons/pause.svg";
      playPauseIcon.alt = "Pause";
    } else {
      playPauseIcon.src = "../icons/play.svg";
      playPauseIcon.alt = "Play";
    }
  }

  function nextTrack() {
    currentTrack = (currentTrack + 1) % musicFiles.length;
    loadTrack(currentTrack);
  }

  function prevTrack() {
    currentTrack = (currentTrack - 1 + musicFiles.length) % musicFiles.length;
    loadTrack(currentTrack);
  }

  // Event listeners
  playPauseBtn.addEventListener("click", togglePlayPause);
  nextBtn.addEventListener("click", nextTrack);
  prevBtn.addEventListener("click", prevTrack);

  // Initial track load
  loadTrack(currentTrack);
});
