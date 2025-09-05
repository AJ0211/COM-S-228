package edu.iastate.cs228.hw1;

public class Streamer extends TownCell{

	public Streamer(Town p, int r, int c) {
		super(p, r, c);
		// TODO Auto-generated constructor stub
	}

	@Override
	public State who() {
		// TODO Auto-generated method stub
		return State.STREAMER;
	}

	@Override
	public TownCell next(Town tNew) {
		super.census(nCensus);
		//System.out.println("TEST 2 OUTAGE: " + nCensus[OUTAGE] + " empty: " + nCensus[EMPTY] );
		 if(nCensus[EMPTY] + nCensus[OUTAGE] <= 1) {
			return new Reseller(plain, row, col);
		}
		 else if(nCensus[RESELLER] > 0) {
			return new Outage(plain, row, col);
		}
		else if(nCensus[OUTAGE] > 0) {
			return new Empty(plain, row, col);
		}
		return new Streamer(plain, row, col);
	}

}
