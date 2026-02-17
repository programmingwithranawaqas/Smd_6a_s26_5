package com.example.smd_6a_s26_5;

import android.app.Application;

import java.util.ArrayList;

public class MyApplication extends Application {
    public static ArrayList<Person> persons;

    @Override
    public void onCreate() {
        super.onCreate();
        persons = new ArrayList<>();
        persons.add(new Person("Jahangir", "03344313333", null));
        persons.add(new Person("Jahangir", "03344313333", null));
        persons.add(new Person("Jahangir", "03344313333", null));


    }
}
