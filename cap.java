public class cap {
    public static void main(String[] args) {
        StringBuffer sb= new StringBuffer("java");
      //   b.ensureCapacity(100);s
        System.out.println( sb.length());
        
        System.out.println( sb.capacity());
        

        sb.ensureCapacity(100);
       sb.append("programing");
       sb.trimToSize();

        System.out.println( sb.capacity());
        
    }
    
}
