package padroesestruturais.adapter;

public class CategoriaParaRiscoAdapter extends RiscoMedicamento {

    private ICategoria categoria;

    public CategoriaParaRiscoAdapter(ICategoria categoria) {
        this.categoria = categoria;
    }

    public String recuperarCategoria() {
        if (this.getRisco() >= 9.0f)
            categoria.setCategoria("Tarja Preta");
        else if (this.getRisco() >= 7.0f)
            categoria.setCategoria("Tarja Vermelha");
        else if (this.getRisco() >= 5.0f)
            categoria.setCategoria("Controlado");
        else
            categoria.setCategoria("Isento");

        return categoria.getCategoria();
    }

    public void salvarCategoria() {
        switch (categoria.getCategoria()) {
            case "Tarja Preta":
                this.setRisco(9.0f);
                break;
            case "Tarja Vermelha":
                this.setRisco(7.0f);
                break;
            case "Controlado":
                this.setRisco(5.0f);
                break;
            default:
                this.setRisco(0.0f);
                break;
        }
    }
}
