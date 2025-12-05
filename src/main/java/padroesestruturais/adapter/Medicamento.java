package padroesestruturais.adapter;

public class Medicamento {

    ICategoria categoria;
    CategoriaParaRiscoAdapter persistencia;

    public Medicamento() {
        categoria = new CategoriaMedicamento();
        persistencia = new CategoriaParaRiscoAdapter(categoria);
    }

    public void setCategoria(String categoriaNome) {
        categoria.setCategoria(categoriaNome);
        persistencia.salvarCategoria();
    }

    public String getCategoria() {
        return persistencia.recuperarCategoria();
    }

    public float getNivelRisco() {
        return persistencia.getRisco();
    }
}
