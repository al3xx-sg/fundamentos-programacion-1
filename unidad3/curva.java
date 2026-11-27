public class curva{
	static int[] cal={55,68,72,90,61,98,45,77,83,59};

	static void mos(){
		for(int i=0;i<cal.length;i++){
			System.out.println("Alumno "+(i+1)+": "+cal[i]);
		}
	}

	static void cur(){
		for(int i=0;i<cal.length;i++){
			cal[i]+=5;
			if(cal[i]>100) cal[i]=100;
		}
	}

	static int con(){
		int ap=0;
		for(int i=0;i<cal.length;i++){
			if(cal[i]>=70) ap++;
		}
		return ap;
	}

	public static void main(String[] args){
		System.out.println("Calificaciones originales:");
		mos();
		cur();
		System.out.println("\nCalificaciones con curva:");
		mos();
		System.out.println("\nAprobados despues de la curva: "+con());
	}
}

