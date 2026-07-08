class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(numCourses==0||numCourses==1)
        return true;
        List<List<Integer>> adjlist=new ArrayList<>();
        int[] indegree=new int[numCourses];
        Queue<Integer> queue=new LinkedList<>();
        for(int i=0;i<numCourses;i++)
        {
            adjlist.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++)
        {
            int course=prerequisites[i][0];
            int preq=prerequisites[i][1];
            adjlist.get(preq).add(course);
            indegree[course]++;
        }
        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
            queue.add(i);
        }
        int completed=0;
        while(!queue.isEmpty())
        {
            int x=queue.poll();
            completed++;
            for(int num:adjlist.get(x))
            {
                indegree[num]-=1;
                if(indegree[num]==0)
                queue.add(num);
            }
        }
        if(completed==numCourses)
        return true;
        else
        return false;
    }
}
