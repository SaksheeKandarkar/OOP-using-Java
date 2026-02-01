class PersonArrDemo{
public static void main(String[] args)
{
   Person[] parr= new Person[5];
    parr[0]= new Person();
    parr[1]= new Person(12,"Sita",879786765564l);
    parr[2]= new Person(13,"Geeta",76765765767l);
    parr[3]= new Person(14,"Renu",76775654543l);
    parr[4]= new Person(15,"Vishkha",5343676809l);

  for(int i=0;i<parr.length;i++)
       parr[i].display();
  System.out.println("\n----------------------------------\n");

   for(Person p:parr)
       p.display();


    
}
}

