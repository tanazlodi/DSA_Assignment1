import java.io.File;
import java.io.IOException;
import java.util.*;
import java.io.FileWriter;
import java.io.FileReader;



public class BrowserNavigation {
    private BrowserStack<String> backStack;
    private BrowserStack<String> forwardStack;
    private BrowserQueue<String> historyQueue;
    private String currentPage;

    public BrowserNavigation(){
        backStack = new BrowserStack<>(); //back pages
        forwardStack = new BrowserStack<>(); //front pages
        historyQueue = new BrowserQueue<>(); //history
        currentPage = null; //current page
    }

    public String visitWebsite(String url){
        if(currentPage != null)
            backStack.push(currentPage);

        historyQueue.enqueue(url);
        forwardStack.clear();
        currentPage = url;

        return ("Now at " + url);
    }

    public String goBack(){
        if(backStack.isEmpty())
            throw new EmptyStackException();

        forwardStack.push(currentPage);
        currentPage = backStack.pop();

        return ("Now at " + currentPage);
    }

    public String goForward(){
        if(forwardStack.isEmpty())
            throw new EmptyStackException();

        backStack.push(currentPage);
        currentPage = forwardStack.pop();

        return ("Now at " + currentPage);
    }

    public String showHistory() {
        if (historyQueue.isEmpty()) {
            return ("No browsing history available");
        }

        String history = "";
        Iterator<String> iterator = historyQueue.iterator();

        while (iterator.hasNext()) {
            history += iterator.next() + "\n";
        }

        return history;
    }

    public String clearHistory(){
        historyQueue.clear();
        backStack.clear();
        forwardStack.clear();
        currentPage = null;

        return ("Browsing history cleared");
    }

        public String closeBrowser() {

            try (FileWriter writer = new FileWriter("session_data.txt")) {

                //save current page
                writer.write("current_page:\n");
                if (currentPage == null) {
                    writer.write("null\n\n");
                } else {
                    writer.write(currentPage + "\n\n");
                }

                //save back stack
                writer.write("back_stack:\n");
                StackIterator<String> backIterator = new StackIterator<>(backStack);
                while (backIterator.hasNext()) {
                    writer.write(backIterator.next() + "\n");
                }
                writer.write("\n");

                //save forward stack
                writer.write("forward_stack:\n");
                StackIterator<String> forwardIterator = new StackIterator<>(forwardStack);
                while (forwardIterator.hasNext()) {
                    writer.write(forwardIterator.next() + "\n");
                }
                writer.write("\n");

                //save history queue
                writer.write("history_queue:\n");
                Iterator<String> historyIterator = historyQueue.iterator();
                while (historyIterator.hasNext()) {
                    writer.write(historyIterator.next() + "\n");
                }

            } catch (IOException e) {
                e.printStackTrace();
                return "Error saving session.";
            }

            return "Browser session saved.";
        }

        public String restoreLastSession(){
            File file = new File("session_data.txt");
            if(!file.exists()){
                return ("No previous session found");
            }

            try(FileReader reader = new FileReader(file)){
                backStack.clear();
                forwardStack.clear();
                historyQueue.clear();
                currentPage = null;

                StringBuilder lineBuilder = new StringBuilder();
                String section = "";

                BrowserStack<String> tempBack = new BrowserStack<>();
                BrowserStack<String> tempForward = new BrowserStack<>();

                int character;

                while((character = reader.read()) != -1){
                    char c = (char) character;

                    if(c=='\n') {
                        String line = lineBuilder.toString().trim();
                        lineBuilder.setLength(0);

                        if (line.equals("current_page:")) {
                            section = "current";
                            continue;
                        }

                        if (line.equals("back_stack:")) {
                            section = "back";
                            continue;
                        }

                        if (line.equals("forward_stack:")) {
                            section = "forward";
                            continue;
                        }

                        if (line.equals("history_queue:")) {
                            section = "history";
                            continue;
                        }
                        if (line.isEmpty()) {
                            continue;
                        }

                        switch (section) {
                            case "current":
                                if (!line.equals("null")) {
                                    currentPage = line;
                                }
                                break;
                            case "back":
                                tempBack.push(line);
                                break;

                            case "forward":
                                tempForward.push(line);
                                break;

                            case "history":
                                historyQueue.enqueue(line);
                                break;
                        }

                    }else{
                        lineBuilder.append(c);
                    }
                }

                while(!tempBack.isEmpty()){
                    backStack.push(tempBack.pop());
                }

                while(!tempForward.isEmpty()){
                    forwardStack.push(tempForward.pop());
                }
            }catch(IOException e){
                e.printStackTrace();
                return ("Error restoring session");
            }

            return ("Previous session restored");
        }
}
