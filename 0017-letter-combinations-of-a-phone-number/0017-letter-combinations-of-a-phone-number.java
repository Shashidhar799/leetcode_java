class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length() ==0) return ans;

        Map<Character,String> mapping = new HashMap<>();
        mapping.put('2',"abc");
        mapping.put('3',"def");
        mapping.put('4',"ghi");
        mapping.put('5',"jkl");
        mapping.put('6',"mno");
        mapping.put('7',"pqrs");
        mapping.put('8',"tuv");
        mapping.put('9',"wxyz");
        backtrack(0,digits,mapping,new StringBuilder(),ans);
        return ans;

    }
    private void backtrack(int idx,String digits, Map<Character,String> mapping,StringBuilder currStr,List<String> ans){
        if(idx==digits.length()){
            ans.add(currStr.toString());
            return;
        }

        char digit=digits.charAt(idx);
        String letters=mapping.get(digit);

        for(char letter:letters.toCharArray()){
            currStr.append(letter);
            backtrack(idx+1,digits,mapping,currStr,ans);
            currStr.deleteCharAt(currStr.length()-1);
        }
    }
}