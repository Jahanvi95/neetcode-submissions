class Solution {
    public String encode(List<String> strs) {
        StringBuilder decodedString = new StringBuilder();
        for(String str : strs){
          decodedString.append(str.length()).append("#").append(str);
        }
        return decodedString.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedList = new ArrayList();
        int i =0;
        while(i<str.length()){
            int sep = str.indexOf("#",i);
            int strLength = Integer.parseInt(str.substring(i,sep));
            i = sep+1;
            String decodedString = str.substring(i,i+strLength);
            decodedList.add(decodedString);
            i = i+strLength;
        }
        return decodedList;
    }
}
