package edu.iastate.cs228.hw1;

/**
 * 
 * @author Anuj Jani
 *	Also provide appropriate comments for this class
 *
 */
public abstract class TownCell {

	protected Town plain;
	protected int row;
	protected int col;
	
	
	// constants to be used as indices.
	protected static final int RESELLER = 0;
	protected static final int EMPTY = 1;
	protected static final int CASUAL = 2;
	protected static final int OUTAGE = 3;
	protected static final int STREAMER = 4;
	
	public static final int NUM_CELL_TYPE = 5;
	
	//Use this static array to take census.
	public static final int[] nCensus = new int[NUM_CELL_TYPE];

	public TownCell(Town p, int r, int c) {
		plain = p;
		row = r;
		col = c;
	}
	
	/**
	 * Checks all neigborhood cell types in the neighborhood.
	 * Refer to homework pdf for neighbor definitions (all adjacent
	 * neighbors excluding the center cell).
	 * Use who() method to get who is present in the neighborhood
	 *  
	 * @param counts of all customers
	 */
	public void census(int nCensus[]) {
		// zero the counts of all customers
		nCensus[RESELLER] = 0; 
		nCensus[EMPTY] = 0; 
		nCensus[CASUAL] = 0; 
		nCensus[OUTAGE] = 0; 
		nCensus[STREAMER] = 0; 

		//plain.isAdjacent(plain.getElement(row , col , plain.getGrid()) , plain.getElement(i , j , plain.getGrid()))
		for(int i = 0; i < plain.getLength(); i++) {
			for(int j = 0; j < plain.getWidth(); j++) {
				if (plain.isAdjacent(plain.getElement(row , col , plain.getGrid()) , plain.getElement(i , j , plain.getGrid()))) {
					if (plain.getElement(i , j , plain.getGrid()).who() == State.RESELLER)
						nCensus[RESELLER]++;
					else if (plain.getElement(i , j , plain.getGrid()).who() == State.EMPTY)
						nCensus[EMPTY]++;
					else if (plain.getElement(i , j , plain.getGrid()).who() == State.CASUAL)
						nCensus[CASUAL]++;
					else if (plain.getElement(i , j , plain.getGrid()).who() == State.OUTAGE)
						nCensus[OUTAGE]++;
					else if (plain.getElement(i , j , plain.getGrid()).who() == State.STREAMER)
						nCensus[STREAMER]++;
				}
			}
		}
		
		if (plain.getElement(row , col , plain.getGrid()).who() == State.RESELLER)
				nCensus[0]--;
		else if (plain.getElement(row , col , plain.getGrid()).who() == State.EMPTY)
			nCensus[1]--;
		else if (plain.getElement(row , col , plain.getGrid()).who() == State.CASUAL)
			nCensus[2]--;
		else if (plain.getElement(row , col , plain.getGrid()).who() == State.OUTAGE)
			nCensus[3]--;
		else if (plain.getElement(row , col , plain.getGrid()).who() == State.STREAMER)
			nCensus[4]--;

	}


	/**
	 * Gets the identity of the cell.
	 * 
	 * @return State
	 */
	public abstract State who();

	/**
	 * Determines the cell type in the next cycle.
	 * 
	 * @param tNew: town of the next cycle
	 * @return TownCell
	 */
	public abstract TownCell next(Town tNew);
}
