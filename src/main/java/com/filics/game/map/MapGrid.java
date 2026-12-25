package com.filics.game.map;

import com.filics.game.Constants;


public class MapGrid {
    // The row coordinate
    private int row;
    // The column coordinate
    private int column;
    private MapGridType mapGridType;

    public MapGrid(int row, int column, MapGridType mapGridType) {
        this.row = row;
        this.column = column;
        this.mapGridType = mapGridType;
    }

    public boolean isBuildable() {
        return mapGridType == MapGridType.GRASS;
    }

    public void setMapGridType(MapGridType mapGridType) {
        this.mapGridType = mapGridType;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public MapGridType getMapGridType() {
        return mapGridType;
    }
}
