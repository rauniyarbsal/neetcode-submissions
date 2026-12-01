class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //1. create adj list
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        for(int []prerequisite: prerequisites){
            int course = prerequisite[0];
            int pre = prerequisite[1];

            adjList.computeIfAbsent(course, k->new ArrayList<>()).add(pre);
        }

        //2. maintain state
        int []state = new int[numCourses]; // represents 0: not visited, 1: visiting, 2: visited, done, no further pre

        //3. now process each course via DFS
        for(int course=0; course < numCourses; course++){
            if(hasCycle(course, state, adjList)){
                return false;

            }

        }

        return true; // possible to finish all courses
    }

    public boolean hasCycle(int course, int []state, Map<Integer, List<Integer>> adjList){

        if(state[course] == 1) return true; // already discover this course in our path while exploring

        if(state[course] == 2) return false; // already discovered and doens't have any prerequ left 

        state[course] = 1; // visiting this course for first time

        for(int neighbor : adjList.getOrDefault(course, new ArrayList<>())){ //explore its neighbor
            if(hasCycle(neighbor, state, adjList)){
                return true;

            }

        }

        state[course] = 2;
        
        return false;
    }
}
