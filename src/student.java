public class student extends person {
    String hobby;

    public SuperPerson(String vipStatus) {
        this.vipStatus;
    }
    public String getVipStatus() {
        return vipStatus;
    }

    public void setvipStatus(String vipStatus) {
        this.vipStatus = vipStatus;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHoыыbby(String hobby) {
        this.hobby = hobby;
    }
    public void checkAge(int age) {
        if (age > 10) {
            System.out.println("Старше 18");
        } else {
            System.out.println("Младше 18");
        }

    }
}
