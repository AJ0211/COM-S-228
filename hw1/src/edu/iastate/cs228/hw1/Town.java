package edu.iastate.cs228.hw1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;


/**
 *  @author Andrew Johnson
 *
 */
public class Town {
	
	private int length, width;  //Row and col (first and second indices)
	public TownCell[][] grid;
	
	/**
	 * Constructor to be used when user wants to generate grid randomly, with the given seed.
	 * This constructor does not populate each cell of the grid (but should assign a 2D array to it).
	 * @param length
	 * @param width
	 */
	public Town(int length, int width) {
		this.length = length;
		this.width = width;
		grid = new TownCell[length][width];
	}
	
	/**
	 * Constructor to be used when user wants to populate grid based on a file.
	 * Please see that it simple throws FileNotFoundException exception instead of catching it.
	 * Ensure that you close any resources (like file or scanner) which is opened in this function.
	 * @param inputFileName
	 * @throws FileNotFoundException
	 */
	public Town(String inputFileName) throws FileNotFoundException {
		try {
			File file = new File(inputFileName);
			Scanner scan = new Scanner(file);	
			length = scan.nextInt();
			width = scan.nextInt();
			grid = new TownCell[length][width];
			for(int i = 0; i < length; i++) {
				for(int j = 0; j < width; j++) {
						String num = scan.next();
						if(num.equals("R"))
							grid[i][j] = new Reseller(this, i,j);
						if(num.equals("E"))
							grid[i][j] = new Empty(this, i,j);	
						if(num.equals("C"))
							grid[i][j] = new Casual(this, i,j);	
						if(num.equals("O"))
							grid[i][j] = new Outage(this, i,j);
						if(num.equals("S"))
							grid[i][j] = new Streamer(this, i,j);
					}
				}
				if(scan.hasNextLine()) {
					scan.nextLine();
				}
			
			scan.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * Returns width of the grid.
	 * @return
	 */
	public int getWidth() {
		return width;
	}
	
	/**
	 * Returns length of the grid.
	 * @return
	 */
	public int getLength() {
		return length;
	}

	/**
	 * Initialize the grid by randomly assigning cell with one of the following class object:
	 * Casual, Empty, Outage, Reseller OR Streamer
	 */
	public void randomInit(int seed) {
		Random rand = new Random(seed);
		int random;
		for(int i = 0; i < length; i++) {
			for(int j = 0; j < width; j++) {
				random = rand.nextInt(5);
				switch(random) {
				case 0:
					grid[i][j] = new Reseller(this, i,j);
					break;
				case 1:
					grid[i][j] = new Empty(this, i,j);	
					break;
				case 2:
					grid[i][j] = new Casual(this, i,j);	
					break;
				case 3:
					grid[i][j] = new Outage(this, i,j);
					break;
				case 4:
					grid[i][j] = new Streamer(this, i,j);
					break;
				}
			}
		}
	}
	
	public TownCell[][] getGrid() {
		return grid;
	}
	
	public TownCell getElement(int i , int j , TownCell[][] grid) {
		return grid[i][j];
	}
	
	public boolean isAdjacent(TownCell one, TownCell two) {
		if(Math.abs(one.row - two.row) <= 1 && Math.abs(one.col - two.col) <= 1)
			return true;
		return false;
	}
	
	/**
	 * Output the town grid. For each square, output the first letter of the cell type.
	 * Each letter should be separated either by a single space or a tab.
	 * And each row should be in a new line. There should not be any extra line between 
	 * the rows.
	 */
	@Override
	public String toString() {
		String s = "";
		for(int i = 0; i < length; i++) {
			for(int j = 0; j < width; j++) {
				if(grid[i][j].who() == State.CASUAL) {
					s += "C ";
				}
				else if(grid[i][j].who() == State.EMPTY) {
					s += "E ";
				}
				else if(grid[i][j].who() == State.OUTAGE) {
					s += "O ";
				}
				else if(grid[i][j].who() == State.RESELLER) {
					s += "R ";
				}
				else if(grid[i][j].who() == State.STREAMER) {
					s += "S ";
				}
			}
			s += "\n";
		}
		return s;
	}
}
