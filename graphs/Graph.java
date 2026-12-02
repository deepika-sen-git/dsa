// A Graph is a non-linear data structure consisting of vertices (nodes) and
// edges (connections).

// Terminology Meaning
// Vertex / Node: An individual element
// Edge: Connection between two vertices
// Adjacent vertices: Vertices directly connected
// Incident edge: Edge connected to a vertex
// Degree: Number of edges connected to a vertex (undirected)
// In-degree: Number of incoming directed edges
// Out-degree: Number of outgoing directed edges
// Path: Sequence of connected vertices
// Path length: Number of edges in the path
// Cycle: Path that starts and ends at the same vertex
// Self-loop: Edge connecting a vertex to itself
// Parallel edges: Multiple edges between the same vertices
// Connected graph: Every pair of vertices has a path between them
// Component: Maximal connected portion of a graph
// Isolated vertex: Vertex with no incident edges
// Weighted graph: Edges have associated costs or weights
// Subgraph: A graph formed from some vertices and edges
// Simple graph: No self-loops or parallel edges

// Important graph types

// A. Undirected graph
// Connections work in both directions.

// B. Directed graph (Digraph)
// Connections have directions.

// C. Weighted graph
// Every edge has a cost, distance, or weight.

// D. Unweighted graph
// Edges represent connections without an associated numerical cost.

// E. Cyclic and acyclic graphs
// - Cyclic: Contains at least one cycle.
// - Acyclic: Contains no cycles.

// F. DAG (Directed Acyclic Graph)
// A directed graph with no directed cycles.

// G. Complete graph
// Every distinct pair of vertices is connected by an edge.

// H. Bipartite graph
// Vertices can be divided into two sets such that edges only connect vertices from opposite sets.



// Graph representation in Java

// A. Adjacency Matrix
// A 2D array represents connections between vertices.

// Consider:
// V={0,1,2,3}

// E={(0,1),(0,2),(1,3),(2,3)}

// B. Adjacency List
// This is the most commonly used representation in DSA coding problems.

// Each vertex stores a list of its neighboring vertices.