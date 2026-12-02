
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class revendedora {

    private List<carro> Carro;
    public revendedora(){
       Carro= new ArrayList<>();

    }

    public void adicionarCarro(carro  c){
        if (c == null){
            throw new IllegalArgumentException("Carro invalido!");
        }
        Carro.add(c);
    }
    public carro Carromaiscaro (String Placa){
        carro maisCaro = null;
        for(carro c ; Carro){
            if (c.getPlaca().equalsIgnoreCase(Placa) && (maisCaro == null || c.getPreco() > maisCaro.getPreco())){
                maisCaro= c;
            }
        }
        return maisCaro;
    }



public List<carro> Carro ( double precoInicial , double precoFinal , String Marca){
            if (precoInicial > precoFinal){
                throw new IllegalArgumentException("Preço invalido!");

            }
            List<carro> resultado = new ArrayList<>();
            for (carro c : Carro )
                if (c.getMarca().equalsIgnoreCase(Marca).equalsIgnoreCase(Marca) && c.getPreco()>= precoInicial &&c.getPreco()<= precoFinal){
                    resultado.add(c);
                }
            return resultado;
        }
        }
    public class carro {


        private String Marca;
        private String Modelo;
        private String Placa;
        private int Ano;
        private Double Preco;
        private LocalDate Data_Aquisicao;

        public carro(String Marca , String Modelo, String Placa, int Ano, Double Preco, LocalDate Data_Aquisicao){
            setAno(Ano);
            setMarca(Marca);
            setModelo(Modelo);
            setPlaca(Placa);
            setPreco(Preco);
            setData_Aquisicao(Data_Aquisicao);
        }

        public String getMarca() {
            return Marca;
        }

        public void setMarca(String marca) {
            Marca = marca;
        }

        public String getPlaca() {
            return Placa;
        }

        public void setPlaca(String placa) {
            if (Placa == null || Placa.isBlank()) {
                throw new IllegalArgumentException("Placa inválida!");
            }
            this.Placa = placa;
        }

        public int getAno() {
            return Ano;
        }

        public void setAno(int ano) {

            Ano = ano;
        }

        public Double getPreco() {
           return Preco;
        }

        public void setPreco(Double preco) {
            if(preco<=0){
                 throw new IllegalArgumentException("Preço informado inválido!");
            }
               this.Preco = preco;
        }

        public LocalDate getData_Aquisicao() {
            return Data_Aquisicao;
        }

        public void setData_Aquisicao(LocalDate data_Aquisicao) {
            if(Data_Aquisicao == null || Data_Aquisicao.isAfter(LocalDate.now())){
                throw new IllegalArgumentException("Data de aquisição inválida!");

            }
            this.Data_Aquisicao = Data_Aquisicao;
        }

        public String getModelo() {
            if(Modelo == null || Modelo.isBlank()){
                throw new IllegalArgumentException("modelo invalido!");

            }
            this.Modelo = Modelo;
        }

        public void setModelo(String Modelo) {
            Modelo = Modelo;
        }

        public String toString(){
            return "Carro [ Modelo= " + Modelo+ "Placa = "+Placa + " Ano= "+ Ano + "Preço= " + Preco + "Data de aquisição = " + Data_Aquisicao+" ]";
        }
    }

