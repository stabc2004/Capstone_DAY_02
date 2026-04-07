
import java.util.Stack;

public class SIT_201 {
    public static void main(String[] args)
    {
        Stack<Integer> stack = new Stack();

        //Console
        //Input : 34 3 31 98 92 23
        //Output : 98 92 34 31 23 3
        stack.push(34);
        stack.push(3);
        stack.push(31);
        stack.push(98);
        stack.push(92);
        stack.push(23);

        System.out.println("Input: "+stack);
        sort(stack);
        System.out.println("Output: "+stack);

    }
    static void sort(Stack<Integer> stack)
    {

        Stack<Integer> tempStack = new Stack();
        //loop run until the original stack becomes empty
        while (!stack.isEmpty()) {
            //pop the top element from the original stack and store it in the
            //variable temp

            int temp=stack.pop();

            //While temp stack is not empty and the top element of temp stack
            //is greater than temp, move back to the original stack

            while(!tempStack.isEmpty() && tempStack.peek()>temp)
            {
                stack.push(tempStack.pop());
            }
            tempStack.push(temp);

        }

        while(!tempStack.isEmpty()){
            stack.push(tempStack.pop());
        }

    }
}
