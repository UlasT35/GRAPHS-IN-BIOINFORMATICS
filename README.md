# Graphs in Bioinformatics: Protein-Protein Interaction Network

## Project Overview

This project is a Java-based console application developed for the CME 2201 Assignment 2: Graphs in Bioinformatics. The main purpose of the project is to represent and analyze the STRING Protein-Protein Interaction (PPI) Network by using a Graph Abstract Data Type (ADT).

Protein-protein interaction networks are important in bioinformatics because they help researchers understand biological processes, disease mechanisms, drug discovery, systems biology, network biology, and gene function prediction. In this project, proteins are modeled as graph vertices and protein-protein interactions are modeled as directed weighted edges.

The project reads Homo sapiens protein data from STRING dataset files, filters interactions according to a user-defined confidence score threshold, builds a directed weighted graph, and provides several graph-based analysis functions through a console menu.

---

## Assignment Context

The assignment requires a Java program that represents the STRING Protein-Protein Interaction Network with a Graph ADT. According to the assignment specification, the program must provide the following functionalities:

- Load graph using a confidence score threshold
- Search for a protein by protein ID
- Check whether two proteins have an interaction
- Find the most confident path between two proteins
- Calculate basic graph metrics
- Perform Breadth-First Search and Depth-First Search traversals

The assignment also requires the usage of:

- Java programming language
- Edge List represented graph structure
- Abstract Data Type design
- Object-Oriented Programming principles
- Exception handling where necessary

---

## Dataset

The project uses the STRING Homo sapiens protein-protein interaction dataset.

The archive contains the following dataset files:

```text
9606.protein.info.v12.0.txt
9606.protein.links.v12.0.txt
```

### 9606.protein.info.v12.0.txt

This file contains general protein information. The program reads protein data such as:

- Protein ID
- Protein name
- Protein size
- Annotation

Each protein is represented in the program by the `Protein` class.

### 9606.protein.links.v12.0.txt

This file contains protein-protein interaction data. Each interaction line includes two protein IDs and a confidence score.

During graph loading, the user enters a threshold value. Interactions with scores lower than the threshold are ignored. Interactions with scores greater than or equal to the threshold are added to the graph as directed weighted edges.

---

## Confidence Score Logic

STRING confidence scores show the reliability of protein interactions. In the assignment description, the confidence levels are explained as:

```text
score >= 0.900  -> highest confidence
score >= 0.700  -> high confidence or better
score >= 0.400  -> medium confidence or better
score <  0.400  -> low confidence links
```

In the provided STRING file, confidence scores are stored as integer-like values. For example, a value such as `700` corresponds to a high confidence threshold, while `900` corresponds to a highest confidence threshold.

When the program starts, it asks the user for a number to load the graph. This number is used as the filtering threshold.

Example:

```text
Enter a Number for Load Graph:
700
```

With this input, only interactions with a score of 700 or higher are loaded into the graph.

---

## Main Features

## 1. Load Graph

The graph is loaded from the STRING dataset files. The user enters a confidence score threshold, and the program only loads interactions whose score is greater than or equal to that threshold.

This feature is implemented mainly through:

```text
FileReader.java
Graph.java
Protein.java
Vertex.java
Edge.java
```

The graph is built dynamically. If a protein appears in a valid interaction, it is added as a vertex. The interaction between two proteins is then added as a directed weighted edge.

---

## 2. Search Protein by Protein ID

The user can enter a protein ID and search for its information in the loaded graph.

The program displays:

- Protein ID
- Protein name
- Protein size
- Annotation

Example menu option:

```text
1- Search Protein
```

This feature is handled by the `searchProteinById` method in the `Graph` class.

---

## 3. Check Interaction Between Two Proteins

The user can enter two protein IDs and check whether there is a directed interaction from the first protein to the second protein.

Example menu option:

```text
2- Check Interaction
```

If the edge exists, the program prints:

```text
Proteins have interaction
```

If the edge does not exist, the program prints:

```text
Proteins don't have interaction
```

This feature is implemented by combining:

```text
proteinsInteraction(...)
hasEdge(...)
```

inside the `Graph` class.

---

## 4. Find the Most Confident Path

The program allows the user to search for a path between two proteins. The implementation uses a priority queue approach similar to Dijkstra's algorithm.

