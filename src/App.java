import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        
        File taskPath = new File(System.getProperty("user.home")+"/task_cli/tasks.json");
        File taskParentDir = taskPath.getParentFile();
        
        if(!taskParentDir.exists()) {
            taskParentDir.mkdirs();
        }

        if (!taskPath.exists()){
            taskPath.createNewFile();
        }

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        String[] arr = input.split("\\s+");

        switch (arr[0]) {
            case "taskcli":
                switch (arr[1]) {
                    case "add":

                        break;

                    default:
                        break;
                }
                break;

            default:
                System.out.println(arr[0] + ": command not found");
                break;
        }

        scanner.close();
    }
}
