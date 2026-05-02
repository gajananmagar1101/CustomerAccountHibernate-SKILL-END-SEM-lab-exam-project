package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
public class CustomerAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name, description, status;

    @Temporal(TemporalType.DATE)
    private Date date;

    public CustomerAccount() {}

    public CustomerAccount(String n, String d, Date dt, String s) {
        name=n; description=d; date=dt; status=s;
    }

    public int getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setStatus(String status) { this.status = status; }
}
