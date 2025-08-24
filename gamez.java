const cells = document.querySelectorAll('.cell');
const statusText = document.getElementById('status');
const popup = document.getElementById('popup');
const popupMessage = document.getElementById('popupMessage');
const newGameBtn = document.getElementById('newGame');

let currentPlayer = 'X';
let gameActive = true;
let gameState = ["", "", "", "", "", "", "", "", ""];

const winningCombos = [
  [0,1,2], [3,4,5], [6,7,8],
  [0,3,6], [1,4,7], [2,5,8],
  [0,4,8], [2,4,6]
];

function handleCellClick(e) {
  const index = e.target.dataset.index;
  if (gameState[index] !== "" || !gameActive) return;

  gameState[index] = currentPlayer;
  e.target.textContent = currentPlayer;

  if (checkWinner()) {
    endGame(false);
  } else if (!gameState.includes("")) {
    endGame(true);
  } else {
    currentPlayer = currentPlayer === "X" ? "O" : "X";
    statusText.textContent = `Player ${currentPlayer}'s Turn`;
  }
}

function checkWinner() {
  return winningCombos.some(combo => {
    return combo.every(i => gameState[i] === currentPlayer);
  });
}

function endGame(draw) {
  gameActive = false;
  if (draw) {
    popupMessage.textContent = "😐 It's a Draw!";
  } else {
    popupMessage.textContent = `🎉 Player ${currentPlayer} Wins! 🎊`;
  }
  popup.classList.remove('hidden');
}

function startNewGame() {
  currentPlayer = "X";
  gameActive = true;
  gameState = ["", "", "", "", "", "", "", "", ""];
  statusText.textContent = `Player X's Turn`;
  cells.forEach(cell => cell.textContent = "");
  popup.classList.add('hidden');
}

cells.forEach(cell => cell.addEventListener('click', handleCellClick));
newGameBtn.addEventListener('click', startNewGame);
