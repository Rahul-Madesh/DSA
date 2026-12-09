class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        if(s.contains(sub)) return true;
        boolean[][] map = new boolean[128][128];
        for(char[] m : mappings){
            map[m[0]][m[1]] = true;
        }
        int x = s.length();
        int y = sub.length();
        for(int i = 0 ; i<= x - y ; i++){
            int j = 0;
            while(j<y){
                char a = sub.charAt(j);
                char b = s.charAt(i+j);
                if(a == b){
                    j++;
                }
                else {
                    if(map[a][b]){
                        j++;
                    } else {
                        break;
                    }
                }
                if(j == y){
                    return true;
                }
            }
        }
        return false;
        
    }
}