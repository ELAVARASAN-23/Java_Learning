import java.util.*;

class Lists {
    public static void main(String[] args){
        ArrayList<Integer> val = new ArrayList<>();

        val.add(1);
        val.add(2);
        val.add(3);
        // val.add(new ArrayList<Integer>(Arrays.asList(3,4)));
        val.forEach( (n) -> { System.out.println(n); } );
        System.out.println("Array Size "+val.size());
        System.out.println("Array Get "+val.get(0));
        System.out.println("Get indexOf "+val.indexOf(3));
        System.out.println("Get lastIndexOf "+val.lastIndexOf(1));
        // val.clear();
        System.out.println("Array IsEmpy "+ val.isEmpty());

        // Get the iterator
    Iterator<Integer> it = val.iterator();
    
    // Loop through a collection
    while(it.hasNext()) {
      System.out.println("Iteration "+it.next());
    }

    val.removeIf( n -> n % 2 == 0 );
    System.out.println(val);
    val.replaceAll( n -> n + 1 );
    System.out.println(val);
    val.add(5);
    val.add(6);
    val.sort(null);
    System.out.println("sorted ascending"+val);
    val.sort( (a, b) -> { return -1 * a.compareTo(b); } );
    System.out.println("sorted descending "+val);

    
    }
}