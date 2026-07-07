package Interfaces;

public interface BasicGraphInterface<T> { // Slayttaki kodlar
	public boolean addVertex(T vertexLabel);

	public boolean addEdge(T begin, T end, double edgeWeight);

	public boolean hasEdge(T begin, T end);

	public boolean isEmpty();

	public int getNumberofVertices();

	public int getNumberofEdges();

	public void clear();
}
