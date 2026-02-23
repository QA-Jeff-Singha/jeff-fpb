package testng;

import org.testng.annotations.Test;

public class priority2 {
@Test(priority = -2)
public void m2() {
	System.out.println("-2");
}
@Test(priority = -1)
public void m1() {
	System.out.println("-1");
}
@Test(priority = 0)
public void m0() {
	System.out.println("0");
}

}
