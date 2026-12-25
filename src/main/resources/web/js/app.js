import { Game } from './core/game.js';
import { GameMap } from "./map/gameMap.js";

//TODO: Search the tbd-commentary and delete them
async function initGame() {

    const gameMap = new GameMap();
    await gameMap.getGameMapData();

    renderMap(gameMap);
}

function renderMap(gameMap) {
    const mapContainer = document.getElementById("game-map");

    // Set the row and column of Map
    document.documentElement.style.setProperty("--grid-column", gameMap.column);
    document.documentElement.style.setProperty("--grid-row", gameMap.row);

    // Iterate und generate all grids
    for (let row = 0; row < gameMap.row; row++) {
        for (let column = 0; column < gameMap.column; column++) {

            // Get current grid
            const grid = gameMap.grids[row][column];

            // Create an element
            const gridElement = document.createElement("div");

            // Add common CSS class
            gridElement.classList.add("map-grid");
            gridElement.classList.add(grid.mapGridType.toLowerCase());

            // Store grid coordinates
            gridElement.dataset.row = row;
            gridElement.dataset.column = column;

            // Add grid to the map container
            mapContainer.appendChild(gridElement);
        }
    }

}

initGame().catch(console.error);