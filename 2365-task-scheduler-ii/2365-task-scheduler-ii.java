class Solution {
    public long taskSchedulerII(int[] tasks, int space) {
        HashMap<Integer, Long> map = new HashMap<>();

        long loc = 0;

        for (int i = 0; i < tasks.length; i++) {
            
            loc++;

            if (map.containsKey(tasks[i])) {
                if (loc <= map.get(tasks[i]) + space)
                    loc = map.get(tasks[i]) + space + 1;

            }

            map.put(tasks[i], loc);
            
        }
        return loc;
        
    }
}