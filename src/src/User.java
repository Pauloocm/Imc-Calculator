public class User {
    private String name;
    private double imc;

    public User(String name, double imc) {
        this.name = name;
        this.imc = imc;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    @Override
    public String toString() {
        return name.toUpperCase() + " " + String.format("%.2f", imc).replace(".", ",");
    }
}
