package service.netflix;

import java.util.ArrayList;
import model.netflix.Content;

public class CatalogService {

    private ArrayList<Content> catalog = new ArrayList<>();

    public void addContent(String type,String title,double rating){

        catalog.add(new Content(type,title,rating));
        System.out.println("✔ Content added successfully");
    }

    public ArrayList<Content> getCatalog(){
        return catalog;
    }

    public void showAvailableContent(){

        if(catalog.isEmpty()){
            System.out.println("No content available.");
            return;
        }

        System.out.println("\n====== AVAILABLE CONTENT ======");

        for(int i=0;i<catalog.size();i++){

            Content c = catalog.get(i);

            System.out.println((i+1)+". "+c.title+" ("+c.type+") ★ "+c.rating);
        }

        System.out.println("===============================\n");
    }
}