class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {

        int[] arr=new int[mat.length];

        for(int i=0;i<mat.length;i++) {
            int no=0;
            for(int j=0; j<mat[i].length; j++) {
                if(mat[i][j]==1) {
                    no++;
                }
            }
            arr[i]=no;
        }
        int[] index=new int[mat.length];

        for(int i=0;i<mat.length;i++) {
            index[i]=i;
        }
    
        for(int i=0; i<index.length;i++) {
            for(int j=0; j< index.length-1;j++) {

                if(arr[index[j]]>arr[index[j+1]]) {
                    int temp=index[j];
                    index[j]=index[j+1];
                    index[j+1]=temp;
                }
            }
        }

        int[] ans = new int[k];

        for(int i=0;i<k;i++) {
            ans[i]=index[i];
        }
        return ans;
    }
}