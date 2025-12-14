package wiki.firebbs.util.logging;

import wiki.firebbs.util.GlobalApi;
import wiki.firebbs.util.GlobalConstant;
import wiki.firebbs.util.date.api;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import static wiki.firebbs.util.GlobalApi.println;

public class Init {
     private static int CheckLogFileCompleteness(){
         String time = api.getCurrentDateTimeString();
         String[] timeArray = time.split("/");
         String LogFileTimeOffset = timeArray[0] + timeArray[1] + timeArray[2];
         String TodayLogFileName = LogFileTimeOffset + ".log";
         if(GlobalApi.checkDirectoryExists("/log")){
             if(Files.exists(Path.of("/log/" + TodayLogFileName))){
                 return GlobalConstant.SUCCESS;
             }else {
                 return GlobalConstant.WARNING_LOG_INIT_FILE_NOT_EXIST;
             }
         }else {
             return GlobalConstant.WARNING_LOG_INIT_FAIL_DIRECTORY_NOT_EXIST;
         }
     }
     public static int InitLogFile(){
         try {
             String[] date = wiki.firebbs.util.date.api.getCurrentDateTimeString().split("/");
             String logFileName = date[0]+ date[1] + date[2] + ".log";
             File logFile = new File(logFileName);
             int value = CheckLogFileCompleteness();
             println(GlobalApi.FormatString(value));
             switch (value){
                 case GlobalConstant.SUCCESS:
                     return GlobalConstant.LOG_INIT_SUCCESS;
                 case GlobalConstant.WARNING_LOG_INIT_FAIL_DIRECTORY_NOT_EXIST:
                     if(new File("/log").exists()){
                         return GlobalConstant.ERROR_INCONSISTENT_RETURN;
                     }else{
                         if(GlobalApi.createDirectory("/log") == GlobalConstant.SUCCESS){
                             if(logFile.createNewFile()){
                                 return GlobalConstant.LOG_INIT_SUCCESS;
                             }else{
                                 return GlobalConstant.ERROR_FILE_CREATE_FAIL;
                             }
                         }
                     }
                     return GlobalConstant.LOG_INIT_SUCCESS;
                 case GlobalConstant.WARNING_LOG_INIT_FILE_NOT_EXIST:
                     if(logFile.exists()){
                         return GlobalConstant.ERROR_INCONSISTENT_RETURN;
                     }else{
                         if(logFile.createNewFile()){
                            return GlobalConstant.LOG_INIT_SUCCESS;
                         }else{
                             if(logFile.createNewFile()){
                                 return GlobalConstant.LOG_INIT_SUCCESS;
                             }else{
                                 return GlobalConstant.ERROR_FILE_CREATE_FAIL;
                             }
                         }
                     }
                 default:
                     return GlobalConstant.ERROR_UNKNOWN_ERROR;
             }
         } catch (Exception e) {
             e.printStackTrace();
             return GlobalConstant.ERROR_UNKNOWN_ERROR;
         }
     }
}
