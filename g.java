interface Logger {
    void send(String text);
}

class FileLog implements Logger {
    public void send(String text) { System.out.println("Сохранил в блокнот: " + text); }
}
class CloudLog implements Logger {
    public void send(String text) { System.out.println("Отправил в интернет: " + text); }
}

class App {
    Logger disk; //

    void log(String text) {
        disk.send(text);
    }
}


public class Main {
    public static void main(String[] args) {
        App myApp = new App();
        myApp.disk = new FileLog();
        myApp.log("Привет!"); //
        myApp.disk = new CloudLog();
        myApp.log("Как дела?"); //
    }
}