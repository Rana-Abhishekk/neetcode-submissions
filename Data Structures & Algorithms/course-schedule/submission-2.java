class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // we hava a prerequisites we can use topological sort , if topological sort is full with length of num courses , that means there is no Cycle. adjcency list shall be 1->0 fro(0,1) course

        // topo sort is done on the basis of indegree array wher ewe put count of edges coming to the node.

        // we find the ones with 0 count indegree array . put them all in queue , go to all edges from the normal pointer , inorder count should be decreased and when the indegree gets to 0 add it to the q, runt the lop till .
        if(prerequisites.length == 0) return true;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i =0; i<numCourses; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[numCourses];

        // create an adj list on the basis of prerequirsites
        for(int[] cell : prerequisites){
            adj.get(cell[1]).add(cell[0]);
            indegree[cell[0]]++;
        }

    int[] state = new int[numCourses];                        // 0 new, 1 on path, 2 done
    for (int i = 0; i < numCourses; i++) {                    // every node: graph may be in pieces
        if (state[i] == 0 && isCyclic(i, adj, state)) return false;   // cycle -> can't finish
    }
    return true;
    }

    public boolean isCyclic(int u, List<List<Integer>> adj, int[] state){
        state[u] = 1; // in trasit , once the full loop is done we will mark it 2 , if we find 1 in between for any of the vlaues of adj list , its a cycle
        for(int v : adj.get(u)){
            if(state[v] == 1) return true;
            if(state[v]== 0 && isCyclic(v,adj,state)) return true;
        }
        state[u]=2; // finished full loop
        return false;
        
    }
}