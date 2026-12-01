
public class invierte{
	static int[] num={5,12,7,20,33,8,15,27,40,3};

	static void mos(){
		for(int i=0;i<num.length;i++){
			System.out.print(num[i]+" ");
		}
		System.out.println();
	}

	static void inv(){
		int aux;
		for(int i=0;i<num.length/2;i++){
			aux=num[i];
			num[i]=num[num.length-1-i];
			num[num.length-1-i]=aux;
		}
	}

	static int bus(int[] a,int n){
		for(int i=0;i<a.length;i++){
			if(a[i]==n) return i+1;
		}
		return -1;
	}

	public static void main(String[] args){
		System.out.println("Arreglo original:");
		mos();
		inv();
		System.out.println("\nArreglo invertido:");
		mos();
		System.out.println("\nEl 20 esta en la posicion: "+bus(num,20));
		System.out.println("El 99 esta en la posicion: "+bus(num,99));
	}
}

