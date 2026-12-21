class Solution {
    public int romanToInt(String s) {
        int answer = 0;
        Map<Character, Integer> exchanges = new HashMap<>(7);
        
        exchanges.put('I', 1);
        exchanges.put('V', 5);
        exchanges.put('X', 10);
        exchanges.put('L', 50);
        exchanges.put('C', 100);
        exchanges.put('D', 500);
        exchanges.put('M', 1000);

        for (int i=0; i<s.length()-1; i++){
            if (exchanges.get(s.charAt(i+1)) > exchanges.get(s.charAt(i))){
                answer -= exchanges.get(s.charAt(i));
            }else{
                answer += exchanges.get(s.charAt(i));
            }
        }
        answer += exchanges.get(s.charAt(s.length()-1));
        
        return answer;

    }
}