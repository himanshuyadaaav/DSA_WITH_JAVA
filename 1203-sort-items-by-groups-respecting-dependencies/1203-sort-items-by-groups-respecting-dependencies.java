import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
            groupItems.get(group[i]).add(i);
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            if (groupIndegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> groupOrder = new ArrayList<>();

        while (!queue.isEmpty()) {
            int g = queue.poll();
            groupOrder.add(g);

            for (int next : groupGraph.get(g)) {
                groupIndegree[next]--;

                if (groupIndegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (groupOrder.size() != m) {
            return new int[0];
        }

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            queue.clear();

            for (int item : groupItems.get(g)) {
                if (itemIndegree[item] == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {
                int item = queue.poll();

                result[index++] = item;
                count++;

                for (int next : itemGraph.get(item)) {
                    itemIndegree[next]--;

                    if (itemIndegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }

            if (count != groupItems.get(g).size()) {
                return new int[0];
            }
        }

        return result;
    }
}