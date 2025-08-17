package view;
import java.util.Arrays;

import controller.indexController;
public class index {

	public static void main(String[] args) {
		indexController index =  new indexController();
		int[] v1 = {1,2,3,4,5,6,7,8,9,10};
	    int[] v2 = {1,2,3,4,5,6,7,8,9,10,11};

	    System.out.println("Original v1: " + Arrays.toString(v1));
	    index.inverter(v1, 0, v1.length - 1);
	    System.out.println("Invertido v1: " + Arrays.toString(v1));
	    System.out.println("");
	    System.out.println("Original v2: " + Arrays.toString(v2));
	    index.inverter(v2, 0, v2.length - 1);
	    System.out.println("Invertido v2: " + Arrays.toString(v2));
	}

}
