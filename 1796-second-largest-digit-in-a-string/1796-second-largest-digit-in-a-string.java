class Solution {
    public int secondHighest(String s) {
        String str =  s.replaceAll("[^0-9]","");
        char[] ch = str.toCharArray();
        Arrays.sort(ch);
        int first = Integer.MIN_VALUE;
        int  second = Integer.MIN_VALUE;
        for (char  c: ch){
            int num = c-'0';
            if(num>first){
                second = first;
                first = num;
            }else if(num>second&& num!=first){
                second = num;

            }
        }
        return second == Integer.MIN_VALUE?-1:second;
        
    }
}