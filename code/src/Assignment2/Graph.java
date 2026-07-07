package Assignment2;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

import Interfaces.GraphInetrface;
import Interfaces.VertexInterface;

public class Graph<T> implements GraphInetrface<T> { // burası değişecek

	private Map<T, VertexInterface<T>> vertexMap;
	private int edgeCount;

	public Graph() {
		vertexMap = new HashMap<>();
		edgeCount = 0;
	}

	@Override
	public boolean addVertex(T vertexLabel) {
		if (vertexMap.containsKey(vertexLabel))
			return false;

		VertexInterface<T> newVertex = new Vertex<>(vertexLabel);
		vertexMap.put(vertexLabel, newVertex);
		return true;
	}

	@Override
	public boolean addEdge(T begin, T end, double edgeWeight) {

		// Eğer vertex yoksa otomatik ekle
		addVertex(begin);
		addVertex(end);

		VertexInterface<T> beginVertex = vertexMap.get(begin);
		VertexInterface<T> endVertex = vertexMap.get(end);

		boolean result = beginVertex.connect(endVertex, edgeWeight);

		if (result)
			edgeCount++;

		return result;
	}
	@Override
	public boolean hasEdge(T begin, T end) {

		if (!vertexMap.containsKey(begin) || !vertexMap.containsKey(end))
			return false;

		VertexInterface<T> beginVertex = vertexMap.get(begin);

		var neighbors = beginVertex.getNeighborIterator();

		while (neighbors.hasNext()) {
			if (neighbors.next().getLabel().equals(end))
				return true;
		}

		return false;
	}

	@Override
	public boolean isEmpty() {
		return vertexMap.isEmpty();
	}

	@Override
	public int getNumberofVertices() {
		return vertexMap.size();
	}

	@Override
	public int getNumberofEdges() {
		return edgeCount;
	}

	@Override
	public void clear() {
		vertexMap.clear();
		edgeCount = 0;
	}

	// Ek: Eğer vertex'i dışarıdan almak istersen
	public VertexInterface<T> getVertex(T label) {
		return vertexMap.get(label);
	}
	
	public Protein findProteinById(String id) {
		for (VertexInterface<T> v : vertexMap.values()) {

			Protein p = (Protein) v.getLabel(); // vertex → protein

			if (p.getId().equals(id)) {
				return p;
			}
		}
		return null;
	}
	public String searchProteinById(String id) {
		for (VertexInterface<T> v : vertexMap.values()) {

			Protein p = (Protein) v.getLabel(); // vertex → protein

			if (p.getId().equals(id)) {
				return "Protein Information\n"
					     + "-------------------\n"
					     + "ID        : " + p.getId() + "\n"
					     + "Name      : " + p.getName() + "\n"
					     + "Size      : " + p.getSize() + "\n"
					     + "Annotation: " + p.getAnnotation();
			}
		}
		return "Id didn't find";
	}
	
	public String proteinsInteraction(String id1, String id2) {

	    Protein p1 = null;
	    Protein p2 = null;
	    for (VertexInterface<T> v : vertexMap.values()) {

	        Protein p = (Protein) v.getLabel();

	        if (p.getId().equals(id1)) {
	            p1 = p;
	        }
	        if (p.getId().equals(id2)) {
	            p2 = p;
	        }
	    }
	    if (p1 == null || p2 == null) {
	        return "One or both proteins not found in the graph";
	    }
	    if (hasEdge((T) p1, (T) p2)) {
	        return "Proteins have interaction";
	    } else {
	        return "Proteins don't have interaction";
	    }
	}
	public Queue<T> getBreadthFirstTraversal(T origin) { // kitaptan aldım
		resetVertices();
		Queue<T> traversalOrder = new LinkedList();
		Queue<VertexInterface<T>> vertexQueue = new LinkedList();
		VertexInterface<T> originVertex = vertexMap.get(origin);
		
		originVertex.visit();
		traversalOrder.offer(origin);
		vertexQueue.offer(originVertex);
		
		while(!vertexQueue.isEmpty()) {
			VertexInterface<T> frontVertex = vertexQueue.poll();
			Iterator<VertexInterface<T>> neighbors = frontVertex.getNeighborIterator();
			
			while(neighbors.hasNext()) {
				VertexInterface<T> nextNeighbor = neighbors.next();
				if(!nextNeighbor.isVisited()) {
					nextNeighbor.visit();
					traversalOrder.offer(nextNeighbor.getLabel());
					vertexQueue.offer(nextNeighbor);
				}
			}
		}
				
		return traversalOrder;
	}
	
	private void resetVertices() {
	    for (VertexInterface<T> vertex : vertexMap.values()) {
	        vertex.unvisit();
	        vertex.setCost(Double.POSITIVE_INFINITY);                
	        vertex.setPredecessor(null);   
	    }
	}


