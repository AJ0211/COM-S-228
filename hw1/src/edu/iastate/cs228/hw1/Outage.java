package edu.iastate.cs228.hw1;

public class Outage extends TownCell{

	public Outage(Town p, int r, int c) {
		super(p, r, c);
		// TODO Auto-generated constructor stub
	}

	@Override
	public State who() {
		// TODO Auto-generated method stub
		return State.OUTAGE;
	}

	@Override
	public TownCell next(Town tNew) {
		super.census(nCensus);
		return new Empty(plain, row, col);
	}

}
