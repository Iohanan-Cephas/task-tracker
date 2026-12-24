import java.io.File;
import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        
        File tasksPath = new File(System.getProperty("user.home")+"/task_cli/tasks.json");
        File tasksParentDir = tasksPath.getParentFile();
        
        if(!tasksParentDir.exists()) {
            tasksParentDir.mkdirs();
        }

        if (!tasksPath.exists()){
            tasksPath.createNewFile();
        }

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        String[] arr = input.split("\\s+");

        switch (arr[0]) {
            case "taskcli":
                switch (arr[1]) {
                    case "add":
                        String temp = String.join(" ", Arrays.copyOfRange(arr, 2, arr.length));

                        if(!temp.matches("\".*\"")) {
                            System.out.println("taskcli: invalid syntax");
                            break;
                        }

                        break;

                    default:
                        System.out.println("erro");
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
