class Solution {
    public List<List<Integer>> generate(int numRows) {
        int memo[][] = new int [numRows][numRows];

        List<List<Integer>> res = new ArrayList<>();

        for(int i = 0;i<numRows; i++){
            List<Integer> row= new ArrayList<>();

            for(int j=0;j<=i;j++){
                if(j==i || j==0) memo[i][j] = 1;

                else memo[i][j] = memo[i-1][j-1]+memo[i-1][j];

                row.add(memo[i][j]);
            }

            res.add(row);
        }

        return res;
        

    }
}