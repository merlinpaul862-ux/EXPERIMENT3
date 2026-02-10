class Car

{

String brand="BMW";

String color="Purple";

String speed="Thousand";

public void braking()

{

System.out.println("Working of Braking");

}

public void accelerating()

{

System.out.println("Working of Color");

}

public void honking()

{

System.out.println("Working of Honking");

}


}

class main

{

public static void main(String[]args)

{

Car BMW= new Car();

System.out.println("The brand of car is " + BMW.brand);

BMW.braking();

System.out.println("The color of car is " + BMW.color);

BMW.accelerating();

System.out.println("The speed of car is " + BMW.speed);

BMW.honking();

}

}