Example menu option:

```text
3- Find The Most Confident Path
```

The algorithm keeps track of:

- Visited vertices
- Cost values
- Predecessor references
- Priority queue ordering

After the algorithm finishes, the path is reconstructed by following predecessor references from the destination protein back to the source protein. The result is stored in a stack and printed in order.

Important implementation files:

```text
Graph.java
Vertex.java
VertexInterface.java
GraphAlgorithmsInterface.java
```

---

## 5. Calculate Basic Graph Metrics

The program calculates and displays basic graph statistics.

Example menu option:

```text
4- Calculate Basic Graph Metrics
```

The calculated metrics are:

```text
Vertex Count
Edge Count
Average Degree
Diameter
Reciprocity
```

### Vertex Count

The number of proteins loaded as graph vertices.

### Edge Count

The number of protein-protein interactions loaded as directed edges.

### Average Degree

The average number of outgoing interactions per loaded protein.

### Diameter

The graph diameter is estimated by running BFS from every vertex and finding the maximum shortest reachable distance.

### Reciprocity

Reciprocity measures how many directed interactions have a reverse interaction. If protein A points to protein B and protein B also points to protein A, this contributes to reciprocity.

---

## 6. Breadth-First Search and Depth-First Search Traversals

The user can enter an origin protein ID and perform both BFS and DFS traversals from that protein.

Example menu option:

```text
5- Breadth-First and Depth-First Traverse
```

### Breadth-First Search

BFS uses a queue and explores the graph level by level. It is useful for observing nearby interaction neighborhoods around a selected protein.

### Depth-First Search

DFS uses a stack and explores paths as deeply as possible before backtracking. It is useful for observing longer interaction chains.

Both traversal methods reset the visited status of all vertices before running.

---

## Technologies Used

```text
Java
Eclipse IDE
Object-Oriented Programming
Graph Abstract Data Type
Edge List Graph Representation
Breadth-First Search
Depth-First Search
Priority Queue
HashMap
LinkedList
Stack
Queue
```

---

## Project Structure

The project source code is organized as follows:

```text
code/
└── src/
    ├── Assignment2/
    │   ├── Edge.java
    │   ├── FileReader.java
    │   ├── Graph.java
    │   ├── Protein.java
    │   ├── Test.java
    │   └── Vertex.java
    │
    ├── Interfaces/
    │   ├── BasicGraphInterface.java
    │   ├── GraphAlgorithmsInterface.java
    │   ├── GraphInetrface.java
    │   └── VertexInterface.java
    │
    └── module-info.java
```

The dataset files are placed inside the `code` folder:

```text
code/
├── 9606.protein.info.v12.0.txt
├── 9606.protein.links.v12.0.txt
└── src/
```

---

## Class Descriptions

## Test.java

`Test.java` is the main driver class of the application. The program starts from the `main` method in this class.

Its responsibilities are:

- Creating a `Graph<Protein>` object
- Creating a `FileReader` object
- Asking the user for the graph loading threshold
- Loading the graph
- Displaying the main console menu
- Taking user input
- Calling the correct graph operation based on menu choices
- Closing the scanner when the program terminates

The main menu includes:

```text
1- Search Protein
2- Check Interaction
3- Find The Most Confident Path
4- Calculate Basic Graph Metrics
5- Breadth-First and Depth-First Traverse
6- Exit
```

---

## Protein.java

`Protein.java` represents a protein object in the system.

It stores:

```text
id
name
size
annotation
```

Each protein becomes a vertex label inside the graph.

This class follows a simple model/entity structure and provides getter methods for accessing protein information.

---

## Edge.java

`Edge.java` represents a directed weighted edge in the graph.

It stores:

```text
end vertex
edge weight
```

In this project, an edge represents an interaction from one protein to another protein. The edge weight represents the interaction confidence score.

---

## Vertex.java

`Vertex.java` represents a graph vertex. In this project, each vertex corresponds to a protein.

The class stores:

```text
label
visited status
previous vertex
edge list
cost
```

The edge list is implemented with a `LinkedList<Edge<T>>`. This satisfies the requirement of using an edge list represented graph structure.

Important responsibilities of `Vertex.java`:

