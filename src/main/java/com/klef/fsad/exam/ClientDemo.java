package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        Session s = new Configuration().configure()
                        .buildSessionFactory().openSession();

        s.beginTransaction();
        CustomerAccount c = new CustomerAccount("Gajanan","Savings",new Date(),"ACTIVE");
        s.save(c);
        s.getTransaction().commit();

        s.beginTransaction();
        CustomerAccount obj = s.get(CustomerAccount.class, c.getId());
        obj.setName("Updated");
        obj.setStatus("INACTIVE");
        s.update(obj);
        s.getTransaction().commit();

        s.close();
        
        System.out.println("Inserted & Updated Successfully!");
    }
}
