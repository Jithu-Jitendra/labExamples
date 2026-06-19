package com.labprojects;

public class Movie {

	static
	{
		int movieId = 51;
		System.out.println(movieId);
	}
	static String industryName = "Tollywood";
	int movieId;
	String movieName;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		industryName  = "Tollywood";
		Movie pushpa = new Movie();
		//pushpa.movieId = 101;
		pushpa.movieName = "Pushpa";
		System.out.println(pushpa.industryName+" "+
		pushpa.movieId+" "+pushpa.movieName);
		
		industryName  = "Bollywood";
		Movie rrr = new Movie();
		rrr.movieId = 102;
		rrr.movieName = "RRR";
		System.out.println(rrr.industryName+" "+
				rrr.movieId+" "+rrr.movieName);

	}

}
