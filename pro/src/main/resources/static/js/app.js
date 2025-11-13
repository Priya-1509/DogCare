// Highlight not-vaccinated dogs
document.addEventListener('DOMContentLoaded', function(){
  document.querySelectorAll('td').forEach(function(td){
    if(td.textContent && td.textContent.trim() === 'Not Vaccinated'){
      td.style.color = 'crimson';
      td.style.fontWeight = '600';
    }
  });
});
