class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Character>> rows = new ArrayList<>(9);
        List<Set<Character>> cols = new ArrayList<>(9);
        List<Set<Character>> boxes = new ArrayList<>(9);

        for(int i=0; i<9; i++){
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            boxes.add(new HashSet<>());
        }

        //loop the entire 9*9. add to relevant hashsets, if some add fails means its duplicate so return false, if the loop finishes without any problem, return true.

        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                char value = board[i][j];
                int boxNumber = (i/3) * 3 + j/3;
                if(value == '.') continue;
                if(!rows.get(i).add(value) || !cols.get(j).add(value) || !boxes.get(boxNumber).add(value)){
                    return false;
                }
            }
        }
        return true;

    }
}