package edu.iastate.cs228.hw1;

public class Reseller extends TownCell{

	public Reseller(Town p, int r, int c) {
		super(p, r, c);
		// TODO Auto-generated constructor stub
	}

	@Override
	public State who() {
		// TODO Auto-generated method stub
		return State.RESELLER;
	}

	@Override
	public TownCell next(Town tNew) {
		super.census(nCensus);
		if(nCensus[CASUAL] <= 3 || nCensus[EMPTY] >= 3)
			return new Empty(plain, row, col);
		else if(nCensus[CASUAL] >= 5) {
			return new Streamer(plain, row,col);
		}
		return new Reseller(plain, row, col);
	}

}
