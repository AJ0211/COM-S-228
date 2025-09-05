package edu.iastate.cs228.hw1;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * @author <<Write your name here>>
 *
 * The ISPBusiness class performs simulation over a grid 
 * plain with cells occupied by different TownCell types.
 *
 */
public class ISPBusiness {
	static double pTotal = 0;
	/**
	 * Returns a new Town object with updated grid value for next billing cycle.
	 * @param tOld: old/current Town object.
	 * @return: New town object.
	 */
	public static Town updatePlain(Town tOld) {
		Town tNew = new Town(tOld.getLength(), tOld.getWidth());
		
		for(int i = 0; i < tOld.getLength(); i++) {
			for(int j = 0; j < tOld.getWidth(); j++) {
				tOld.getElement(i, j, tOld.getGrid()).census(tOld.getElement(i, j, tOld.getGrid()).nCensus);
				tNew.grid[i][j] = tOld.grid[i][j].next(tNew);
				tNew.getElement(i, j, tNew.getGrid()).plain = tNew;
			}
		}
		return tNew;
	}
	
	/**
	 * Returns the profit for the current state in the town grid.
	 * @param town
	 * @return
	 */
	public static int getProfit(Town town) {
		
		int nCasual = 0;
		
		for(int i = 0; i < town.getLength(); i++) {
			for(int j = 0; j < town.getWidth(); j++) {
				if (town.getElement(i , j , town.getGrid()).who() == State.CASUAL)
					nCasual++;
			}
		}
        pTotal = nCasual + pTotal;

		return nCasual;
	}
	

	/**
	 *  Main method. Interact with the user and ask if user wants to specify elements of grid
	 *  via an input file (option: 1) or wants to generate it randomly (option: 2).
	 *  
	 *  Depending on the user choice, create the Town object using respective constructor and
	 *  if user choice is to populate it randomly, then populate the grid here.
	 *  
	 *  Finally: For 12 billing cycle calculate the profit and update town object (for each cycle).
	 *  Print the final profit in terms of %. You should print the profit percentage
	 *  with two digits after the decimal point:  Example if profit is 35.5600004, your output
	 *  should be:
	 *
	 *	35.56%
	 *  
	 * Note that this method does not throw any exception, so you need to handle all the exceptions
	 * in it.
	 * 
	 * @param args
	 * @throws FileNotFoundException 
	 * 
	 */
	public static void main(String []args) throws FileNotFoundException {
		Scanner scan = new Scanner(System.in);
		//Town town = new Town(4,4);
		//town.randomInit(10);
		//System.out.println(town.toString());
		
		/*for(int i = 1; i <= 11; i++) {
			System.out.println("After Iteration: " + i);
			town = updatePlain(town);
			System.out.println(town.toString());
		}*/
		System.out.println("Populate grid by file - 1 or randomly - 2");
		int choice = scan.nextInt();
		scan.nextLine();
		if(choice == 1) {
			System.out.println("enter the name of the file");
			String fileName = scan.nextLine();
			Town town = new Town(fileName);
			System.out.println(town.toString());
			}

	}
}
