package edu.iastate.cs228.hw3;

import java.util.AbstractSequentialList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * Implementation of the list interface based on linked nodes
 * that store multiple items per node.  Rules for adding and removing
 * elements ensure that each node (except possibly the last one)
 * is at least half full.
 * @author Andrew Johnson
 */
public class StoutList<E extends Comparable<? super E>> extends AbstractSequentialList<E>
{
  /**
   * Default number of elements that may be stored in each node.
   */
  private static final int DEFAULT_NODESIZE = 4;
  
  /**
   * Number of elements that can be stored in each node.
   */
  private final int nodeSize;
  
  /**
   * Dummy node for head.  It should be private but set to public here only  
   * for grading purpose.  In practice, you should always make the head of a 
   * linked list a private instance variable.  
   */
  public Node head;
  
  /**
   * Dummy node for tail.
   */
  private Node tail;
  
  /**
   * Number of elements in the list.
   */
  private int size;
  
  public static void main(String[] args) {
	  System.out.println("-----------------------------------");
      System.out.println("Testing documentation tests...");
      System.out.println("-----------------------------------");

      StoutList list = new StoutList(4);

      list.add(0, "A");
      list.add(1, "B");
      //list.add(2, "C");
      //list.add(3, "D");
      //list.add(4, "E");

      System.out.println("Printing example list...");
      System.out.println(list.toStringInternal());
      System.out.println();

      list.add("V");

      System.out.println("add V");
      System.out.println(list.toStringInternal());
      System.out.println();

      list.add("W");

      System.out.println("add W");
      System.out.println(list.toStringInternal());
      System.out.println();

      list.add(2, "X");

      System.out.println("add X at indice 2");
      System.out.println(list.toStringInternal());
      System.out.println();

      list.add(2, "Y");

      System.out.println("add Y at indice 2");
      System.out.println(list.toStringInternal());
      System.out.println();

      list.add(2, "Z");

      System.out.println("add Z at indice 2");
      System.out.println(list.toStringInternal());
      System.out.println();
  }

  
  /**
   * Constructs an empty list with the default node size.
   */
  public StoutList()
  {
    this(DEFAULT_NODESIZE);
    
  }

  /**
   * Constructs an empty list with the given node size.
   * @param nodeSize number of elements that may be stored in each node, must be 
   *   an even number
   */
  public StoutList(int nodeSize)
  {
    if (nodeSize <= 0 || nodeSize % 2 != 0) throw new IllegalArgumentException();
    
    // dummy nodes
    head = new Node();
    tail = new Node();
    head.next = tail;
    tail.previous = head;
    this.nodeSize = nodeSize;
  }
  
  /**
   * Constructor for grading only.  Fully implemented. 
   * @param head
   * @param tail
   * @param nodeSize
   * @param size
   */
  public StoutList(Node head, Node tail, int nodeSize, int size)
  {
	  this.head = head; 
	  this.tail = tail; 
	  this.nodeSize = nodeSize; 
	  this.size = size; 
  }

  @Override
  public int size()
  {
    return size;
  }
  
  @Override
	public boolean add(E item) {
		//if item is null throw exception
		if (item == null) {
			throw new NullPointerException();
		}
		//if the item is already in the nodes then it shouldnt be added
		if(contains(item))
			return false;

		//if it is an empty list
		if (size == 0) {
			Node n = new Node();
			n.addItem(item);
			head.next = n;
			n.previous = head;
			n.next = tail;
			tail.previous = n;
		} else {
			//if last node is NOT full, add the item to the last node
			if (tail.previous.count < nodeSize) {
				tail.previous.addItem(item);
			}
			//if last node is full, create another node at the end and add the item
			else {
				Node n = new Node();
				n.addItem(item);
				Node temp = tail.previous;
				temp.next = n;
				n.previous = temp;
				n.next = tail;
				tail.previous = n;
			}
		}
		size++;
		return true;
	}

