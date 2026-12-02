import java.io.*;
import javax.sql.rowset.*;

// WebRowSet = CachedRowSet that can be saved as XML (e.g. to send to another program)
public class WebRowSetDemo {
    public static void main(String[] args) throws Exception {
        try (WebRowSet wrs = RowSetProvider.newFactory().createWebRowSet()) {
            wrs.setUrl(DB.URL);  wrs.setUsername(DB.USER);  wrs.setPassword(DB.PASS);
            wrs.setCommand("SELECT id, name FROM student WHERE marks >= 90");
            wrs.execute();
            try (FileWriter fw = new FileWriter("toppers.xml")) {
                wrs.writeXml(fw);                       // whole rowset -> XML file
            }
        }
        // print only the <data> part of the file
        boolean data = false;
        try (BufferedReader br = new BufferedReader(new FileReader("toppers.xml"))) {
            for (String line; (line = br.readLine()) != null; ) {
                if (line.contains("<data>")) data = true;
                if (data) System.out.println(line);
            }
        }
    }
}
