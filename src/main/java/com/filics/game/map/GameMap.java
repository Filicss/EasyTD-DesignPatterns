package com.filics.game.map;

import com.filics.game.Constants;

public class GameMap {

    private final int gridRow;
    private final int gridColumn;

    private MapGrid[][] gridList;

    public GameMap() {
        gridRow = Constants.GRID_ROWS;
        gridColumn = Constants.GRID_COLUMNS;
        gridList = new MapGrid[gridRow][gridColumn];

        initMap();
    }

    private void initMap() {
        for (int row = 0; row < gridRow; row++) {
            for (int column = 0; column < gridColumn; column++) {
                gridList[row][column] =
                        new MapGrid(row, column, MapGridType.GRASS);
            }
        }

        // Define the enemy path
        gridList[1][0].setMapGridType(MapGridType.PATH);
        gridList[1][1].setMapGridType(MapGridType.PATH);
        gridList[1][2].setMapGridType(MapGridType.PATH);
        gridList[1][3].setMapGridType(MapGridType.PATH);
        gridList[2][3].setMapGridType(MapGridType.PATH);
        gridList[3][3].setMapGridType(MapGridType.PATH);
        gridList[3][4].setMapGridType(MapGridType.PATH);
        gridList[3][5].setMapGridType(MapGridType.PATH);
        gridList[3][6].setMapGridType(MapGridType.PATH);
        gridList[3][7].setMapGridType(MapGridType.PATH);
        gridList[3][8].setMapGridType(MapGridType.PATH);
    }

    public int getGridRow() {
        return gridRow;
    }

    public MapGrid[][] getGridList() {
        return gridList;
    }

    public int getGridColumn() {
        return gridColumn;
    }
}
