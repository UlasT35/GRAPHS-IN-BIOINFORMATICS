package Assignment2;

import Interfaces.VertexInterface;

public class Edge<T> {
	private VertexInterface<T> vertex;
	private double weight;
	
	public Edge(VertexInterface<T> endVertex, double edgeWeight) {
		vertex = endVertex;
		weight = edgeWeight;
	}
	
	public VertexInterface<T> getEndVertex(){
		return vertex;
	}
	
	public double getWeight() {
		return weight;
	}
}
