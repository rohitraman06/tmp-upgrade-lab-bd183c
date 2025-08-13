package com.acme.legacy.common;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

public class DateUtils {
    public static String nowIsoBasic() {
        return DateTime.now().toString(DateTimeFormat.forPattern("yyyyMMddTHHmmss"));
    }
}
