package Generics;

import java.util.ArrayList;
import java.util.Arrays;

public class CustomArrayList<T> {
    private Object[] data;
    private int DEFAULT_SIZE = 10;
    private int size = 0;

    CustomArrayList() {
        data = new Object[DEFAULT_SIZE];
    }

    public void add(T num) {
        if (isfull()) resize();

        data[size++] = num;
    }

    private boolean isfull() {
        return size == data.length;
    }

    private void resize() {
        Object[] temp = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            temp[i] = data[i];
        }
        data = temp;
    }
    public T remove(){
        T removed=(T) (data[--size]);
        return removed;
    }

    @Override
    public String toString() {
        return "CustomGenArrayList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }
}
//✅ The correct mental model (step-by-step)
//1️⃣ Compile time (THIS is where generics matter)
//CustomArrayList<Integer> list = new CustomArrayList<>();
//
//
//At compile time:
//
//Compiler binds T = Integer
//
//Enforces rules:
//
//list.add("hello"); // ❌ compile-time error
//
//
//Inserts casts automatically:
//
//Integer x = (Integer) list.remove();
//
//
//🚨 All generic checking happens HERE
//
//2️⃣ Type erasure (still compile time)
//
//After checks:
//
//Compiler removes generics
//
//Rewrites code to raw types
//
//Conceptually:
//
//CustomArrayList list = new CustomArrayList();
//list.add(Integer.valueOf(9));
//Integer x = (Integer) list.remove();
//
//
//The .class file contains no <Integer>
//
//3️⃣ Runtime (no generics at all)
//
//At runtime:
//
//JVM sees only Object
//
//JVM does only the cast check
//
//No generic rules exist anymore
//
//Object obj = list.remove();
//Integer x = (Integer) obj; // runtime check
//
//
//If wrong type → 💥 ClassCastException
//
//🔑 The most important correction
//
//❌ “new rules by the compiler runs at runtime”
//✅ “the compiler already applied all rules before runtime”
//
//Runtime just executes.
//
//One-line perfect explanation (exam/interview ready 🔥)
//
//Generics are enforced at compile time where the compiler checks type safety and inserts casts; after type erasure, the JVM runs the resulting bytecode without any knowledge of generics.