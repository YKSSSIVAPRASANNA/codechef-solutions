class Solution {
    public int numberOfBeams(String[] bank) {
        int n = bank.length;
        int p = 0,t = 0;
        String s = bank[0];
        for(int i = 0;i < s.length();i++){
            if(s.charAt(i) == '1'){
                p++;
            }
        }
        System.out.println(p);
        for(int i = 1; i < n; i++){
            int c = 0;
            String str = bank[i];
            for(int j = 0; j < str.length();j++){
                if(str.charAt(j) == '1'){
                    c++;
                }
            }
            System.out.println(c);
            if(c > 0){
                t = t + p * c;
                p = c;
            }
        }
        return t;
        
    }
}