public abstract class person extends SuperPerson {
    private String name = "";
    //    private String surname;
//    private String secondName;
    private int age;

    public person(String vipStatus){
        super();

        this.name = name;
        this.age = age;
    }

    public person(String vipStatus, String name, int age) {
        super();
    }

//    public person(String name){
//        this.name = name;
//    }

//    public person(String name, int age) {
//        this.name = name;
//        this.secondName = secondName;
//        this.surname = "Agan";
//        this.age = age;
//    }

//    public String getName(){
//        return this.name;
//    }
//    public void setName(String name){
//        this.name = name;
//    }
//
//    public String getSecondName(){
//        return this.secondName;
//    }
//    public void setSecondName(String secondName){
//        this.secondName = secondName;
//    }
//
//    public String getSurname(){
//        return this.surname;
//    }
//    public void setSurname(String surname){
//        this.surname = surname;
//    }


//    public void checkAge(){}

    public abstract void checkAge(int age);

//    public boolean checkBoolean(boolean isTrue){
//        return isTrue;
//    }
}
