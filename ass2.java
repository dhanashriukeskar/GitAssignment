import org.junit.*;

public class ass2 {

    @Test
    public void test1forAdd() {

        add_var add_var = new add_var();

        Assert.assertEquals(7, add_var.addnumbers(4, 3));
        Assert.assertEquals(-7, add_var.addnumbers(-4, -3));
        Assert.assertEquals(201, add_var.addnumbers(201, 0));
    }
}