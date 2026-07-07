package Interfaces;

import java.util.Queue;
import java.util.Stack;

public interface GraphAlgorithmsInterface<T> { // Slayttaki kodlar
	public Queue<T> getBreadthFirstTraversal(T origin);

	public Queue<T> getDepthFirstTraversal(T origin);

	public Stack<T> getMostConfidentPath(T begin, T end);
	

}
