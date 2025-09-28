package scolarite;

public class Testpersonnel {

	public class TestPersonnel {

	    public static void main(String[] args) {
	        Personne p1   = new Personne("Othman", (byte)25);
	        Personnel pers1 = new Personnel("Ilyas", (byte)30, "Casa", 8500);
	        Enseignant ens1 = new Enseignant("Ayman", (byte)40, "Tanger", 13000, "Java");

	        Personne[] tab = { p1, pers1, ens1 };

	        for (Personne p : tab) {
	            System.out.println(p.toString());
	        }
	    }

}}
