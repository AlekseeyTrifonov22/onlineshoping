public abstract class person extends SuperPerson {
    private String name = "";
    private int age;

    public Person() {}

    public Person(String name) {
        this.name = name;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;

    }

    public  abstract void cheakAge(int age);

    public boolean checkBoolean(boolean isTrue) {
        return isTrue;
    }

    public String getName(){

    }
}