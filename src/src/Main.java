
void main() {
    String line = "";
    String splitBy = ";";
    List<User> users = new ArrayList<>();
    String fileName = "PauloSergioCostaDosSantos.txt";

    try (BufferedReader br = new BufferedReader(new FileReader("data/DATASET.CSV"))) {

        while ((line = br.readLine()) != null)  {
            String[] data = line.split(splitBy);

            if(Arrays.stream(data).anyMatch( d -> d.contains("Primeiro Nome")) || data.length <= 2) continue;

            double weight = Double.parseDouble(data[2].replace(",", "."));
            double height = Double.parseDouble(data[3].trim().replace(",", "."));

            users.add(new User(data[0].trim() + " " + data[1].trim(), CalculateImc(weight, height)));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
        for (User user : users) {
            bw.write(user.toString());
            bw.newLine();
        }
        System.out.println("Arquivo gravado com sucesso!");
    } catch (IOException e) {
        e.printStackTrace();
    }
}

double CalculateImc(double weight, double height) {
    return weight / (height * 2);
}