- Store outgoing edges
- Prevent duplicate edges
- Provide neighbor iterator
- Provide weight iterator
- Support visited/unvisited operations
- Store predecessor information for path reconstruction
- Store cost information for path-related algorithms

---

## Graph.java

`Graph.java` is the core data structure of the project. It manages vertices, edges, graph searches, traversals, metrics, and path analysis.

The graph internally uses:

```text
Map<T, VertexInterface<T>> vertexMap
int edgeCount
```

Important methods include:

```text
addVertex(...)
addEdge(...)
hasEdge(...)
getNumberofVertices()
getNumberofEdges()
clear()
findProteinById(...)
searchProteinById(...)
proteinsInteraction(...)
getBreadthFirstTraversal(...)
getDepthFirstTraversal(...)
getMostConfidentPath(...)
basicGraphMetrics()
getAverageDegree()
getReciprocity()
getDiameter()
```

This class is responsible for most of the assignment functionality.

---

## FileReader.java

`FileReader.java` is responsible for reading dataset files and building the graph.

It reads two files:

```text
9606.protein.info.v12.0.txt
9606.protein.links.v12.0.txt
```

The class first reads the protein information file and stores proteins in a `HashMap` for fast lookup.

Then it reads the interaction file. For each interaction:

1. It reads the two protein IDs.
2. It reads the confidence score.
3. It compares the confidence score with the user-defined threshold.
4. If the score is high enough, it finds the related proteins.
5. It adds the proteins as vertices.
6. It adds the interaction as a directed weighted edge.

Using a `HashMap` for protein lookup improves performance because the dataset is large.

---

## BasicGraphInterface.java

This interface defines the basic graph operations:

```text
addVertex
addEdge
hasEdge
isEmpty
getNumberofVertices
getNumberofEdges
clear
```

It supports the ADT-based design of the project.

---

## GraphAlgorithmsInterface.java

This interface defines graph algorithm operations:

```text
getBreadthFirstTraversal
getDepthFirstTraversal
getMostConfidentPath
```

It separates graph algorithm behavior from the basic graph operation interface.

---

## GraphInetrface.java

`GraphInetrface.java` combines the basic graph operations and graph algorithm operations by extending:

```text
BasicGraphInterface<T>
GraphAlgorithmsInterface<T>
```

Note: The file name appears as `GraphInetrface.java` in the submitted project.

---

## VertexInterface.java

This interface defines the operations that a vertex must support.

Important methods include:

```text
visit
unvisit
isVisited
connect
getNeighborIterator
getWeightIterator
getUnvisitedNeighbor
setPredecessor
getPredecessor
setCost
getCost
```

This interface is used by the `Vertex` class and helps keep the graph implementation more modular.

---

## Object-Oriented Programming Principles

The project applies Object-Oriented Programming principles in several ways.

## Encapsulation

Classes such as `Protein`, `Edge`, and `Vertex` keep their fields private and provide controlled access through methods.

For example, `Protein` stores the protein ID, name, size, and annotation as private fields and provides getter methods.

## Abstraction

The graph structure is abstracted through interfaces:

```text
BasicGraphInterface
GraphAlgorithmsInterface
GraphInetrface
VertexInterface
```

This allows the program to define what operations a graph and vertex should provide without exposing every implementation detail.

## Modularity

The project separates responsibilities into different classes:

```text
Protein     -> stores protein data
Edge        -> stores interaction edge data
Vertex      -> stores graph vertex data
Graph       -> manages graph operations
FileReader  -> loads dataset files
Test        -> controls the console menu
```

This makes the program easier to read, maintain, and extend.

## Generic Programming

The graph and vertex classes use generic types:

```text
Graph<T>
Vertex<T>
Edge<T>
```

Although the project uses `Protein` objects as labels, this design allows the graph structure to work with other object types as well.

---

## Algorithms Used

## Breadth-First Search

BFS is implemented with a queue.

General logic:

```text
1. Reset all vertices.
2. Mark the origin vertex as visited.
3. Add the origin vertex to the queue.
4. Remove the front vertex from the queue.
5. Visit all unvisited neighbors.
6. Continue until the queue becomes empty.
```

BFS is used for:

- Traversing the graph
- Diameter calculation

---

## Depth-First Search

DFS is implemented with a stack.

General logic:

