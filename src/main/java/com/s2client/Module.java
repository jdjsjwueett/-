package com.s2client;
public abstract class Module {
    public final String name;
    public boolean enabled = false;
    protected Module(String name) { this.name = name; }
    public void toggle() { enabled = !enabled; }
    public void onTick() {}
}
