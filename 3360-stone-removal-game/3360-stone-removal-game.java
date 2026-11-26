class Solution {
    public boolean canAliceWin(int n) {
        int turn=10;
        int count=1;

        while(n>=turn)
        {
            n=n-turn;
            turn--;

            count++;
        }

        return count%2==0;
    }
}