  @Override
  public void add(int pos, E item)
  {
    if(pos < 0)
    	throw new IndexOutOfBoundsException();
    //if the list is empty, create a new node
    if(head.next == tail || (pos >= size && pos >= nodeSize)) {
        add(item);
        return;
    }

    NodeInfo nodeinfo = find(pos);
    Node node = nodeinfo.node;
    int offset = nodeinfo.offset;
    //otherwise if off = 0 and one of the following two cases occurs
    if(offset == 0) {
    	//if n has a predecessor which has fewer than M elements (and is not the head), put X in n’s predecessor
    	if(node.previous.count < nodeSize && node.previous != head ) {
    		node.previous.addItem(item);
    		size++;
    		return;
    	}
    	//if n is the tail node and n’s predecessor has M elements, create a new node and put X at offset 0
    	if(node == tail && node.previous.count == nodeSize) {
    		add(item);
    		return;
    	}
    }
    //otherwise if there is space in node n, put X in node n at offset off, shifting array elements as necessary
    if(node.count < nodeSize) {
    	node.addItem(offset, item);
    	size++;
      //  if(added) {
        //	node.removeItem(node.count);
       // }
    	return;
    }
    //otherwise, perform a split operation: move the last M/2 elements of node n into a new successor node n', and then
    else{
    	Node succesorNode = new Node();
    	int half = nodeSize/2;
    	int i = 0;
    	while(i < half) {
    		succesorNode.addItem(node.data[half]);
    		node.removeItem(half);
    		i++;
    	}
    	
    	Node oldSuccesor = node.next;
    	node.next = succesorNode;
    	succesorNode.previous = node;
    	succesorNode.next = oldSuccesor;
		oldSuccesor.previous = succesorNode;
    	//if off <= M/2, put X in node n at offset off
    	if (offset <= nodeSize / 2) {
    		node.addItem(offset, item);
    	}
    	//if off >= M/2, put X in node n at offset (off - M/2)
    	if (offset > nodeSize / 2) {
    		succesorNode.addItem((offset - nodeSize / 2), item);
    	}
    }
    size++;
  }

  @Override
	public E remove(int pos) {
		if (pos < 0 || pos > size)
			throw new IndexOutOfBoundsException();
		
		NodeInfo nodeInfo = find(pos);
		Node node = nodeInfo.node;
		int offset = nodeInfo.offset;
		E nodeValue = node.data[offset];
		//if the node n containing X is the last node and has only one element, delete it
		if(node.next == tail && node.count == 1) {
			Node predecessor = node.previous;
			predecessor.next = node.next;
			node.next.previous = predecessor;
			node = null;
		}
		//otherwise, if n is the last node (thus with two or more elements) , or if n has more than M / 
		//elements, remove X from n, shifting elements as necessary;
		else if(node.next == tail || node.count > nodeSize / 2) {
			node.removeItem(offset);
		}
		//otherwise (the node n must have at most M / 2elements), look at its success or n' (note that we don’t
		//look at the predecessor of n) and perform a merge operation as follows:
		else {
			node.removeItem(offset);
			Node succesor = node.next;
			//if the successor node n' has more than elements, move the first element from n' to n.(mini-merge)
			if(succesor.count > nodeSize/2) {
				node.addItem(succesor.data[0]);
				succesor.removeItem(0);
			}
			//f the successor node n' has or fewer elements, then move all elements from n' to n and delete n' (full merge)
			else if(succesor.count <= nodeSize / 2) {
				for(int i = 0; i < succesor.count; i++) {
					node.addItem(succesor.data[i]);
				}
				node.next = succesor.next;
				succesor.next.previous = node;
				succesor = null;
			}
		}
		size--;
		return nodeValue;
	}

