package co.istad.libraryManagementSystem;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

public class DisplayUtil {
    public static String MENU = """
            ===[ Library Management System ]===
             1. Book
             2. Member
             3. Borrowing and Returning book
             4. Show
             5. Exit
            """;

    public static void printMenu() {
        Table menuTable = new Table(2, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);

        menuTable.addCell("Library");
    }
}
