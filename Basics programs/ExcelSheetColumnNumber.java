class Solution {
    public int titleToNumber(String columnTitle) {
        int len=columnTitle.length();
        int result=0,temp=len-1;
        for(int i=0;i<len;i++)
        {
            char ch=columnTitle.charAt(i);
            result+=(ch-64)*(int)Math.pow(26,temp--);
        }
        return result;
    }
}

public class ExcelSheetColumnNumber{
    public static void main(String[] args) {
        Solution obj=new Solution();
        String columnTitle="AB";
        int result=obj.titleToNumber(columnTitle);
        System.out.println(result);
    }
}
