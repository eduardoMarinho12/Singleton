public class ControleVolume {
    private int volume;

    private static final ControleVolume INSTANCE = new ControleVolume();

    public static ControleVolume getInstance() {
        return INSTANCE;
    }
    private ControleVolume(){
        this.volume = 50;
    }

    public int getVolume(){
        return this.volume;
    }
    public void setVolume(int volume){
        if(volume <0)
            this.volume = 0;
        else if (volume > 100)
            this.volume = 100;
        else
            this.volume = volume;
    }

    public void aumentar(int passo){
        validarPasso(passo);
        this.volume += passo;
        if (this.volume >= 100)
            this.volume = 100;
    }

    public void diminuir(int passo){
        validarPasso(passo);
        this.volume -= passo;
        if (this.volume <= 0)
            this.volume = 0;
    }

    public void mutar(){
        this.volume = 0;
    }

    private void validarPasso(int passo){
        if (passo<= 0){
            throw new IllegalArgumentException("Passo deve ser maior que 0!");
        }
    }


}