  /**
   * Sort all elements in the stout list in the NON-DECREASING order. You may do the following. 
   * Traverse the list and copy its elements into an array, deleting every visited node along 
   * the way.  Then, sort the array by calling the insertionSort() method.  (Note that sorting 
   * efficiency is not a concern for this project.)  Finally, copy all elements from the array 
   * back to the stout list, creating new nodes for storage. After sorting, all nodes but 
   * (possibly) the last one must be full of elements.  
   *  
   * Comparator<E> must have been implemented for calling insertionSort().    
   */
  public void sort()
  {
		E[] sorted = (E[]) new Comparable[size];

		int tempIndex = 0;
		Node next = head.next;
		while (next != tail) {
			//traversing the list and copying it into an array
			for (int i = 0; i < next.count; i++) {
				sorted[tempIndex] = next.data[i];
				tempIndex++;
			}
			next = next.next;
		}
		//destroying all the storage nodes
		head.next = tail;
		tail.previous = head;
		//sorting the array
		insertionSort(sorted, new ElementComparator());
		size = 0;
		//creating the new nodes and adding them back
		for (int i = 0; i < sorted.length; i++) {
			add(sorted[i]);
		}
  }
  
  /**
   * Sort all elements in the stout list in the NON-INCREASING order. Call the bubbleSort()
   * method.  After sorting, all but (possibly) the last nodes must be filled with elements.  
   *  
   * Comparable<? super E> must be implemented for calling bubbleSort(). 
   */
  public void sortReverse() 
  {
		E[] sorted = (E[]) new Comparable[size];

		int tempIndex = 0;
		Node next = head.next;
		while (next != tail) {
			//traversing the list and copying it into an array
			for (int i = 0; i < next.count; i++) {
				sorted[tempIndex] = next.data[i];
				tempIndex++;
			}
			next = next.next;
		}
		//destroying all the storage nodes
		head.next = tail;
		tail.previous = head;
		//sorting the array
		bubbleSort(sorted);
		size = 0;
		//creating the new nodes and adding them back
		for (int i = 0; i < sorted.length; i++) {
			add(sorted[i]);
		}
  }
  
  @Override
  public Iterator<E> iterator()
  {
    return new StoutListIterator();
  }

  @Override
  public ListIterator<E> listIterator()
  {
	return new StoutListIterator();
  }

  @Override
  public ListIterator<E> listIterator(int index)
  {
	return new StoutListIterator(index);
  }
  
  /**
   * Returns a string representation of this list showing
   * the internal structure of the nodes.
   */
  public String toStringInternal()
  {
    return toStringInternal(null);
  }

  /**
   * Returns a string representation of this list showing the internal
   * structure of the nodes and the position of the iterator.
   *
   * @param iter
   *            an iterator for this list
   */
  public String toStringInternal(ListIterator<E> iter) 
  {
      int count = 0;
      int position = -1;
      if (iter != null) {
          position = iter.nextIndex();
      }

      StringBuilder sb = new StringBuilder();
      sb.append('[');
      Node current = head.next;
      while (current != tail) {
          sb.append('(');
          E data = current.data[0];
          if (data == null) {
              sb.append("-");
          } else {
              if (position == count) {
                  sb.append("| ");
                  position = -1;
              }
              sb.append(data.toString());
              ++count;
          }

          for (int i = 1; i < nodeSize; ++i) {
             sb.append(", ");
              data = current.data[i];
              if (data == null) {
                  sb.append("-");
              } else {
                  if (position == count) {
                      sb.append("| ");
                      position = -1;
                  }
                  sb.append(data.toString());
                  ++count;

                  // iterator at end
                  if (position == size && count == size) {
                      sb.append(" |");
                      position = -1;
                  }
             }
          }
          sb.append(')');
          current = current.next;
          if (current != tail)
              sb.append(", ");
      }
      sb.append("]");
      return sb.toString();
  }

