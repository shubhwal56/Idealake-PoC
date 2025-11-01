package com.shubh.models.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Arraylist {

    public List<String> printList()
    {
        ArrayList<String> nameList = new ArrayList<>();
        nameList.add("Sumedh");
        nameList.add("Shrawani");
        nameList.add("Sagar");
        nameList.add("Shradha");

        for(String name: nameList)
            System.out.println(name);

        return nameList;
    }
    public static void main(String[] args) {

        Arraylist example = new Arraylist();
        example.printList();

        /* Check specific name exists in a List */

    }
}
