class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        while(columnNumber > 0){
            // 2. Change the 
            columnNumber--;
            sb.append((char) + ('A'+(columnNumber % 26)));
            columnNumber /= 26;
        }
        return sb.reverse().toString();
    }
}

/* Dry Run: columnNumber = 701 ("ZY")
columnNumber-- → 700

700 % 26 = 24 → letters[24] is 'Y'

700 / 26 = 26

columnNumber-- → 25

25 % 26 = 25 → letters[25] is 'Z'

25 / 26 = 0 (loop stops)

Reverse "YZ" → "ZY" */
