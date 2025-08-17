package controller;

public class indexController {

	public indexController() {
		super();
	}
	
	public void inverter(int[] v, int inicio, int fim) {
	    if (inicio >= fim) {
	        return; 
	    }

	    int temp = v[inicio];
	    v[inicio] = v[fim];
	    v[fim] = temp;

	    inverter(v, inicio + 1, fim - 1);
	}

}
