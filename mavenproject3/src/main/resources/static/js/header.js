document.addEventListener('DOMContentLoaded', () => {
  const searchForm = document.querySelector('.search-expand-form');
  const searchInput = document.querySelector('.search-input');
  const searchBtn = document.querySelector('.search-btn');

  searchBtn.addEventListener('click', () => {
    // If already open and has text, submit the form
    if (searchForm.classList.contains('active') && searchInput.value.trim() !== '') {
      searchForm.submit();
      return;
    }

    // Otherwise toggle open/close
    searchForm.classList.toggle('active');
    if (searchForm.classList.contains('active')) {
      searchInput.focus();
    }
  });

  // Collapse if the user clicks outside and the input is empty
  document.addEventListener('click', (e) => {
    if (!searchForm.contains(e.target) && searchInput.value.trim() === '') {
      searchForm.classList.remove('active');
    }
  });
});
