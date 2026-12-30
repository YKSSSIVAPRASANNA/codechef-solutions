class Solution {
    public String kthDistinct(String[] arr, int k) {
        String[] a2 = new String[arr.length];
        int n = 0;
        for(int i = 0; i < arr.length; i++){
            int c = 0;
            for(int j = 0; j < arr.length; j++){
                if(arr[i].equals(arr[j])){
                c++;}
                else{
                continue;}
            }

                if(c == 1){
                    a2[n] = arr[i];
                    n++;
                }
            
        }
        if(k > n){
            return "";
        }
        return a2[k-1];
    }
}