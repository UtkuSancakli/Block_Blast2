package org.example;

public class Main {
    public static void main(String[] args) {

        //Util
        int rLastTopMostLeft = 0;
        int cLastTopMostLeft = 0;


        BlockDecoder bd = new BlockDecoder();
        BlockName[] hand = new BlockName[]{BlockName.HORIZONTAL_FIVE, BlockName.LARGE_SQUARE, BlockName.UP_T};

        Board b = new Board();
        b.setRow(0, new boolean[]{false, false, false, false, false, false, false, true});
        b.setRow(1, new boolean[]{false, false, false, false, false, false, false, false});
        b.setRow(2, new boolean[]{true, true, true, true, true, false, false, true});
        b.setRow(3, new boolean[]{false, true, true, true, true, true, false, false});
        b.setRow(4, new boolean[]{false, true, true, true, true, true, false, false});
        b.setRow(5, new boolean[]{false, true, true, true, true, true, false, false});
        b.setRow(6, new boolean[]{false, true, true, true, true, true, false, true});
        b.setRow(7, new boolean[]{false, true, true, true, true, true, false, false});

        b.print();


        Solution sol = findSolution(b, hand);

        if(sol != null) {
            System.out.println(sol);
        }
        else{
            System.out.println("No solution found");
        }
    }

    public static Solution findSolution(Board b, BlockName[] hand) {

        Solution sol = new Solution();
        Board tempBoard = deepCopyBoard(b);
        Board tempBoard2 = deepCopyBoard(tempBoard);

        int firstCheckTries = 1;
        int secondCheckTries = 1;


        String firstCheck = "";
        String secondCheck = "";
        String thirdCheck = "";

        int[][] orders = new int[][]{ {0,1,2},{0,2,1},{1,0,2},{1,2,0},{2,0,1},{2,1,0}};

        for (int[] order : orders) { //For each possible order

            //Set the blocks
            BlockName firstBlock = hand[order[0]];
            BlockName secondBlock = hand[order[1]];
            BlockName thirdBlock = hand[order[2]];

            firstCheck = checkFor(firstBlock, tempBoard, firstCheckTries); //Check for the fit
            firstCheckTries++;

            while(!firstCheck.equals("r9c9")){ //if playable

                tempBoard.play(firstCheck, firstBlock); //play first block

                secondCheck = checkFor(secondBlock, tempBoard, secondCheckTries); //check for second
                secondCheckTries++;

                while(!secondCheck.equals("r9c9")){ //if playable

                    tempBoard2 = deepCopyBoard(tempBoard);
                    tempBoard2.play(secondCheck, secondBlock); //play second block

                    thirdCheck = checkFor(thirdBlock, tempBoard2, 1); //check for third block
                    if(!thirdCheck.equals("r9c9")){ //if playable
                        tempBoard2.play(thirdCheck, thirdBlock); //play third block and give the solution
                        sol.order[0] = firstBlock;
                        sol.order[1] = secondBlock;
                        sol.order[2] = thirdBlock;
                        sol.mostTopLefts[0] = firstCheck;
                        sol.mostTopLefts[1] = secondCheck;
                        sol.mostTopLefts[2] = thirdCheck;
                        return sol;
                    }
                    else{ //No place for the third block
                        secondCheck =  checkFor(secondBlock, tempBoard, secondCheckTries); //iterate the second block
                        secondCheckTries++;
                    }
                }

                //Restart the second tries because for every possible second block placement there wasn't any place available for third
                tempBoard = deepCopyBoard(b);
                secondCheckTries = 1;
                firstCheck = checkFor(firstBlock, tempBoard, firstCheckTries);
                firstCheckTries++;

            }

            System.out.println("Could not find any solution for order: " + order[0] + "-" + order[1] + "-" + order[2]);
            firstCheckTries = 1;

        }

        System.out.println("No solution found");

        return null;

    }


    public static String checkFor(BlockName bn, Board b, int tries){

        boolean[][] occupy = BlockDecoder.blockMap.get(bn);
        int[] offsets = findOffsets(occupy);

        for(int i = 0; i < 8 - (occupy.length - 1); i++){
            for (int j = 0; j < 8 - (occupy[0].length - (offsets[1]+1) ); j++) {

                if(match(b, i, j, occupy, offsets)){ //matched perfectly

                    tries--;
                    if(tries == 0){
                        return "r" + i + "c" + j;
                    }

                }
            }
        }

        return "r9c9";
    }


    //util
    public static Board deepCopyBoard(Board b) {

        Board tempBoard = new Board();

        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                tempBoard.table[i][j] = b.table[i][j];
            }
        }
        return tempBoard;
    }
    private static int findK(int i, int j) {
        int k = -1;
        if( (i == 0 && j == 1) || (i == 1 && j == 0) ){
            k = 2;
        }
        else if( (i == 0 && j == 2) || (i == 2 && j == 0) ){
            k = 1;
        }
        else{
            k = 0;
        }
        return k;
    }
    /*
    private static boolean match(Board b, int r, int c, boolean[][] occupy){

        for(int i = 0; i < occupy.length; i++){
            for(int j = 0; j < occupy[0].length; j++){

                if(occupy[i][j] && b.table[r+i][c+j]){ //cell occupied
                    return false;
                }
            }
        }

        return true;
    }

     */
    private static boolean match(Board b, int r, int c, boolean[][] occupy, int[] offsets){


        for(int i = 0; i < occupy.length; i++){
            for(int j = 0; j < occupy[0].length; j++){

                if(occupy[i][j]){ //if cell occupied for block table

                    int boardRow = r + (i - offsets[0]);
                    int boardCol = c + (j - offsets[1]);

                    if(boardRow < 0 || boardRow >= 8 || boardCol < 0 || boardCol >= 8){ // ?
                        return false;
                    }

                    if(b.table[boardRow][boardCol]){ //if cell also occupied in board
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private static int[] findOffsets(boolean[][] occupy) {

        int offsetRow = -1, offsetCol = -1;

        outerLoop:
        for(int i = 0; i < occupy.length; i++){
            for(int j = 0; j < occupy[0].length; j++){
                if(occupy[i][j]){
                    offsetRow = i;
                    offsetCol = j;
                    break outerLoop;
                }
            }
        }
        return new int[]{offsetRow, offsetCol};
    }


}