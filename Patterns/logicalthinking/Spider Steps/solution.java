class Solution {
    public int minStep(int h, int u, int d) {
        // code here
        int steps = 0;
        int actual = u - d;
        while(h > 0){
            if(h > actual && h <= u) {
                h -= h;
                steps++;
            }
            else{
                h -= actual;
                steps++;
            }
        }
        return steps;
    }
}

// After each completed step, the spider makes a net gain of u − d = 2 units. 
// After 48 steps, it is at height 96. On the 49th step, it climbs from 96 to 101, 
// reaches the top of the well, and escapes without slipping back.


// on the last jump if the spider doesnt touch the wall, it doesnt slip therefore the
// last jump is considered as a full jump