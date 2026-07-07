package Assignment2;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import Interfaces.VertexInterface;

public class Vertex<T> implements VertexInterface<T>{
	private T label;
	private boolean visited;
	private VertexInterface<T> previousVertex;
	private List<Edge<T>> edgeList;
	private double cost;
	
	public Vertex(T vertexLabel) {
		label = vertexLabel;
		visited = false;
		previousVertex = null;
		edgeList = new LinkedList<>(); 
		cost = 0;
	}

	public T getLabel() {
		return label;
	}

	public void visit() {
		visited = true;		
	}

	public void unvisit() {
		visited = false;		
	}

	public boolean isVisited() {
		return visited;
	}

	public boolean connect(VertexInterface<T> endVertex, double edgeWeight) {
		boolean result = false;
		
		if(!this.equals(endVertex)) {
			Iterator<VertexInterface<T>> neighbors = getNeighborIterator();
			boolean duplicateEdge = false;
			
			while(!duplicateEdge && neighbors.hasNext()) {
				VertexInterface<T> nextNeighbor = neighbors.next();
				
				if(endVertex.equals(nextNeighbor)) {
					duplicateEdge = true;
				}
			}
			
			if(!duplicateEdge) {
				edgeList.add(new Edge(endVertex, edgeWeight));
				result = true;
			}
		}
		return result;
	}

	public Iterator<VertexInterface<T>> getNeighborIterator() {
		return new NeighborIterator();
	}
	
	private class NeighborIterator implements Iterator<VertexInterface<T>> { // kitaptan aldım

        private Iterator<Edge<T>> edgeIterator;

        private NeighborIterator() {
            edgeIterator = edgeList.iterator();
        }

        public boolean hasNext() {
            return edgeIterator.hasNext();
        }

        public VertexInterface<T> next() {
            Edge<T> edge = edgeIterator.next();
            return edge.getEndVertex();
        }
    }

	public Iterator<Double> getWeightIterator() {
		return new WeightIterator();
	}
	
	private class WeightIterator implements Iterator<Double> { // getNeighborIterator kısmıyla aynı 

	    private Iterator<Edge<T>> edgeIterator;

	    private WeightIterator() {
	        edgeIterator = edgeList.iterator();
	    }

	    public boolean hasNext() {
	        return edgeIterator.hasNext();
	    }

	    public Double next() {
	        Edge<T> edge = edgeIterator.next();
	        return edge.getWeight();  
	    }
	}

	public boolean hasNeighbor() {
		Iterator<VertexInterface<T>> iterator = getNeighborIterator();
		return iterator.hasNext();
	}

	public VertexInterface<T> getUnvisitedNeighbor() {
		Iterator<VertexInterface<T>> iterator = getNeighborIterator();
		
		while(iterator.hasNext()) {
			VertexInterface<T> neighbor = iterator.next();
			if(!neighbor.isVisited()) {
				return neighbor;
			}
		}
		return null;
	}

	public void setPredecessor(VertexInterface<T> predecessor) {
		previousVertex = predecessor;
		
	}

	public VertexInterface<T> getPredecessor() {
		return previousVertex;
	}

	public boolean hasPredecessor() {
		return previousVertex != null;
	}

	public void setCost(double newCost) {
		cost = newCost;
	}

	public double getCost() {
		return cost;
	}

}
