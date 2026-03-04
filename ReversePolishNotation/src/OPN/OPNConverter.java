package OPN;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;

import static OPN.PriorityTable.*;

public class OPNConverter {
    private final String wholeFile;
    private StringBuilder bigLine = new StringBuilder(500);
    private Deque<String> stack = new ArrayDeque<>();

    public OPNConverter(){
        try{
            wholeFile = Files.readString(Path.of(
                    "Out/MyFile_output"));
        }
        catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public void run(){
        String[] lineElements = wholeFile.split("\\s+");

        for(int i = 0; i < lineElements.length; i++){
            if(lineElements[i].charAt(0) == 'I' || lineElements[i].charAt(0) == 'C' || lineElements[i].charAt(0) == 'N') {
                bigLine.append(lineElements[i]).append(" ");
            }
            else if (lineElements[i].matches("W(14|15|16|17|22)") && lineElements[i + 1].equals("R10")){   // int[] or int[10]
                if (lineElements[i + 2].equals("R11")){
                    stack.push(lineElements[i] + "_Arr");
                }
                else {
                    bigLine.append(lineElements[i + 2]).append(" ").append(lineElements[i]).append("_Arr ");
                    i += 3;
                }
            }
            else if (lineElements[i].equals("W21")){            // new
                stack.push(lineElements[i]);
                bigLine.append("DefNew ");
            }
            else if (lineElements[i].equals("W9")){         // print : System -> .out.println
                i += 4;
                stack.push("Print");
                bigLine.append("DefPrint ");
            }
            else if (lineElements[i].equals("R3")){
                while (getPriority(lineElements[i]) >= getPriority(stack.peek())) bigLine.append(stack.pop()).append(" ");
                bigLine.append(lineElements[i]).append(" ");
            }
            else if (lineElements[i].equals("W12")){        // for
                stack.push("For");
                bigLine.append("DefFor ");
            }
            else if (lineElements[i].equals("W20")){        // while
                stack.push("While");
                bigLine.append("DefWhile ");
            }
            else if (lineElements[i].equals("W7")){         // class
                stack.push("Class");
                bigLine.append("DefClass ");
            }
            else if (lineElements[i].equals("W1")){         // Main: public -> static void main(String[] args)
                i += 9;
                bigLine.append("Main SF ");
                stack.push("FuncSt");
            }
            else if (lineElements[i].equals("W4")){         // function: static -> r_type
                bigLine.append("DefFunc ");
                stack.push("DefFunc");
                i++;
            }
            else if (lineElements[i].equals("W18")){        // if
                stack.push("IF");
            }
            else if (lineElements[i].equals("W19")){        // else
                while (!stack.peek().startsWith("IF")) bigLine.append(stack.pop()).append(" ");
                stack.pop();
                stack.push("IF M2");
                bigLine.append("M2 BP M1: ");
            }
            else if (lineElements[i].equals("R12")){        // {
                if (stack.peek().equals("IF")){                    // {.if
                    stack.pop();
                    stack.push("IF M1");
                    bigLine.append("M1 YPL ");
                }
                else if (stack.peek().equals("Class")) {            // {.class
                    bigLine.append(stack.pop()).append(" SC ");
                    stack.push("ClassSt");
                }
                else if (stack.peek().equals("DefFunc")){                       // {.function
                    bigLine.append("SF ");
                    stack.pop();
                    stack.push("FuncSt");
                }
                else if (stack.peek().equals("For")) {                      // {.for
                    bigLine.append(stack.pop()).append(" SFor ");
                    stack.push("ForSt");
                }
                else if (stack.peek().equals("While")){                     // {.while
                    bigLine.append(stack.pop()).append(" SWhile ");
                    stack.push("WhileSt");
                }
                stack.push(lineElements[i]);
            }
            else if (lineElements[i].equals("R13")){        // }
                while (!stack.peek().equals("R12")) bigLine.append(stack.pop()).append(" ");
                stack.pop();
                if (stack.peek().startsWith("IF")){
                    if (!((i + 1) <= lineElements.length && lineElements[i + 1].equals("W19"))){
                        String[] number = stack.pop().split(" ");
                        bigLine.append(number[1]).append(": ");
                    }
                }
                else if (stack.peek().equals("ClassSt")){             // }.class
                    bigLine.append("EC ");
                    stack.pop();
                }
                else if (stack.peek().equals("FuncSt")){            // }.function
                    bigLine.append("EF ");
                    stack.pop();
                }
                else if (stack.peek().equals("ForSt")){             // }.for
                    bigLine.append("EFor ");
                    stack.pop();
                }
                else if (stack.peek().equals("WhileSt")){             // }.while
                    bigLine.append("EWhile ");
                    stack.pop();
                }
            }
            else if (lineElements[i].equals("R4")){                     // (
                if (lineElements[i - 1].charAt(0) == 'I') stack.push("1 F");
                else stack.push(lineElements[i]);
            }
            else if (lineElements[i].equals("R5")){                    // )
                while (!(stack.peek().equals("R4") | stack.peek().endsWith("F"))) bigLine.append(stack.pop()).append(" ");
                if (stack.peek().endsWith("F")){
                    bigLine.append(stack.pop()).append(" ");
                } else stack.pop();
                if (stack.peek().equals("Print")) bigLine.append(stack.pop()).append(" ");  // ).print
            }
            else if (lineElements[i].equals("R10")) stack.push("2 AEM");  // [
            else if (lineElements[i].equals("R2")){                         // ,
                while (!(stack.peek().endsWith("AEM") | stack.peek().endsWith("F"))) bigLine.append(stack.pop()).append(" ");
                String[] number = stack.pop().split(" ");
                stack.push( Integer.parseInt(number[0]) + 1 + " " + number[1]);
            }
            else if (lineElements[i].equals("R11")){                         // ]
                while (!stack.peek().endsWith("AEM")) bigLine.append(stack.pop()).append(" ");
                bigLine.append(stack.pop()).append(" ");
            }
            else if (stack.isEmpty() || getPriority(lineElements[i]) < getPriority(stack.peek())){
                stack.push(lineElements[i]);
            }
            else if (getPriority(lineElements[i]) >= getPriority(stack.peek())){
                while (getPriority(lineElements[i]) >= getPriority(stack.peek())) bigLine.append(stack.pop()).append(" ");
                stack.push(lineElements[i]);
            }
        }
        writeFormattedOutput();
    }

    private void writeFormattedOutput() {
        String outputPath = "Out/MyFile_in_RPN";
        try {
            String[] words = bigLine.toString().trim().split("\\s+");
            StringBuilder formattedOutput = new StringBuilder();

            for (int i = 0; i < words.length; i++) {
                formattedOutput.append(words[i]);
                if ((i + 1) % 10 == 0 && i != words.length - 1) {
                    formattedOutput.append("\n");
                } else if (i != words.length - 1) {
                    formattedOutput.append(" ");
                }
            }

            Files.writeString(Path.of(outputPath), formattedOutput.toString());
            System.out.println("Файл успешно записан: " + outputPath);

        } catch (IOException e) {
            throw new RuntimeException("Ошибка при записи файла: " + outputPath, e);
        }
    }
}
