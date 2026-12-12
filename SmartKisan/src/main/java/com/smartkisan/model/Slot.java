package com.smartkisan.model;

import jakarta.persistence.*;
import java.time.*;

@Entity
@Table(name="slots",uniqueConstraints=@UniqueConstraint(columnNames={"centre_id","slot_date","start_time"}))
public class Slot {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="centre_id",nullable=false)
    private ProcurementCentre centre;
    @Column(name="slot_date",nullable=false) private LocalDate date;
    @Column(name="start_time",nullable=false) private LocalTime startTime;
    @Column(name="end_time",nullable=false) private LocalTime endTime;
    @Column(nullable=false) private int capacity;
    @Column(nullable=false) private int bookedCount=0;
    @Column(nullable=false) private boolean active=true;

    public Slot(){}
    public Slot(ProcurementCentre c,LocalDate d,LocalTime s,LocalTime e,int cap){
        centre=c;date=d;startTime=s;endTime=e;capacity=cap;
    }
    public Long getId(){return id;} public ProcurementCentre getCentre(){return centre;}
    public LocalDate getDate(){return date;} public LocalTime getStartTime(){return startTime;}
    public LocalTime getEndTime(){return endTime;} public int getCapacity(){return capacity;}
    public int getBookedCount(){return bookedCount;} public boolean isActive(){return active;}
    public int getRemainingCapacity(){return Math.max(0,capacity-bookedCount);}
    public void setId(Long v){id=v;} public void setCentre(ProcurementCentre v){centre=v;}
    public void setDate(LocalDate v){date=v;} public void setStartTime(LocalTime v){startTime=v;}
    public void setEndTime(LocalTime v){endTime=v;} public void setCapacity(int v){capacity=v;}
    public void setBookedCount(int v){bookedCount=v;} public void setActive(boolean v){active=v;}
}
