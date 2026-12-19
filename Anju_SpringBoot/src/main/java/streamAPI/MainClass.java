package streamAPI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
//lambda, Stream
//Lambda:way to make anonymous instances of your functional interfaces
//functional interface:an interface which only contains one method
public class MainClass {
	
  public static void main(String[] args) {

//      Older way
//      Walkable obj = new WalkFast();
//      obj.walk(4);

//      Walkable obj = new Walkable() {
//          @Override
//          public int walk(int steps) {
//              return 0;
//          }
//      };

//      Walkable obj = (steps, isEnabled) -> {
//          System.out.println("Walking fast "+ steps +" steps.");
//          return 2*steps;
//      };
//
//      Walkable obj2 = (steps, isEnabled) -> 2*steps;
//
//      obj.walk(4, true);

      List<String> fruits = new ArrayList<>();
    		  //List.of("Banana", "Apple", "Kiwi", "Mango");
      fruits.add("Banana");
      fruits.add("Apple");
      fruits.add("Kiwi");
      fruits.add("Mango");
      

      Map<String, Integer> fruitsList = fruits
              .stream()
//              .map(fruit -> fruit.length())
              //here key is fruit and value is length
              .collect(Collectors.toMap(
                      fruit -> fruit,
                      String::length
                      //this is called method referencing instead of length->length
              ));

      System.out.println(fruitsList);

      Stream<String> stream = fruits.stream();
//stream:one for each loop 
      stream
              .filter(fruit -> fruit.length() < 6)
              .sorted()
 //map is used to convert one datatype to another
              .map(String::length)
              .map(fruitLength -> 2*fruitLength)
              .forEach(fruit -> System.out.println(fruit));



  }
}

interface Walkable {
  int walk(int steps, boolean isEnabled);
}


//class WalkFast implements Walkable{
//
//  @Override
//  public int walk(int steps) {
//      System.out.println("Walking fast "+ steps +" steps.");
//      return 2*steps;
//  }
//}