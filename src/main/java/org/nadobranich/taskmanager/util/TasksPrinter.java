package org.nadobranich.taskmanager.util;

import org.nadobranich.taskmanager.domain.Task;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class TasksPrinter {

    private static final int COLUMN_WIDTH = 40;
    private static final int ELLIPSIS_LENGTH = 3;

    public static <E extends Enum>
    void printByKeys(Map<E, List<Task>> groupedTasks){
        int columnAmount = groupedTasks.size();

        //adding columnAmount + 1 here to count all the "|"s
        int tableWidth = COLUMN_WIDTH * columnAmount + columnAmount + 1;
        printLine(tableWidth);
        System.out.println();
        groupedTasks
                .keySet()
                .stream()
                .sorted()
                .forEach(key->{
            System.out.print("|");
            System.out.print(key);
            fillBlank(COLUMN_WIDTH - key.toString().length());

        });
        System.out.print("|");
        printLine(tableWidth);
        int iterations = groupedTasks.values().stream().map(List::size).max(Comparator.naturalOrder()).orElse(0);
        for(int i = 0; i < iterations; i++){
            System.out.println();
            System.out.print("|");
            final int index = i;
            groupedTasks
                    .keySet()
                    .stream()
                    .sorted()
                    .forEach(key -> {

                Task taskToPrint = index < groupedTasks.get(key).size() ? groupedTasks.get(key).get(index) : null;
                if(taskToPrint != null){
                    String display = taskToPrint.getId() + ": " + taskToPrint.getTitle();

                    // truncating if necessary
                    String titleToPrint = display.length() <= COLUMN_WIDTH ?
                            display :
                            display.substring(0, COLUMN_WIDTH - ELLIPSIS_LENGTH) + "...";
                    System.out.print(titleToPrint);

                    fillBlank(COLUMN_WIDTH-titleToPrint.length());

                    System.out.print("|");
                } else {
                    fillBlank(COLUMN_WIDTH);
                    System.out.print("|");
                }
            });
        }
        printLine(tableWidth);
    }

    private static void printLine(int width) {
        System.out.println();
        for (int i = 0; i < width; i++) System.out.print("-");
    }

    private static void fillBlank(int length){
        for(int i = 0; i < length; i++) System.out.print(" ");
    }

}
