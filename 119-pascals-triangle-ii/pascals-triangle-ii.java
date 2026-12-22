class Solution {
    public List<Integer> getRow(int rowIndex) {
        if(rowIndex == 0) return new ArrayList<>(List.of(1));
        int memo[][] = new int [rowIndex+1][rowIndex+1];

        List<List<Integer>> res = new ArrayList<>();

        for(int i = 0;i<=rowIndex; i++){
            List<Integer> row= new ArrayList<>();

            for(int j=0;j<=i;j++){
                if(j==i || j==0) memo[i][j] = 1;

                else memo[i][j] = memo[i-1][j-1]+memo[i-1][j];

                row.add(memo[i][j]);
            }

            res.add(row);
        }

        return res.get(res.size()-1);
        

    }
}
