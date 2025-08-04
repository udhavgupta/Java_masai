public class Address {
    private String city;
    private String state;
    private int pip;

    public Address() {}

    public Address(String city, String state, int pip) {
        this.city = city;
        this.state = state;
        this.pip = pip;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getPip() {
        return pip;
    }

    public void setPip(int pip) {
        this.pip = pip;
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", pip=" + pip +
                '}';
    }
}