```text
1. Reset all vertices.
2. Mark the origin vertex as visited.
3. Push the origin vertex onto the stack.
4. Move to an unvisited neighbor if possible.
5. If no unvisited neighbor exists, pop from the stack.
6. Continue until the stack becomes empty.
```

DFS is used for exploring interaction paths deeply.

---

## Priority Queue Based Path Search

The `getMostConfidentPath` method uses a priority queue approach similar to Dijkstra's algorithm.

General logic:

```text
1. Reset all vertices.
2. Set the origin cost to 0.
3. Insert the origin into the priority queue.
4. Repeatedly remove the vertex with the smallest current cost.
5. Update neighboring vertices if a better cost is found.
6. Store predecessor references.
7. Reconstruct the path from destination to origin.
```

The path is reconstructed using a stack.

---

## Diameter Calculation

The diameter is calculated by running BFS from every vertex.

General logic:

```text
1. For each vertex in the graph:
   a. Run BFS.
   b. Find the maximum reachable distance from that vertex.
2. Keep the largest distance found.
3. Return it as the diameter.
```

This approach is simple and understandable, but it may be computationally expensive for very large graphs.

---

## How to Run the Project

## Requirements

Before running the project, make sure you have:

```text
Java installed
Eclipse IDE or another Java IDE
The dataset files in the correct directory
```

The dataset files must be accessible with these names:

```text
9606.protein.info.v12.0.txt
9606.protein.links.v12.0.txt
```

In the submitted project, these files are located in the `code` folder.

---

## Running with Eclipse

1. Open Eclipse.
2. Click `File`.
3. Select `Import`.
4. Choose `Existing Projects into Workspace`.
5. Select the project folder.
6. Make sure the `src` folder is recognized as source code.
7. Make sure the dataset files are in the working directory.
8. Open `Test.java`.
9. Run the `main` method.

---

## Running from Terminal

If you want to run the project manually, go to the folder that contains the `src` directory and dataset files.

Example structure:

```text
code/
├── 9606.protein.info.v12.0.txt
├── 9606.protein.links.v12.0.txt
└── src/
```

Then compile and run:

```bash
javac -d out src/Assignment2/*.java src/Interfaces/*.java
java -cp out Assignment2.Test
```

If the program cannot find the dataset files, check that the terminal is opened from the correct working directory.

---

## Example Program Flow

When the program starts, it first asks for a confidence threshold:

```text
Enter a Number for Load Graph:
```

After loading the graph, the menu appears:

```text
----------------- MENU -----------------
1- Search Protein
2- Check Interaction
3- Find The Most Confident Path
4- Calculate Basic Graph Metrics
5- Breadth-First and Depth-First Traverse
6- Exit
----------------------------------------
Enter Option:
```

Example use cases:

```text
Option 1 -> Search a protein by ID
Option 2 -> Check if two proteins interact
Option 3 -> Find a path between two proteins
Option 4 -> Display graph metrics
Option 5 -> Run BFS and DFS from a selected protein
Option 6 -> Exit the program
```

---

## Report-Based Summary

The project report describes the system as a completed Protein-Protein Interaction Network Project developed for the CME 2201 course.

According to the report, the project aims to:

- Develop a Java-based graph application
- Represent proteins as vertices
- Represent interactions as directed weighted edges
- Filter interactions with a confidence score threshold
- Search proteins by ID
- Check interactions between proteins
- Find a path between proteins
- Calculate graph metrics
- Perform BFS and DFS traversals

The report also explains that the main performance challenge was managing protein lookup in a large dataset. To solve this problem, the implementation uses a `HashMap` to store protein objects while reading the input files. This makes protein access faster during graph construction and analysis.

The report states that the project follows the assignment requirements and implements all expected functionalities.

---

## Possible Improvements

The project can be improved in several ways:

- Add a graphical user interface
- Add better input validation
- Add clearer error messages when a protein ID is not found
- Save graph metrics to an output file
- Export BFS and DFS results to a text file
- Add unit tests for graph methods
- Improve the most confident path calculation according to biological confidence interpretation
- Optimize diameter calculation for large graphs
- Add support for undirected graph analysis
- Add visualization for protein interaction networks
- Add command-line arguments for file paths and threshold values

---

## Contributors

```text
 - Ulaş Tepeli
 - Ahmet Refik Kubur
```

---


