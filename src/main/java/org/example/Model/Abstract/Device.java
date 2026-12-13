package org.example.Model.Abstract;

import org.example.Interface.IDevice;

public abstract class Device implements IDevice {
    private String  name;
    private int count;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public Device(String name, int count) {
        this.name = name;
        this.count = count;
    }
    public Device(String name) {
        this.name = name;
        this.count = 1;
    }
    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

}