	public Queue<T> getDepthFirstTraversal(T origin) {
	    resetVertices();  

	    Queue<T> traversalOrder = new LinkedList<>();
	    Stack<VertexInterface<T>> vertexStack = new Stack<>();

	    VertexInterface<T> originVertex = vertexMap.get(origin);

	    originVertex.visit();
	    traversalOrder.offer(origin);
	    vertexStack.push(originVertex);

	    while (!vertexStack.isEmpty()) {

	        VertexInterface<T> topVertex = vertexStack.peek();
	        Iterator<VertexInterface<T>> neighbors = topVertex.getNeighborIterator();

	        boolean foundUnvisitedNeighbor = false;

	        while (neighbors.hasNext() && !foundUnvisitedNeighbor) {

	            VertexInterface<T> nextNeighbor = neighbors.next();

	            if (!nextNeighbor.isVisited()) {

	                nextNeighbor.visit();
	                traversalOrder.offer(nextNeighbor.getLabel());
	                vertexStack.push(nextNeighbor);

	                foundUnvisitedNeighbor = true;
	            }
	        }

	        if (!foundUnvisitedNeighbor) {
	            vertexStack.pop();
	        }
	    }

	    return traversalOrder;
	}

	
	public double getAverageDegree() {
	    int vertexCount = getNumberofVertices();
		if (vertexCount == 0)
	        return 0.0;

	    return  edgeCount / vertexCount;
	}

	
	public double getReciprocity() {
	    if (edgeCount == 0)
	        return 0.0;

	    int reciprocalEdges = 0;

	    for (VertexInterface<T> begin : vertexMap.values()) {
	        Iterator<VertexInterface<T>> neighbors = begin.getNeighborIterator();

	        while (neighbors.hasNext()) {
	            VertexInterface<T> end = neighbors.next();
	            if (hasEdge(end.getLabel(), begin.getLabel())) {
	                reciprocalEdges++;
	            }
	        }
	    }

	    return (double) reciprocalEdges / edgeCount;
	}	
	public void basicGraphMetrics() {
		System.out.println("Vertex Count = " + getNumberofVertices());
		System.out.println("Edge Count = " + getNumberofEdges());
		System.out.println("Average Degree = " + getAverageDegree());
		System.out.println("Diameter = " + getDiameter());
		System.out.println("Reciprocity = " + getReciprocity());
	}
	@Override
	public Stack<T> getMostConfidentPath(T begin, T end) {

	    resetVertices();

	    VertexInterface<T> origin = vertexMap.get(begin);
	    VertexInterface<T> dest = vertexMap.get(end);

	    if (origin == null || dest == null)
	        throw new IllegalArgumentException("Protein not found in graph");

	    origin.setCost(0);

	    PriorityQueue<VertexInterface<T>> pq =
	        new PriorityQueue<>(Comparator.comparingDouble(VertexInterface::getCost));

	    pq.offer(origin);

	    while (!pq.isEmpty()) {
	        VertexInterface<T> current = pq.poll();

	        if (current.isVisited())
	            continue;

	        current.visit();

	        Iterator<VertexInterface<T>> neighbors = current.getNeighborIterator();
	        Iterator<Double> weights = current.getWeightIterator();

	        while (neighbors.hasNext()) {
	            VertexInterface<T> neighbor = neighbors.next();
	            double weight = weights.next();

	            double newCost = current.getCost() + weight;

	            if (newCost < neighbor.getCost()) {
	                neighbor.setCost(newCost);
	                neighbor.setPredecessor(current);
	                pq.offer(neighbor);
	            }
	        }
	    }
	    // PATH YOKSA
	    if (dest.getPredecessor() == null && !begin.equals(end)) {
	        return null;
	    }
	    // PATH'I GERİ SAR
	    Stack<T> path = new Stack<>();
	    VertexInterface<T> step = dest;

	    while (step != null) {
	        path.push(step.getLabel());
	        step = step.getPredecessor();
	    }

	    return path;
	}
	
	private int bfsMaxDistance(VertexInterface<T> start) {

	    resetVertices();

	    Queue<VertexInterface<T>> queue = new LinkedList<>();
	    Queue<Integer> distances = new LinkedList<>();

	    start.visit();
	    queue.offer(start);
	    distances.offer(0);

	    int maxDistance = 0;

	    while (!queue.isEmpty()) {
	        VertexInterface<T> current = queue.poll();
	        int currentDist = distances.poll();

	        maxDistance = Math.max(maxDistance, currentDist);

	        Iterator<VertexInterface<T>> neighbors =
	                current.getNeighborIterator();

	        while (neighbors.hasNext()) {
	            VertexInterface<T> neighbor = neighbors.next();
	            if (!neighbor.isVisited()) {
	                neighbor.visit();
	                queue.offer(neighbor);
	                distances.offer(currentDist + 1);
	            }
	        }
	    }

	    return maxDistance;
	}
	public int getDiameter() {

	    int diameter = 0;

	    for (VertexInterface<T> v : vertexMap.values()) {
	        int maxDistFromV = bfsMaxDistance(v);
	        diameter = Math.max(diameter, maxDistFromV);
	    }

	    return diameter;
	}
}