package padroesestruturais.adapter;

public class CategoriaMedicamento implements ICategoria {

    private String categoria;

    @Override
    public String getCategoria() {
        return this.categoria;
    }

    @Override
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