  /**
   * @author Andrew Johnson
   * Class that represents the info of a specific node
   * 
   */
  private class NodeInfo{
	  public Node node;
	  public int offset;
	  /**
	   * Constructor that looks at a specific node and that nodes specific element at an offset
	   * @param node - node that is being looked at
	   * @param offset - the offset of the specific element of the node
	   */
	  public NodeInfo(Node node, int offset){
		  this.node = node;
		  this.offset = offset;
	  }
	  

  }
  /**
   * Searches for an element in the nodes and provides the info of the element at the position
   * 
   * @param pos - the position of the element that trying to be found
   * @return - the info of the element in the node at the given position
   */
  private NodeInfo find(int pos) {
		Node node = head.next;
		int currPos = 0;
		while (node != tail) {
			if (currPos + node.count <= pos) {
				currPos += node.count;
				node = node.next;
				continue;
			}

			NodeInfo nodeInfo = new NodeInfo(node, pos - currPos);
			return nodeInfo;
		}
		return null;
	}

  /**
   * Node type for this list.  Each node holds a maximum
   * of nodeSize elements in an array.  Empty slots
   * are null.
   */
  private class Node
  {
    /**
     * Array of actual data elements.
     */
    // Unchecked warning unavoidable.
    public E[] data = (E[]) new Comparable[nodeSize];
    
    /**
     * Link to next node.
     */
    public Node next;
    
    /**
     * Link to previous node;
     */
    public Node previous;
    
    /**
     * Index of the next available offset in this node, also 
     * equal to the number of elements in this node.
     */
    public int count;

    /**
     * Adds an item to this node at the first available offset.
     * Precondition: count < nodeSize
     * @param item element to be added
     */
    void addItem(E item)
    {
      if (count >= nodeSize)
      {
        return;
      }
      data[count++] = item;
      //useful for debugging
      //      System.out.println("Added " + item.toString() + " at index " + count + " to node "  + Arrays.toString(data));
    }
  
    /**
     * Adds an item to this node at the indicated offset, shifting
     * elements to the right as necessary.
     * 
     * Precondition: count < nodeSize
     * @param offset array index at which to put the new element
     * @param item element to be added
     */
    void addItem(int offset, E item)
    {
      if (count >= nodeSize)
      {
    	  return;
      }
      for (int i = count - 1; i >= offset; --i)
      {
        data[i + 1] = data[i];
      }
      ++count;
      data[offset] = item;
      //useful for debugging 
//      System.out.println("Added " + item.toString() + " at index " + offset + " to node: "  + Arrays.toString(data));
    }

    /**
     * Deletes an element from this node at the indicated offset, 
     * shifting elements left as necessary.
     * Precondition: 0 <= offset < count
     * @param offset
     */
    void removeItem(int offset)
    {
      E item = data[offset];
      for (int i = offset + 1; i < nodeSize; ++i)
      {
        data[i - 1] = data[i];
      }
      data[count - 1] = null;
      --count;
    }    
  }
 
  private class StoutListIterator implements ListIterator<E>{
	// constants you possibly use ...   

	// instance variables ...
	  /**int used to track the location of the cursor*/
	  private int cursor;
	  /**int used to track the last action done by the program*/
	  private int lastAction;
	  /**the values of the nodes in the form of an array*/
	  private E[] array;
    /**
     * Default constructor 
     */
    public StoutListIterator(){
    	cursor = 0;
    	lastAction = -1;
    	listToArray();
    }

    /**
     * Constructor finds node at a given position.
     * @param pos
     */
    public StoutListIterator(int pos){
    	cursor = pos;
    	lastAction = -1;
    	listToArray();
    }
    


    @Override
    public boolean hasNext(){
    	if (cursor >= size)
			return false;
    	else
    		return true;
    }

    @Override
    public E next(){
    	if (!hasNext())
			throw new NoSuchElementException();
    	
    	lastAction = 1;
		return array[cursor++];
    }

