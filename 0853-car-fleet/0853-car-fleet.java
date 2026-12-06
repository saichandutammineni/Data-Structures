class Node{
    int distance;
    int speed;
    Node(int distance, int speed){
        this.distance=distance;
        this.speed=speed;
    }
}
class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<Node> l=new ArrayList<>();
        for(int i=0;i<position.length;i++){
            l.add(new Node(position[i], speed[i]));
        }
        Collections.sort(l, (a,b)->{
            return b.distance-a.distance;
        });
        double prevtime=(target-l.get(0).distance)/(double)l.get(0).speed;
        int fleet=0;
        if(position.length>0) fleet++;
        for(int i=0;i<l.size();i++){
            double time=(target-l.get(i).distance)/(double)l.get(i).speed;
            if(time<=prevtime){
                continue;
            }
            else{
                prevtime=time;
                fleet++;
            }
        }
        return fleet;
    }
}