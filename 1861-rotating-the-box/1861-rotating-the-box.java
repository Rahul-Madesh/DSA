class Solution {
    public char[][] rotateTheBox(char[][] box) {
        int a=box.length;
        int b=box[0].length;
        int x = a-1;
        int c=0;
        char [][] arr = new char[b][a];
        for(char[] row :arr ){
            Arrays.fill(row,'.');
        }
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                if(box[i][j]=='#'){
                    c++;
                }
                else if(box[i][j]=='*'){
                    arr[j][x] = '*';
                    int l=j-1;
                    while(c>0){
                        arr[l][x]='#';
                        l--;
                        c--;
                    }
                }
            }
                int l=b-1;
                while(c>0){
                    if(arr[l][x]=='.'){
                        arr[l][x]='#';
                        c--;
                    }
                    l--;
                }
                x--;  
        }
        return arr;
        
    }
}