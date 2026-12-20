public class Calculator{
  public static int add(int a, int b){
    return a+b;
  }
  public static int sub(int a, int b){
    return a-b; 
  }
  public static int mul(int a, int b){ 
    return a*b;
  }
  public static void testAdd(){
    assert add(20,20)==40 : "fail";
    System.out.println("pass"); 
  }
   public static void testSub(){
    assert sub(11,5)==6 : "fail";
    System.out.println("pass");
  }
   public static void testMul(){
    assert mul(20,20)==400 : "fail";
    System.out.println("pass");
  }
  public static void main(String[] args){
    System.out.println("calculation");
    System.out.println("sum: "+add(20,20));
    System.out.println("sub: "+add(10,5));
    System.out.println("mul: "+add(20,20));
    testAdd();
    testSub();
    testMul();
  }
}
