class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> neighbor=new ArrayList<>(numCourses);
        int[] courseorder=new int[numCourses];
        int[] indegree=new int[numCourses];
        int coursecompleted=0;
        for(int i=0;i<numCourses;i++)
        {
            neighbor.add(new ArrayList<>());
        }
        for(int[] arr:prerequisites)
        {
            neighbor.get(arr[1]).add(arr[0]);//finishing b(1) helps reduce prerequisites a(0)
            indegree[arr[0]]++;
        }
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
                q.addLast(i);
        }
        int idx=0; //tracking course order array
        while(!q.isEmpty())
        {
            int course=q.removeFirst();
            coursecompleted++;
            courseorder[idx]=course;
            idx++;
            for(int neigh:neighbor.get(course))//1 prerequisite has been completed, hence reducing the indegree
            {
                indegree[neigh]--;
                if(indegree[neigh]==0)
                    q.addLast(neigh);
            }
        }
        return coursecompleted==numCourses? courseorder: new int[0];
    }
}
