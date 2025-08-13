package com.acme.legacy.profile;

public class Profile {
    public String id;
    public String name;
    public Profile() {}
    public Profile(String id, String name) { this.id = id; this.name = name; }
    public String toString() { return id + ":" + name; }
}
