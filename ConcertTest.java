
import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * A JUnit test case class.
 * Every method starting with the word "test" will be called when running
 * the test with JUnit.
 */
public class ConcertTest
{
    public static final double EPSILON = 0.01;
    private String expected;
    private String band;
    void setBand(String expected){
         band = expected;
    }
    String getBand(){
        return band;
    }
    /**
     * Test setBand and getBand methods
     */
    @Test
    public void testGetSetBand()
    {
        ConcertTest concert = new ConcertTest();
        String actual;
        String expected = "The Beatles";

        // set the band name
        concert.setBand(expected);

        // get the band name
        actual = concert.getBand();

        // should be the same
        assertEquals(expected, actual);
    }

    /**
     * Test setNumSeats and getNumSeats methods
     */
    private int NumSeats;
    void setNumSeats(int expected){
NumSeats = expected;
    }
    public int getNumSeats(){
        return NumSeats;
    }
    @Test
    public void testGetSetNumSeats()
    {
        ConcertTest concert = new ConcertTest();
        int actual;
        int expected = 1200;

        // set the number of seats
        concert.setNumSeats(expected);

        // get the number of seats
        actual = concert.getNumSeats();

        // should be the same
        assertEquals(expected, actual);
    }

    /**
     * Test setTicketPrice and getTicketPrice methods
     */
private double ticketprice;
void setTicketPrice(double expected){
ticketprice = expected;
}
double getTicketPrice(){
    return ticketprice;
}
    @Test
    public void testGetSetTicketPrice()
    {
        ConcertTest concert = new ConcertTest();
        double actual;
        double expected = 18.50;

        // set the ticket price
        concert.setTicketPrice(expected);

        // get the ticket price
        actual = concert.getTicketPrice();

        // should be the same
        assertEquals(expected, actual, EPSILON);
    }

    /**
     * Test getTicketsSold and getTicketLeft- enough tickets left to sell
     */
    private int capacity;
    private double ticketPrice;
    private int numTosell;
    private int amountToSell;
    private int actualsold;
    private int expectedSold;
    private int actualLeft;
    private int expectedLeft;
    


private double totalSales;   // running total of money from sales

void sellTickets(int numToSell){
    if (numToSell <= NumSeats - amountToSell) {
        amountToSell += numToSell;
        totalSales += numToSell * ticketprice;   // price at the time of this sale
    }
}
int getTicketsSold(){
    return amountToSell;
}
int getTicketsLeft(){
    return NumSeats - amountToSell;
}
    @Test
    public void testGetTicketsSoldLeft1()
    {
        ConcertTest concert = new ConcertTest();
        double ticketPrice = 24.50;
        int capacity = 500;
        int numToSell = 4;
        int actualSold;
        int expectedSold = numToSell;
        int actualLeft;
        int expectedLeft = capacity - numToSell;

        // set the ticket price
        concert.setTicketPrice(ticketPrice);

        // set the seating capacity
        concert.setNumSeats(capacity);

        // sell some tickets
        concert.sellTickets(numToSell);

        // get the number of tickets sold
        actualSold = concert.getTicketsSold();

        // should sell the tickets
        assertEquals(expectedSold, actualSold);

        // get number of tickets left
        actualLeft = concert.getTicketsLeft();

        // should have numToSell less
        assertEquals(expectedLeft, actualLeft);
    }

    
    @Test
    public void testGetTicketsSoldLeft2()
    {
        ConcertTest concert = new ConcertTest();
        double ticketPrice = 24.50;
        int capacity = 300;
        int numToSell = capacity + 1;
        int actualSold;
        int expectedSold = 0;
        int actualLeft;
        int expectedLeft = capacity;

        // set the ticket price
        concert.setTicketPrice(ticketPrice);

        // set the seating capacity
        concert.setNumSeats(capacity);

        // sell some tickets
        concert.sellTickets(numToSell);

        // get the number of tickets sold
        actualSold = concert.getTicketsSold();

        // should sell the tickets
        assertEquals(expectedSold, actualSold);

        // get number of tickets left
        actualLeft = concert.getTicketsLeft();

        // should have numToSell less
        assertEquals(expectedLeft, actualLeft);
    }

    /**
     * Test getTotalSales - one sale
     */
        /*
            we done with up 
        */
    double getTotalSales(){
        return totalSales;
    }
    
    @Test
    public void testGetTotalSales1()
    {
        ConcertTest concert = new ConcertTest();
        int capacity = 500;
        double ticketPrice = 24.50;
        int numToSell = 4;
        double actualSales;
        double expectedSales = numToSell * ticketPrice;

        // set the seating capacity
        concert.setNumSeats(capacity);

        // set the ticket price
        concert.setTicketPrice(ticketPrice);

        // sell some tickets
        concert.sellTickets(numToSell);

        // get the total sales
        actualSales = concert.getTotalSales();

        // should be the same
        assertEquals(expectedSales, actualSales, EPSILON);
    }

    /**
     * Test getTotalSales - multiple sales, different ticket prices
     */
    
    @Test
    public void testGetTotalSales2()
    {
        ConcertTest concert = new ConcertTest();
        int capacity = 500;
        double ticketPrice = 24.50;
        int numToSell = 4;
        double actualSales;
        double expectedSales = numToSell * ticketPrice;

        // set the seating capacity
        concert.setNumSeats(capacity);

        // set the ticket price
        concert.setTicketPrice(ticketPrice);

        // sell some tickets
        concert.sellTickets(numToSell);

        ticketPrice = 18.50;
        numToSell = 2;
        expectedSales += numToSell * ticketPrice;

        concert.setTicketPrice(ticketPrice);
        concert.sellTickets(numToSell);

        // get the total sales
        actualSales = concert.getTotalSales();

        // should be the same
        assertEquals(expectedSales, actualSales, EPSILON);
    }
}
