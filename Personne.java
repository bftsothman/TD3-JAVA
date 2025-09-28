package scolarite;

public class Personne {
public String nom;
public byte age;
public Personne() {
	this.nom="";
	this.age=0;
	
}
public Personne(String nom,byte age) {
	this.nom=nom;
	this.age=age;
	
}
public Personne(Personnel p) {
	this.nom=p.nom;
	this.age=p.age;
}
public void setPersonne(String nom, byte age) {
	this.nom=nom;
	this.age=age;
}
public String getNom() {
	return nom;
}
public byte getAge() {
	return age;
		
}
public String toString() {
	return "Nom;"+nom+"Age"+age;
}
}
