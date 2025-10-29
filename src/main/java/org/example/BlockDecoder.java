package org.example;

import java.util.HashMap;
import java.util.Map;

public class BlockDecoder {

    public static Map<BlockName, boolean[][]> blockMap;
    public static Map<BlockName, int[]> blockSizeMap;

     public BlockDecoder() {

         //Block map initialize
         blockMap = new HashMap<>();
         blockMap.put(BlockName.SQUARE, new boolean[][] {{true, true}, {true, true}});
         blockMap.put(BlockName.LARGE_SQUARE, new boolean[][] {{true, true, true}, {true, true, true}, {true, true, true}});

         blockMap.put(BlockName.L, new boolean[][] {{true, false}, {true, false}, {true, true}});
         blockMap.put(BlockName.REVERSE_L, new boolean[][] {{false, true}, {false, true}, {true, true}});
         blockMap.put(BlockName.UPSIDE_L, new boolean[][] {{true, true}, {true, false}, {true, false}});
         blockMap.put(BlockName.REVERSE_UPSIDE_L, new boolean[][] {{true, true}, {false, true}, {false, true}});

         blockMap.put(BlockName.HORIZONTAL_L, new boolean[][] {{false, false, true}, {true, true, true}});
         blockMap.put(BlockName.HORIZONTAL_REVERSE_L, new boolean[][] {{true, false, false}, {true, true, true}});
         blockMap.put(BlockName.HORIZONTAL_UPSIDE_L, new boolean[][] {{true, true, true}, {true, false, false}});
         blockMap.put(BlockName.HORIZONTAL_REVERSE_UPSIDE_L, new boolean[][] {{true, true, true}, {false, false, true}});

         blockMap.put(BlockName.BIG_L, new boolean[][] {{true, false, false}, {true, false, false}, {true, true, true}});
         blockMap.put(BlockName.REVERSE_BIG_L, new boolean[][] {{false, false, true}, {false, false, true}, {true, true, true}});
         blockMap.put(BlockName.UPSIDE_BIG_L, new boolean[][] {{true, true, true}, {true, false, false}, {true, false, false}});
         blockMap.put(BlockName.REVERSE_UPSIDE_BIG_L, new boolean[][] {{true, true, true}, {false, false, true}, {false, false, true}});

         blockMap.put(BlockName.T, new boolean[][] {{true, true, true}, {false, true, false}});
         blockMap.put(BlockName.RIGHT_T, new boolean[][] {{true, false}, {true, true}, {true, false}});
         blockMap.put(BlockName.LEFT_T, new boolean[][]{{false, true}, {true, true}, {false, true}});
         blockMap.put(BlockName.UP_T, new boolean[][]{{false, true, false}, {true, true, true}});

         blockMap.put(BlockName.ONE, new boolean[][] {{true}});

         blockMap.put(BlockName.HORIZONTAL_TWO, new boolean[][] {{true, true}});
         blockMap.put(BlockName.VERTICAL_TWO, new boolean[][] {{true}, {true}});
         blockMap.put(BlockName.INCREASING_DIAGONAL_TWO, new boolean[][] {{false, true}, {true, false}});
         blockMap.put(BlockName.DECREASING_DIAGONAL_TWO, new boolean[][] {{true, false}, {false, true}});

         blockMap.put(BlockName.TOP_LEFT_CORNER, new boolean[][] {{true, true}, {true, false}});
         blockMap.put(BlockName.TOP_RIGHT_CORNER, new boolean[][] {{true, true}, {false, true}});
         blockMap.put(BlockName.BOTTOM_LEFT_CORNER, new boolean[][] {{true, false}, {true, true}});
         blockMap.put(BlockName.BOTTOM_RIGHT_CORNER, new boolean[][] {{false, true}, {true, true}});

         blockMap.put(BlockName.HORIZONTAL_THREE, new boolean[][] {{true, true, true}});
         blockMap.put(BlockName.VERTICAL_THREE, new boolean[][] {{true}, {true}, {true}});
         blockMap.put(BlockName.INCREASING_DIAGONAL_THREE, new boolean[][] {{false, false, true}, {false, true, false}, {true, false, false}});
         blockMap.put(BlockName.DECREASING_DIAGONAL_THREE, new boolean[][] {{true, false, false}, {false, true, false}, {false, false, true}});

         blockMap.put(BlockName.HORIZONTAL_FOUR, new boolean[][] {{true, true, true, true}});
         blockMap.put(BlockName.VERTICAL_FOUR, new boolean[][] {{true}, {true}, {true}, {true}});

         blockMap.put(BlockName.HORIZONTAL_FIVE, new boolean[][] {{true, true, true, true, true}});
         blockMap.put(BlockName.VERTICAL_FIVE, new boolean[][] {{true}, {true}, {true}, {true}, {true}});

         blockMap.put(BlockName.HORIZONTAL_SIX_PACK, new boolean[][] {{true, true, true}, {true, true, true}});
         blockMap.put(BlockName.VERTICAL_SIX_PACK, new boolean[][] {{true, true}, {true, true}, {true, true}});

         // ------------------------------ Block Size map -----------------------------------
         blockSizeMap = new HashMap<>();
         blockSizeMap.put(BlockName.SQUARE, new int[] {2,2});
         blockSizeMap.put(BlockName.LARGE_SQUARE, new int[] {3,3});

         blockSizeMap.put(BlockName.L, new int[] {3,2});
         blockSizeMap.put(BlockName.REVERSE_L, new int[] {3,2});
         blockSizeMap.put(BlockName.UPSIDE_L, new int[] {3,2});
         blockSizeMap.put(BlockName.REVERSE_UPSIDE_L, new int[] {3,2});

         blockSizeMap.put(BlockName.HORIZONTAL_L, new int[] {2,3});
         blockSizeMap.put(BlockName.HORIZONTAL_REVERSE_L, new int[] {2,3});
         blockSizeMap.put(BlockName.HORIZONTAL_UPSIDE_L, new int[] {2,3});
         blockSizeMap.put(BlockName.HORIZONTAL_REVERSE_UPSIDE_L, new int[] {2,3});

         blockSizeMap.put(BlockName.BIG_L, new int[] {3,3});
         blockSizeMap.put(BlockName.REVERSE_BIG_L, new int[] {3,3});
         blockSizeMap.put(BlockName.UPSIDE_BIG_L, new int[] {3,3});
         blockSizeMap.put(BlockName.REVERSE_UPSIDE_BIG_L, new int[] {3,3});

         blockSizeMap.put(BlockName.T, new int[] {3,2});
         blockSizeMap.put(BlockName.RIGHT_T, new int[] {2,3});
         blockSizeMap.put(BlockName.LEFT_T, new int[] {2,3});
         blockSizeMap.put(BlockName.UP_T, new int[] {3,2});

         blockSizeMap.put(BlockName.TOP_LEFT_CORNER, new int[] {2,2});
         blockSizeMap.put(BlockName.TOP_RIGHT_CORNER, new int[] {2,2});
         blockSizeMap.put(BlockName.BOTTOM_LEFT_CORNER, new int[] {2,2});
         blockSizeMap.put(BlockName.BOTTOM_RIGHT_CORNER, new int[] {2,2});

         blockSizeMap.put(BlockName.ONE, new int[] {1,1});

         blockSizeMap.put(BlockName.HORIZONTAL_TWO, new int[] {2,1});
         blockSizeMap.put(BlockName.VERTICAL_TWO, new int[] {1,2});

         blockSizeMap.put(BlockName.HORIZONTAL_THREE, new int[] {3,1});
         blockSizeMap.put(BlockName.VERTICAL_THREE, new int[] {1,3});

         blockSizeMap.put(BlockName.HORIZONTAL_FOUR, new int[] {4,1});
         blockSizeMap.put(BlockName.VERTICAL_FOUR, new int[] {1,4});

         blockSizeMap.put(BlockName.HORIZONTAL_FIVE, new int[] {5,1});
         blockSizeMap.put(BlockName.VERTICAL_FIVE, new int[] {1,5});

         blockSizeMap.put(BlockName.HORIZONTAL_SIX_PACK, new int[] {3,2});
         blockSizeMap.put(BlockName.VERTICAL_SIX_PACK, new int[] {2,3});
     }

}
