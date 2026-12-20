class Solution {
    public String convertToTitle(int columnNumber) {

        StringBuilder rslt= new StringBuilder();
        while(columnNumber>0){
            columnNumber--;
            rslt.insert(0,(char)('A'+ columnNumber % 26));
            columnNumber=columnNumber/26;
        }
        return rslt.toString();
    }
}