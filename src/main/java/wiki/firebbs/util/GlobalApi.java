package wiki.firebbs.util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class GlobalApi {
    public static <T> int println(String info) {
        try {
            System.out.println(info);
            return GlobalConstant.SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return GlobalConstant.ERROR_UNKNOWN_ERROR;
        }
    }
    public static <T> String FormatString(T... args) {
        if (args.length == 1) {
            return args[0].toString();
        } else {
            return Arrays.toString(args);
        }
    }
    public static int createDirectory(String path) {
        try {
            Path logPath = Path.of(path);
            if (Files.exists(logPath)) {
                return GlobalConstant.WARNING_DIRECTORY_IS_EXIST;
            }
            Files.createDirectory(logPath);
            return GlobalConstant.SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return GlobalConstant.ERROR_DIRECTORY_CREATE_FAIL;
        }
    }
    public static boolean checkDirectoryExists(String path) {
        try {
            Path directoryPath = Path.of(path);
            return Files.exists(directoryPath) && Files.isDirectory(directoryPath);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
