package Assignment2;

import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Graph<Protein> graph = new Graph<Protein>();
		FileReader fr = new FileReader(graph);
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a Number for Load Graph: ");
		int num = Integer.parseInt(scanner.nextLine());
		fr.LoadGraph(num);
		String inp;

		do {
			System.out.println();
			System.out.println();
			System.out.println("----------------- MENU -----------------");
			System.out.println("1- Search Protein");
			System.out.println("2- Check Interaction");
			System.out.println("3- Find The Most Confident Path");
			System.out.println("4- Calculate Basic Graph Metrics");
			System.out.println("5- Breadth-First and Depth-First Traverse");
			System.out.println("6- Exit");
			System.out.println("----------------------------------------");
			System.out.println();
			System.out.print("Enter Option: ");

			inp = scanner.nextLine();

			if (inp.equals("1")) {

				System.out.println("Enter Protein Id: ");
				String pID = scanner.nextLine();
				System.out.println(graph.searchProteinById(pID));

			} else if (inp.equals("2")) {

				System.out.println("Enter First Protein Id: ");
				String pID1 = scanner.nextLine();
				System.out.println("Enter Second Protein Id: ");
				String pID2 = scanner.nextLine();
				System.out.println(graph.proteinsInteraction(pID1, pID2));

			} else if (inp.equals("3")) {

				System.out.println("Enter First Protein Id: ");
				Protein p1 = graph.findProteinById(scanner.nextLine());

				System.out.println("Enter Second Protein Id: ");
				Protein p2 = graph.findProteinById(scanner.nextLine());

				Stack<Protein> path = graph.getMostConfidentPath(p1, p2);

				if (path == null) {
					System.out.println("No path found.");
				} else {
					System.out.println("Most Confident Path:");
					while (!path.isEmpty()) {
						System.out.print(path.pop().getId() + " ");
					}
					System.out.println();
				}

			} else if (inp.equals("4")) {

				graph.basicGraphMetrics();

			} else if (inp.equals("5")) {

				System.out.println("Enter Protein Id: ");
				Protein p = graph.findProteinById(scanner.nextLine());

				if (p == null) {
					System.out.println("Protein not found!");
					continue;
				}

				Queue<Protein> bfs = graph.getBreadthFirstTraversal(p);
				System.out.println("BFS Traversal:");
				for (Protein pr : bfs) {
					System.out.print(pr.getId() + " ");
				}
				System.out.println();

				Queue<Protein> dfs = graph.getDepthFirstTraversal(p);
				System.out.println("DFS Traversal:");
				for (Protein pr : dfs) {
					System.out.print(pr.getId() + " ");
				}
				System.out.println();

			} else if (!inp.equals("6")) {

				System.out.println("Invalid Option.");
			}
			System.out.println();
			System.out.print("Press ENTER to continue...");
			scanner.nextLine();
		} while (!inp.equals("6"));

		System.out.println("Program terminated.");
		scanner.close();

	}
}
