public class Main {

    public static void main(String[] args) {

        Keyboard keyboard = new DellKeyBoard();

        Computer computer = new Computer(keyboard);

        computer.startTyping();
    }
} 
