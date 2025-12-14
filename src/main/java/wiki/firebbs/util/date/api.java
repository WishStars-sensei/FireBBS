package wiki.firebbs.util.date;

import java.text.SimpleDateFormat;
import java.util.Date;

public class api {
    public static String getCurrentDateTimeString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd/HH/mm/ss");
        return sdf.format(new Date());
    }
}
