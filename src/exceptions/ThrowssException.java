package exceptions;

import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLException;

public class ThrowssException
{
    static private void readFile() throws IOException, SQLException
    {
        FileReader fileReader = new FileReader("data.txt");
        fileReader.close();
    }

    public static void main(String[] args)
    {
        try
        {
            readFile();
        }
        catch (IOException | SQLException e)
        {
            throw new RuntimeException(e);
        }
    }
}
