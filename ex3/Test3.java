package ex3;

public class Test3 {

    public static void main( String[] args ) {

 CircularQueue<String> myQueue;
 myQueue = new CircularQueue<String>( 7 );

 myQueue.enqueue( "A" );
 myQueue.enqueue( "B" );
 myQueue.enqueue( "C" );
 myQueue.enqueue( "D" );
 

 System.out.println( "My Queue is : " + myQueue );

 Iterator<String> i;
 i = myQueue.iterator();

 System.out.print( "My Queue is also : [" );
 while (i.hasNext()) {
     System.out.print( i.next() );
     if ( i.hasNext() ) {
       System.out.print( ", " );
     }
 }
 
 System.out.print("] " );
 System.out.println();

 
 myQueue.dequeue();
 myQueue.dequeue();
 myQueue.dequeue();

 myQueue.enqueue( "E" );
 myQueue.enqueue( "F" );
 myQueue.enqueue( "G" );
 

 System.out.println( "My Queue is now : " + myQueue );

 i = myQueue.iterator();

 System.out.print( "My Queue is now also: [" );
 while (i.hasNext()) {
     System.out.print( i.next() );
     if ( i.hasNext() ) {
       System.out.print( ", " );
     }
 }
 
 System.out.print("] " );
 System.out.println();

}
}

