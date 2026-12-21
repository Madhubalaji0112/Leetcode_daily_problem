class Solution {
    public String toGoatLatin(String sentence) {
        StringBuilder sb =  new StringBuilder();
        String[] sen = sentence.split(" ");
        int i =1;
        for(String s : sen){
            if(s.matches("(?i)^[aeiou].*")){
                sb.append(s);
                sb.append("ma");
            }else{
                StringBuilder con = new StringBuilder(s);
                char first = con.charAt(0);
                con.deleteCharAt(0);
                con.append(first);
                // sb.append(s);
                // sb.append(String.valeOf(s.charAt(0)));
                // sb.deleteCharAt()
                con.append("ma");
                sb.append(con);

            }
            for(int j=0;j<i;j++){
                sb.append("a");
            }
            i++;
            sb.append(" ");
        }
        sb.deleteCharAt(sb.length()-1);
        return sb.toString();
    }
}