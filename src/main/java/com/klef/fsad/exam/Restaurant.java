package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="restaurant")
public class Restaurant
{
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
 int id;

 String name;

@Temporal(TemporalType.DATE)
 Date date;

 String status;
 String location;
 double rating;

public int getId()
{
return id;
}

public void setId(int id)
{
this.id=id;
}

public String getName()
{
return name;
}

public void setName(String name)
{
this.name=name;
}

public Date getDate()
{
return date;
}

public void setDate(Date date)
{
this.date=date;
}

public String getStatus()
{
return status;
}

public void setStatus(String status)
{
this.status=status;
}

public String getLocation()
{
return location;
}

public void setLocation(String location)
{
this.location=location;
}

public double getRating()
{
return rating;
}

public void setRating(double rating)
{
this.rating=rating;
}
}