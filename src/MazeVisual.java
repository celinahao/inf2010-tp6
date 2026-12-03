import algorithms.Prim;
import algorithms.Kruskal;
import algorithms.MazeDFS;
import graph.Graph;
import graph.GridGraphFactory;
import maze.Maze;

public class MazeVisual {
    public static void main(String[] args) {

        Graph graph = GridGraphFactory.generate(10, 10, 42L);

        // Génération avec DFS
        System.out.println("Labyrinthe DFS :");
        Maze dfsMaze = Maze.fromEdges(
                graph.getRows(), graph.getCols(),
                MazeDFS.generate(graph, 1L)
        );
        dfsMaze.display();
        System.out.println("Labyrinthe parfait : " + dfsMaze.isPerfectMaze());

        // Génération avec Prim
        System.out.println("\nLabyrinthe Prim :");
        Maze primMaze = Maze.fromEdges(
                graph.getRows(), graph.getCols(),
                Prim.computeMST(graph)
        );
        primMaze.display();
        System.out.println("Labyrinthe parfait : " + primMaze.isPerfectMaze());

        // Génération avec Kruskal
        System.out.println("\nLabyrinthe Kruskal :");
        Maze kruskalMaze = Maze.fromEdges(
                graph.getRows(), graph.getCols(),
                Kruskal.computeMST(graph)
        );
        kruskalMaze.display();
        System.out.println("Labyrinthe parfait : " + kruskalMaze.isPerfectMaze());
    }
}