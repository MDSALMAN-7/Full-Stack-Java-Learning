package com.set.treesetPR;

import java.util.TreeSet;

class Player implements Comparable<Player>{
	String name;
	int jersyNo;
	public Player(String name, int jersyNo) {
		super();
		this.name = name;
		this.jersyNo = jersyNo;
	}
	@Override
	public int compareTo(Player p) {
		// TODO Auto-generated method stub
		return this.name.compareToIgnoreCase(p.name); // here we using 
	}
	
	
}

public class CaseInsensitivePlayerNames {
	public static void main(String[] args) {
		Player players1 = new Player("virat", 18);
		Player players2 = new Player("Dhoni", 7);
		Player players3 = new Player("Virat", 18);
		Player players4 = new Player("Rahit", 45);
		
		TreeSet<Player> players = new TreeSet<Player>();
		
		players.add(players1);
		players.add(players2);
		players.add(players3);
		players.add(players4);
		
		for (Player player : players) {
			System.out.println(player.name);
		}
	}
}
