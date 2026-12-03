
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for(int i = 0; i < n; i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for(int i = 0; i < n; i++){
            itemGraph[i] = new ArrayList<>();
        }

        for(int i = 0; i < m; i++){
            groupGraph[i] = new ArrayList<>();
        }

        for(int i = 0; i < n; i++){
            for(int prev : beforeItems.get(i)){

                if(group[i] == group[prev]){
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                }
                else{
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        if(itemOrder.size() != n || groupOrder.size() != m){
            return new int[0];
        }

        List<Integer>[] groupedItems = new ArrayList[m];

        for(int i = 0; i < m; i++){
            groupedItems[i] = new ArrayList<>();
        }

        for(int item : itemOrder){
            groupedItems[group[item]].add(item);
        }

        int[] ans = new int[n];
        int index = 0;

        for(int g : groupOrder){
            for(int item : groupedItems[g]){
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree){

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while(!queue.isEmpty()){

            int node = queue.poll();
            result.add(node);

            for(int next : graph[node]){
                indegree[next]--;

                if(indegree[next] == 0){
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
