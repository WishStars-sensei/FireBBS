package wiki.firebbs;


import wiki.firebbs.util.GlobalConstant;

import static wiki.firebbs.util.GlobalApi.FormatString;
import static wiki.firebbs.util.GlobalApi.println;

public class Initing {
    public static int INIT(){
        if(wiki.firebbs.util.logging.Init.InitLogFile() != GlobalConstant.LOG_INIT_SUCCESS){
            return GlobalConstant.ERROR_UNKNOWN_ERROR;
        } else {
            println(FormatString("Log init success"));
            return GlobalConstant.SUCCESS;
        }
    }
}
