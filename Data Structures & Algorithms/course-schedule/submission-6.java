class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //1. create adj List
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i=0;i<numCourses; i++){
            adjList.add(new ArrayList<>());

        }

        for(int []pre: prerequisites){
            int course = pre[0];
            int prerequisite = pre[1];

            adjList.get(course).add(prerequisite);
        }

        //2. create state
        int []state = new int[numCourses]; 

        //3. explore for each courses
        for(int course = 0; course < numCourses; course++){
            if(hasCycle(course, adjList, state)){
                return false;

            }

        }

        return true;
    }

    public boolean hasCycle(int course, List<List<Integer>> adjList, int []state){
        if(state[course] == 1) return true;

        if(state[course] == 2) return false;

        state[course] = 1; // visiting node for first time

        for(int x: adjList.get(course)){
            if(hasCycle(x, adjList, state)){
                return true;

            }

        }

        state[course] = 2;
        return false;
    }
}
