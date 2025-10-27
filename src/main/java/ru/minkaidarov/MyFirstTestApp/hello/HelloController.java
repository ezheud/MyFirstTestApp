package ru.minkaidarov.MyFirstTestApp.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.HashMap;

@RestController
public class HelloController {

    private ArrayList<String> arrayList = new ArrayList<>();
    private HashMap<Integer, String> hashMap = new HashMap<>();
    private int mapCounter = 0;

    // Простейший GET метод
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    // 1. Метод для добавления элемента в ArrayList
    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam(value = "s") String s) {
        arrayList.add(s);
        return "Element '" + s + "' added to ArrayList. Total elements: " + arrayList.size();
    }

    // 2. Метод для показа всех элементов ArrayList
    @GetMapping("/show-array")
    public String showArrayList() {
        if (arrayList.isEmpty()) {
            return "ArrayList is empty";
        }
        return "ArrayList elements: " + String.join(", ", arrayList);
    }

    // 3. Метод для добавления элемента в HashMap
    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam(value = "s") String s) {
        hashMap.put(mapCounter, s);
        String result = "Element '" + s + "' added to HashMap with key: " + mapCounter;
        mapCounter++;
        return result;
    }

    // 4. Метод для показа всех элементов HashMap
    @GetMapping("/show-map")
    public String showHashMap() {
        if (hashMap.isEmpty()) {
            return "HashMap is empty";
        }
        return "HashMap elements: " + hashMap.toString();
    }

    // 5. Метод для показа размеров обеих коллекций
    @GetMapping("/show-all-length")
    public String showAllLength() {
        return String.format("ArrayList size: %d, HashMap size: %d",
                arrayList.size(), hashMap.size());
    }
}