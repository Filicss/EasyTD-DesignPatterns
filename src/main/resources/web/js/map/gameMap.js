export class GameMap {
    constructor() {
        this.row = 0;
        this.column = 0;
        this.grids = [];
    }

    async getGameMapData() {
        const response = await fetch("/api/game/gameMap");

        if (!response.ok) {
            throw new Error("Faild to load game GameMap");
        }

        const gameMapData = await response.json();

        this.row = gameMapData.gridRow;
        this.column = gameMapData.gridColumn;
        this.grids = gameMapData.gridList;

        console.log(this.row);

    }
}