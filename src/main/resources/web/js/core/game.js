import { GAME_HEIGHT, GAME_WIDTH } from "./constants.js";

export class Game {
    constructor() {
        //get canvas context
        this.canvas = document.getElementById("gameCanvas");
        this.ctx = this.canvas.getContext("2d");

        //set game size
        this.canvas.style.width = GAME_WIDTH + 'px';
        this.canvas.style.height = GAME_HEIGHT + 'px';

        //init
        // init();
    }
    // init() {
    //     gameLoop();
    // }
    // gameLoop(timeStamp) {
    //     console.log(ChannelMergerNode);
        
    //     requestAnimationFrame((t) => this.gameLoop(t));
    //     console.log();
    // }
}