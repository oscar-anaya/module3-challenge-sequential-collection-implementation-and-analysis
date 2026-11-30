public class ChallengeDemo {

    private final static SequentialCollection<TaskRecord> taskCollection = new ArraySequentialCollection<TaskRecord>();

    public static void main(String[] args){

        taskCollection.add(new TaskRecord("T-100", "Read the lesson",1));
        taskCollection.add(new TaskRecord("T-101", "Configure repository", 3));
        taskCollection.add(new TaskRecord("T-103", "Write project documentation", 2));
        taskCollection.add(new TaskRecord("T-104", "Upload to repository", 1));

        System.out.println("Initial task order:");
        printTasks();

        System.out.println("\nInserting one task at middle position:");
        taskCollection.add(2, new TaskRecord("T-102", "Create unit tests", 5));
        printTasks();

        System.out.println("\nReplacing Task T-103:");
        taskCollection.set(3, new TaskRecord("T-103", "Take a break", 5));
        printTasks();

        System.out.println("\nSearching for task T-101:");
        TaskRecord targetTask = new TaskRecord("T-101", "Configure repository", 3);
        int targetTaskIndex = taskCollection.indexOf(targetTask);
        if(targetTaskIndex == -1)
            System.out.println("Target task not found");
        else
            System.out.println("Target task found at index " + targetTaskIndex + "!");
        System.out.println("Index " + targetTaskIndex + ": " + taskCollection.get(targetTaskIndex).id() + " " +
            taskCollection.get(targetTaskIndex).title() + ".  Priority: " + taskCollection.get(targetTaskIndex).priority());

        System.out.println("\nRemoving task T-103.");
        taskCollection.remove(3);

        System.out.println("\nFinal collection in logical order:");
        printTasks();
        System.out.println("Final sequence size: " + taskCollection.size());

    }

    private static void printTasks(){

        for (int i = 0; i < taskCollection.size(); i++) {
            TaskRecord task = taskCollection.get(i);
            System.out.println("Index " + i + ": " + task.id() + " " + task.title() + ".  Priority: " + task.priority());
        }
    }
}
