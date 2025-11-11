import java.util.HashMap;
import java.util.Map;

class BookNotAvailableException extends Exception
{
    public String getMessage()
    {
        return "Book Not Available";
    }
}

class InvalidReturnException extends Exception
{
    public String getMessage()
    {
        return "Invalid Return Code";
    }
}

abstract class LibraryItem
{
    String id;
    String title;
    boolean isAvailable;

    LibraryItem(String id, String title, boolean isAvailable)
    {
        this.id = id;
        this.title = title;
        this.isAvailable = isAvailable;
    }

    abstract void DisplayInfo();
}


class Book extends LibraryItem implements Borrowable
{
String author;
String borrowedby;

    Book(String id, String title, boolean isAvailable, String author)
    {
        super(id, title, isAvailable);
        this.author = author;
        this.borrowedby = null;
    }

    @Override
    public void borrowItem(String userID) {
        try
        {   if(isAvailable)
        {
            isAvailable = false;
            borrowedby = userID;
            System.out.println("Borrowed by " + userID +" book name: " +title);
        }
        else
        {
            throw new BookNotAvailableException();
        }
        }
        catch (BookNotAvailableException e)
        {
            System.out.println(e.getMessage());
        }

    }
    @Override
    public void returnItem(String userID)
    {
        try
        {
            if(!isAvailable && userID.equals(borrowedby))
            {
                isAvailable = true;
                borrowedby = null;
                System.out.println(" Returning " + userID +" book name: " +title);
            }
            else
            {
                throw new InvalidReturnException();
            }
        }catch (InvalidReturnException e)
        {
            System.out.println(e.getMessage());
        }

    }

    @Override
    void DisplayInfo()
    {
        System.out.println("Author " + author+ " BookId " + id + " Title " + title + " Available " + isAvailable );
    }
}


class Library
{
    Map<String, LibraryItem> items =  new HashMap<String, LibraryItem>();
    void addItem(LibraryItem item)
    {
        items.put(item.id, item);
        System.out.println("Added " + item.title);
    }

    LibraryItem findItem(String id)
    {
        return items.get(id);
    }
    void displayALlAvailable()
    {
        System.out.println("Available Books");
        for(LibraryItem item : items.values())
        {
            if(item.isAvailable)
            {
                item.DisplayInfo();
            }
        }
    }
}

public class LibraryDemo
{
    public static void main(String[] args)
    {
        Library library = new Library();
        Book b1 = new Book("101", "Java", true, "Pooja M");
        Book b2 = new Book("102", "Python", true, "Kusuma M");

        library.addItem(b1);
        library.addItem(b2);
        library.displayALlAvailable();
        library.displayALlAvailable();
        b1.borrowItem("101");
//        b2.borrowItem("102");
        library.displayALlAvailable();

    }
}
