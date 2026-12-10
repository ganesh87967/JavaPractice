package basics;


import java.util.Arrays;

public class ZomibesKiller {

	public static void main(String[] args) {
		 String backpack[]= {"Shot-Gun","Scar-L","AK-47","M-249","AWM"};
		 String ItemsZombiesFear[]={"Water","Fire","Petrol","Tunnels","PondsPowder"};
		 System.out.println(backpack[4]+ "For zombie at long distance");
		 System.out.println(backpack[1]+","+backpack[2]+","+ backpack[3] + " for Medium distance Zombies");
		 System.out.println(backpack[0]+"for near distance zombies");
		 for(String Item:ItemsZombiesFear) {System.out.println("Items zombies Fear:"+Item);}
		 System.out.println(Arrays.toString(backpack));

	}

}
