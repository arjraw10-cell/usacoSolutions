import java.util.*;

public class Main {
    public static void main(String[] args)  {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        ArrayList<Edge>[] edges = new ArrayList[n];
        ArrayList<Integer> starts = new ArrayList<>();
        ArrayList<Integer> ends = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            starts.add(scanner.nextInt());
            ends.add(scanner.nextInt());
        }
        for (int i = 0; i < n; i++) {
            edges[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            int start = scanner.nextInt();
            int destination = scanner.nextInt();
            Edge tempEdge = new Edge(start - 1, destination - 1, i);
            edges[start - 1].add(tempEdge);
        }
        ArrayList<Integer> answers = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            answers.add(bfsForMuddiest(n, starts.get(i), ends.get(i), edges));
        }
        for (int answer : answers) {
            System.out.print(answer + " ");
        }
    }
    public static int bfsForMuddiest(int n, int start, int end, ArrayList<Edge>[] edges){
        int muddiestRoad = 100000000;
        Queue<Pair> queue = new LinkedList<>();
        boolean[] visited = new boolean[n];
        queue.add(new Pair(start,0));
        while (!queue.isEmpty()){
            Pair curr = queue.poll();
            visited[curr.first] = true;
            for (Edge currEdge : edges[curr.first]) {
                if(!visited[currEdge.destination]){
                    queue.add(new Pair(currEdge.destination, Math.max(currEdge.muddiness, curr.second)));
                }
            }
            if(curr.first == end){
                muddiestRoad = Math.min(muddiestRoad, curr.second);
            }
        }
        return muddiestRoad;
    }
}
class Edge {
    public int start;
    public int destination;
    public int muddiness;
    public Edge(int start, int end, int muddiness){
        this.start = start;
        this.destination = end;
        this.muddiness = muddiness;
    }
}
class Pair {
    public int first;
    public int second;
    public Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}