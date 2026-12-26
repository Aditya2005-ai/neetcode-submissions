class Solution {

    public String encode(List<String> strs) {
        StringBuilder ans = new StringBuilder();
        for(String str: strs){
            int len = str.length();
            ans.append(len);
            ans.append('#');
            ans.append(str);
        }

        return ans.toString();
    }

    public List<String> decode(String str) {

            List<String> list = new ArrayList<>();
            int idx = 0;
            while(idx<str.length()){
               int hashIdx = str.indexOf('#', idx);
               int len = Integer.parseInt(str.substring(idx,hashIdx));
               idx = hashIdx+1;
               list.add(str.substring(idx,idx+len));
               idx += len;
            }
            return list;
            
    }
}
