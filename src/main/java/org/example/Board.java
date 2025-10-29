package org.example;

import java.util.ArrayList;

public class Board {

    public boolean [][] table;

    public Board() {
        table = new boolean[8][8];
    }

    public Board(boolean[][] table) {
        this.table = table;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                table[i][j] = false;
            }
        }
    }

    public void setRow(int i, boolean[] row){
        //0 -> 7
        if(i > 7 || i < 0){
            System.out.println("Wrong setRow usage for input: " + i);
        }
        else{
            table[i] = row;
        }
    }

    public void play(String firstCheck, BlockName block) {

        int r = firstCheck.charAt(1) - '0';
        int c = firstCheck.charAt(3) - '0';

        if(r > 7 || r < 0 || c > 7 || c < 0){
            System.out.println("Wrong play usage for input: " + firstCheck);
        }
        else {

            if(block.equals(BlockName.SQUARE)){
                table[r][c] = true;   table[r][c+1] = true;
                table[r+1][c] = true; table[r+1][c+1] = true;
            }
            else if (block.equals(BlockName.LARGE_SQUARE)) {
                table[r][c] = true;   table[r][c+1] = true;   table[r][c+2] = true;
                table[r+1][c] = true; table[r+1][c+1] = true; table[r+1][c+2] = true;
                table[r+2][c] = true; table[r+2][c+1] = true; table[r+2][c+2] = true;
            }
            else if (block.equals(BlockName.L)){
                table[r][c] = true;
                table[r+1][c] = true;
                table[r+2][c] = true; table[r+2][c+1] = true;
            }
            else if(block.equals(BlockName.REVERSE_L)){
                table[r][c] = true;
                table[r+1][c] = true;
                table[r+2][c-1] = true; table[r+2][c] = true;
            }
            else if(block.equals(BlockName.UPSIDE_L)){
                table[r][c] = true;  table[r][c+1] = true;
                table[r+1][c] = true;
                table[r+2][c] = true;
            }
            else if(block.equals(BlockName.REVERSE_UPSIDE_L)){
                table[r][c] = true; table[r][c+1] = true;
                table[r+1][c+1] = true;
                table[r+2][c+1] = true;
            }
            else if(block.equals(BlockName.HORIZONTAL_L)){
                table[r][c] = true;
                table[r+1][c-2] = true; table[r+1][c-1] = true; table[r+1][c] = true;
            }
            else if(block.equals(BlockName.HORIZONTAL_REVERSE_L)){
                table[r][c] = true;
                table[r+1][c] = true; table[r+1][c+1] = true; table[r+1][c+2] = true;
            }
            else if(block.equals(BlockName.HORIZONTAL_UPSIDE_L)){
                table[r][c] = true; table[r][c+1] = true; table[r][c+2] = true;
                table[r+1][c+2] = true;
            }
            else if(block.equals(BlockName.HORIZONTAL_REVERSE_UPSIDE_L)){
                table[r][c] = true; table[r][c+1] = true; table[r][c+2] = true;
                table[r+1][c] = true;
            }
            else if(block.equals(BlockName.BIG_L)){
                table[r][c] = true;
                table[r+1][c] = true;
                table[r+2][c] = true; table[r+2][c+1] = true; table[r+2][c+2] = true;
            }
            else if(block.equals(BlockName.REVERSE_BIG_L)){
                                                                table[r][c] = true;
                                                                table[r+1][c] = true;
                table[r+2][c-2] = true; table[r+2][c-1] = true; table[r+2][c] = true;
            }
            else if(block.equals(BlockName.UPSIDE_BIG_L)){
                table[r][c] = true; table[r][c+1] = true; table[r][c+2] = true;
                table[r+1][c] = true;
                table[r+2][c] = true;
            }
            else if(block.equals(BlockName.REVERSE_UPSIDE_BIG_L)){
                table[r][c] = true; table[r][c+1] = true; table[r][c+2] = true;
                                                          table[r+1][c+2] = true;
                                                          table[r+2][c+2] = true;
            }
            else if(block.equals(BlockName.T)){
                table[r][c] = true; table[r][c+1] = true; table[r][c+2] = true;
                                    table[r+1][c+1] = true;
            }
            else if(block.equals(BlockName.RIGHT_T)){
                table[r][c] = true;
                table[r+1][c] = true; table[r+1][c+1] = true;
                table[r+2][c] = true;
            }
            else if(block.equals(BlockName.LEFT_T)){
                                        table[r][c] = true;
                table[r+1][c-1] = true; table[r+1][c] = true;
                                        table[r+2][c] = true;
            }
            else if(block.equals(BlockName.UP_T)){
                table[r][c] = true;
                table[r+1][c-1] = true; table[r+1][c] = true;table[r+1][c+1] = true;
            }
            else if(block.equals(BlockName.ONE)){
                table[r][c] = true;
            }
            else if(block.equals(BlockName.HORIZONTAL_TWO)){
                table[r][c] = true; table[r][c+1] = true;
            }
            else if(block.equals(BlockName.VERTICAL_TWO)){
                table[r][c] = true;
                table[r+1][c] = true;
            }
            else if(block.equals(BlockName.INCREASING_DIAGONAL_TWO)){
                table[r][c] = true;
                table[r+1][c-1] = true;
            }
            else if(block.equals(BlockName.DECREASING_DIAGONAL_TWO)){
                table[r][c] = true;
                table[r+1][c+1] = true;
            }
            else if(block.equals(BlockName.HORIZONTAL_THREE)){
                table[r][c] = true; table[r][c+1] = true; table[r][c+2] = true;
            }
            else if(block.equals(BlockName.VERTICAL_THREE)){
                table[r][c] = true;
                table[r+1][c] = true;
                table[r+2][c] = true;
            }
            else if (block.equals(BlockName.DECREASING_DIAGONAL_THREE)) {
                                                                table[r][c] = true;
                                        table[r+1][c-1] = true;
                table[r+2][c-2] = true;
            }
            else if (block.equals(BlockName.INCREASING_DIAGONAL_THREE)) {
                table[r][c] = true;
                                    table[r+1][c+1] = true;
                                                            table[r+2][c+2] = true;
            }
            else if (block.equals(BlockName.HORIZONTAL_FOUR)) {
                table[r][c] = true; table[r][c + 1] = true; table[r][c + 2] = true; table[r][c + 3] = true;
            }
            else if (block.equals(BlockName.VERTICAL_FOUR)) {
                table[r][c] = true;
                table[r + 1][c] = true;
                table[r + 2][c] = true;
                table[r + 3][c] = true;
            }
            else if (block.equals(BlockName.HORIZONTAL_FIVE)) {
                table[r][c] = true;table[r][c + 1] = true;table[r][c + 2] = true;table[r][c + 3] = true;table[r][c + 4] = true;
            }
            else if (block.equals(BlockName.VERTICAL_FIVE)) {
                table[r][c] = true;
                table[r + 1][c] = true;
                table[r + 2][c] = true;
                table[r + 3][c] = true;
                table[r + 4][c] = true;
            }
            else if (block.equals(BlockName.HORIZONTAL_SIX_PACK)) {
                table[r][c] = true; table[r][c + 1] = true; table[r][c + 2] = true;
                table[r + 1][c] = true; table[r + 1][c + 1] = true; table[r + 1][c + 2] = true;
            }
            else if (block.equals(BlockName.VERTICAL_SIX_PACK)) {
                table[r][c] = true;table[r][c + 1] = true;
                table[r + 1][c] = true;table[r + 1][c + 1] = true;
                table[r + 2][c] = true;table[r + 2][c + 1] = true;
            }
            else {
                System.out.println("Instruction not found for the block: " + block);
            }

            System.out.println("Played: " + firstCheck);
        }

        pop();

    }

    private void pop() {

        ArrayList<Integer> rowsToPop = new ArrayList<>();
        ArrayList<Integer> colsToPop = new ArrayList<>();

        //First row check
        for (int i = 0; i < 8; i++){ //For each row

            boolean firstCell = table[i][0];

            if(firstCell){ //if first cell of the row is true

                for(int j = 1; j < 8; j++){
                    if(!table[i][j]){
                        firstCell = false;
                        break;
                    }
                }
                if(firstCell){ //if whole cell is true then mark for pop
                    rowsToPop.add(i);
                }
            }

        }

        //Then column check
        for (int i = 0; i < 8; i++){ //For each row

            boolean firstCell = table[0][i];

            if(firstCell){ //if first cell of the row is true

                for(int j = 1; j < 8; j++){
                    if(!table[j][i]){
                        firstCell = false;
                        break;
                    }
                }
                if(firstCell){ //if whole cell is true then mark for pop
                    colsToPop.add(i);
                }
            }

        }

        //pop the rows
        for (int i = 0; i < 8; i++){

            if(rowsToPop.contains(i)){
                for(int j = 0; j < 8; j++){
                    table[i][j] = false;
                }
            }

        }

        //pop the columns
        for (int i = 0; i < 8; i++){
            if(colsToPop.contains(i)){
                for(int j = 0; j < 8; j++){
                    table[j][i] = false;
                }
            }
        }

    }


    public void print() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if(table[i][j]){
                    System.out.print(" ⬜ ");
                }
                else{
                    System.out.print(" -- ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}
