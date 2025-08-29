package testngdemo;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class PriorityTestNG {
  @Test(priority = 'A')
  public void A () {
	  System.out.println("First Test");
  }
  @Test(priority = 'B')
  public void B() {
	  throw new SkipException("No Need To run");
	 // System.out.println("Second Test");
  }
  @Test(priority = 2)
  public void C() {
	  System.out.println("Third Test");
  }
  @Test
  public void D() {
	  System.out.println("Fourth Test");
  }
  @Test
  public void E() {
	  System.out.println("Fifth Test");
  }
}
