class Solution {
    private boolean bfs(List<List<Integer>> adj, int[] ans, int[] indegree){
        int n=adj.size();
        
        int count=0;
        ArrayDeque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }

        while(!q.isEmpty()){
            int curr=q.poll();
            

            for(int i=0;i<adj.get(curr).size();i++){
                indegree[adj.get(curr).get(i)]--;
                if(indegree[adj.get(curr).get(i)]==0){

                    q.offer(adj.get(curr).get(i));
                }
            }
            
            count++;
            ans[n-count]=curr;
            
        }

        
        return count==n;
        
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<numCourses;i++)
        adj.add(new ArrayList<>());
        int[] indegree=new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][0]).add(prerequisites[i][1]);
            indegree[prerequisites[i][1]]++;
        }

        // List<Integer> ans=new ArrayList<>();
        int[] res=new int[numCourses];
        if(bfs(adj, res, indegree)){
            return res;
        }
        else{
            return new int[0];
        }

    }
}