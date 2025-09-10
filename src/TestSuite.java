public class TestSuite {
    public static void main(String[] args) {
        testAdd();
        testAddNegativeInput();
    }

    private static void testAddNegativeInput()
    {
        //Arrange
        int noX = -10;
        int noY = 100;
        int expectedRes = 90;

        //Act
        int actualRes = Main.add(noX, noY);

        //Assert
        System.out.println("testAddNegativeInput result: " + (actualRes==expectedRes));
    }

    private static void testAdd()
    {
        //Arrange
        int noX = 10;
        int noY = 100;
        int expectedRes = 110;

        //Act
        int actualRes = Main.add(noX, noY);

        //Assert
        System.out.println("testAdd result: " + (actualRes==expectedRes));
    }
}
