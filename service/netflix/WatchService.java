package service.netflix;

import java.util.Stack;
import java.util.HashMap;
import model.netflix.Content;

public class WatchService {

    private Stack<Content> history = new Stack<>();

    // Track watch percentage
    private HashMap<String,Integer> progress = new HashMap<>();

    public void watch(Content c){

        history.push(c);

        // start with 10% watched
        progress.put(c.title,10);

        System.out.println("🎬 Now Watching: "+c.title);
    }

    // Update progress internally
    public void updateProgress(String title,int percent){

        progress.put(title,percent);
    }

    // Get progress
    public int getProgress(String title){

        return progress.getOrDefault(title,0);
    }

    public void showRecentlyWatched(){

        if(history.isEmpty()){
            System.out.println("No watch history.");
            return;
        }

        System.out.println("\n===== RECENTLY WATCHED =====");

        Stack<Content> temp = (Stack<Content>) history.clone();

        while(!temp.isEmpty()){
            Content c = temp.pop();

            int p = progress.getOrDefault(c.title,0);

            System.out.println(c.title+" ("+p+"% watched)");
        }

        System.out.println("============================\n");
    }
}