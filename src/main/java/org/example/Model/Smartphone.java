package org.example.Model;

import org.example.Model.Abstract.Device;

public class Smartphone extends Device {
    private String name;
    private int count;

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public Smartphone(String name, int count) {
        super(name, count);
    }

    public Smartphone(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                "name='" + name + '\'' +
                ", count=" + count +
                '}';
    }
}
