package org.tnsif.cg.c2tc.oops;
class PUBGPlayer
{
	int playerID;
	String playerName;
	String playerType;
	int health;
	
	
	
	PUBGPlayer(int playerID,String playerName,String playerType,int health)
	{
		this.playerID=playerID;
		this.playerName=playerName;
		this.playerType=playerType;
		this.health=health;
	}
	void displayPlayer()
	{
		System.out.println("playerID:" +playerID);
		System.out.println("playerName:" +playerName);
		System.out.println("playerType:" +playerType);
		System.out.println("health:" +health);
		System.out.println("-------");
	}
}
public class ConstructorDemo {
public static void main(String[]args) {
	PUBGPlayer pg1=new PUBGPlayer(12,"Hema","Army",100);
	System.out.println("Registered Player");
	
	pg1.displayPlayer();
	
}
}
