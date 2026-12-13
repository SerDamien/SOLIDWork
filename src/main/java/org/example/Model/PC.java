package org.example.Model;

import org.example.Model.Abstract.Device;

public class PC extends Device {
    String cpu;
    int memory;
    String GPU;
    String name;
    int count;


    public String getCpu() {
        return cpu;
    }

    @Override
    public String toString() {
        return "PC{" +
                "cpu='" + cpu + '\'' +
                ", memory=" + memory +
                ", GPU='" + GPU + '\'' +
                ", name='" + name + '\'' +
                ", count=" + count +
                '}';
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public int getMemory() {
        return memory;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    public String getGPU() {
        return GPU;
    }

    public void setGPU(String GPU) {
        this.GPU = GPU;
    }

    public PC(String name, int count, String cpu, int memory, String GPU) {
        super(name, count);
        this.cpu = cpu;
        this.memory = memory;
        this.GPU = GPU;
    }

    public PC(String name, int count) {
        super(name, count);
    }

    public PC(String name) {
        super(name);
    }
}
