package org.example;

public class Solution {

    public Enum<BlockName>[] order;
    public String[] mostTopLefts;

    public Solution() {
        order = new BlockName[3];
        mostTopLefts = new String[3];
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append(order[i]).append(" ").append(mostTopLefts[i]);
            if(i != 2) {sb.append("\n");}
        }

        return sb.toString();
    }
}
