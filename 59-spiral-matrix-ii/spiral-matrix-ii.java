class Solution {
    public int[][] generateMatrix(int n) {
        int x=0,y=0,a=1,b=0;
        int[][] res=new int[n][n];

        for(int i=0;i<n*n;i++){
            res[y][x]=i+1;

            if(!(0<=x+a && x+a<n && 0<=y+b && y+b<n && res[y+b][x+a]==0)){
                int temp=a;
                a=-b;
                b=temp;
            }
            x+=a;
            y+=b;
        }

        return res;
    }
}