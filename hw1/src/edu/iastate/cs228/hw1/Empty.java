package edu.iastate.cs228.hw1;

public class Empty extends TownCell{

	public Empty(Town p, int r, int c) {
		super(p, r, c);
		// TODO Auto-generated constructor stub
	}

	@Override
	public State who() {
		// TODO Auto-generated method stub
		return State.EMPTY;
	}

	@Override
	public TownCell next(Town tNew) {
		super.census(nCensus);
		if(nCensus[EMPTY] + nCensus[OUTAGE] <= 1) {
			return new Reseller(plain, row, col);
		}
		else {
			return new Casual(plain, row, col);
		}
	}

}
