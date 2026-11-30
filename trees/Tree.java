package trees;

// Terminology	    Meaning

// Node	    Individual element
// Root	    Topmost node
// Edge	    Connection between two nodes
// Parent	Immediate predecessor
// Child	Immediate successor
// Siblings	    Nodes sharing the same parent
// Leaf / External node	    Node with no children
// Internal node	    Node with at least one child
// Degree of node	    Number of children
// Degree of tree	    Maximum node degree
// Path	               Sequence of connected nodes
// Path length	    Number of edges in path
// Ancestor	    Parent, grandparent, etc.
// Descendant	Child, grandchild, etc.
// Subtree	    A node and all its descendants
// Depth	    Number of edges from root
// Height of node	    Longest downward path to a leaf
// Height of tree	    Height of its root
// Level	    Commonly depth + 1 (root at level 1)
// Forest	    Collection of disjoint trees

// A Tree is a non-linear, hierarchical data structure consisting of nodes connected through edges.

// Unlike arrays, linked lists, stacks, and queues, where elements are generally arranged sequentially, Trees represent relationships between elements.

// A. General Tree  A node can have any number of children.
// B. Binary Tree   Each node can have at most two children: - Left child - Right child
// C. Full Binary Tree      Every node has either: - Zero children, or - Exactly two children.
// D. Complete Binary Tree      All levels are completely filled except possibly the last, and the last level is filled from left to right.
// E. Perfect Binary Tree       Every internal node has two children, and all leaf nodes are at the same level.
// F. Balanced Binary Tree      The left and right subtree heights remain reasonably close, depending on the balancing definition.
// G. Skewed Tree       Every node has only one child, creating something similar to a linked list.
// H. Binary Search Tree (BST) A BST follows this ordering rule:
//              - Left subtree contains values smaller than the node.
//              - Right subtree contains values greater than the node.
//              - Both subtrees must also follow BST rules.
// I. AVL Tree      A self-balancing Binary Search Tree.
// J. Red-Black Tree        A self-balancing BST that assigns colors (red/black) to nodes and maintains specific balancing rules.
// K. Heap          complete binary tree following a heap property.
                    // - Min Heap: Parent ≤ children.
                    // - Max Heap: Parent ≥ children.
// L. Trie (Prefix Tree)        A tree designed to store strings character by character.
// M. Segment Tree              A specialized tree for range queries and updates.
// N. Fenwick Tree (Binary Indexed Tree)        A tree-like array structure used for efficient prefix sums and updates.

public class Tree {

    
    
}
