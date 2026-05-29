package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class mainclass {

	public static void main(String[] args) {
    EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
    EntityManager em=emf.createEntityManager();
    EntityTransaction et=em.getTransaction();
    
    person ps1=new person();
     ps1.setP_id(101);
     ps1.setP_name("Adhi");
     ps1.setPh_no(23456789);
     
     person ps2=new person();
     ps2.setP_id(102);
     ps2.setP_name("Abhay");
     ps2.setPh_no(23456789);
     
     pancard pc1=new pancard();
     pc1.setPan_no("FHGSLAHSLJSGK");
     
     pancard pc2=new pancard();
     pc2.setPan_no("JDJFSDL");
     
     ps1.setP1(pc1);
     ps2.setP1(pc2);
     
     et.begin();
     em.persist(ps1);
     em.persist(ps2);
     em.persist(pc1);
     em.persist(pc2);
     et.commit();
     System.out.println("one to one mapped successfully");
     
     
	}

}
