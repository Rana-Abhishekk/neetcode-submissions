class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
                // we hava a prerequisites we can use topological sort , if topological sort is full with length of num courses , that means there is no Cycle. adjcency list shall be 1->0 fro(0,1) course

        // topo sort is done on the basis of indegree array wher ewe put count of edges coming to the node.

        // we find the ones with 0 count indegree array . put them all in queue , go to all edges from the normal pointer , inorder count should be decreased and when the indegree gets to 0 add it to the q, runt the lop till .
        List<List<Integer>> adj = new ArrayList<>();
        for(int i =0; i<numCourses; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[numCourses];

        // create an adj list on the basis of prerequirsites
        for(int[] cell : prerequisites){
            adj.get(cell[1]).add(cell[0]);
            indegree[cell[0]]++;
        }

        // created indegree and adjecency matrix for this.

        // we use bfs topo sort ...
        Deque<Integer> q = new ArrayDeque<>();

        for(int i=0; i < numCourses; i++) {
            if(indegree[i] == 0) q.offer(i);
        }
        int[] order = new int[numCourses];
        int count = 0; // this count the number of times we have iterated.

        // we have found our starting points 
        while(!q.isEmpty()){

                int node = q.poll();
                order[count++] = node;

                for(int val : adj.get(node)){
                    if(--indegree[val] == 0) q.offer(val);
                }

        }

        return (count == numCourses) ? order : new int[0];
    }
}