    @Override
    public void remove(){
    //If the last action wasnt next or previous throw an exception
    if(lastAction == -1) {
		throw new IllegalStateException();
    }
    //Checks if the last action that was done was next
	if (lastAction == 1) {
		StoutList.this.remove(cursor - 1);
		listToArray();
		cursor--;
		if (cursor < 0)
			cursor = 0;
		} 
	//Checks if the last action that was done was previous
	else if (lastAction == 0) {
		StoutList.this.remove(cursor);
		listToArray();
	}
	lastAction = -1;
    }
    
    // Other methods you may want to add or override that could possibly facilitate 
    // other operations, for instance, addition, access to the previous element, etc.
    // 
    // ...
    // 
    /**
     * Converts the values of the nodes to an array format so that tracking the individual elements is easier
     */
    public void listToArray() {
    	array = (E[]) new Comparable[size];
		Node next = head.next;
		int tempIndex = 0;
		while (next != tail) {
			for (int i = 0; i < next.count; i++) {
				array[tempIndex] = next.data[i];
				tempIndex++;
			}
			next =  next.next;
		}
    }

	@Override
	public boolean hasPrevious() {
		if (cursor <= 0)
			return false;
		else
			return true;
	}

	@Override
	public E previous() {
		if (!hasPrevious())
			throw new NoSuchElementException();
		
		lastAction = 0;
		cursor--;
		return array[cursor];
	}

	@Override
	public int nextIndex() {
		return cursor;
	}

	@Override
	public int previousIndex() {
		return cursor - 1;
	}

	@Override
	public void set(E e) {
		//if the last action done was not next or previous throw an exception
		if(lastAction == -1) {
			throw new IllegalStateException();
		}
		//if the last action that was done was next add the element 1 behind the cursor
		if(lastAction == 1) {
			NodeInfo nodeInfo = find(cursor - 1);
			nodeInfo.node.data[nodeInfo.offset] = e;
			array[cursor - 1] = e;
		}
		//if the last action done was previous put the element at the cursor
		else if(lastAction == 0) {
			NodeInfo nodeInfo = find(cursor);
			nodeInfo.node.data[nodeInfo.offset] = e;
			array[cursor] = e;
		}
		
	}

	@Override
	public void add(E e) {
		//if the element is null throw an exception
		if (e == null)
			throw new NullPointerException();
		
		StoutList.this.add(cursor, e);
		cursor++;
		listToArray();
		lastAction = -1;
		
	}
  }
  

  /**
   * Sort an array arr[] using the insertion sort algorithm in the NON-DECREASING order. 
   * @param arr   array storing elements from the list 
   * @param comp  comparator used in sorting 
   */
  private void insertionSort(E[] arr, Comparator<? super E> comp){
	  for (int i = 1; i < arr.length; i++) {
			E key = arr[i];
			int j = i - 1;

			while (j >= 0 && comp.compare(arr[j], key) > 0) {
				arr[j + 1] = arr[j];
				j--;
			}
			arr[j + 1] = key;
		}
  }
  
  /**
   * Sort arr[] using the bubble sort algorithm in the NON-INCREASING order. For a 
   * description of bubble sort please refer to Section 6.1 in the project description. 
   * You must use the compareTo() method from an implementation of the Comparable 
   * interface by the class E or ? super E. 
   * @param arr  array holding elements from the list
   */
  private void bubbleSort(E[] arr){
	  int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (arr[j].compareTo(arr[j + 1]) < 0) {
					E temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
  }
  /**
   * 
   * @author Andrew Johnson
   * Class that is used in the insertion sort method
   * @param <E>
   */
	class ElementComparator<E extends Comparable<E>> implements Comparator<E> {
		@Override
		/**
		 * @param E e1 - first element that need to be compared
		 * @param E e2 - second element that needs to be compared
		 * @return an int the represents the outcome of the comparison
		 */
		public int compare(E e1, E e2) {
			return e1.compareTo(e2);
		}

	}
}