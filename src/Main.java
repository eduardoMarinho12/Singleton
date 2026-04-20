//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    public static void main(String[] args){
        /*----------------- TESTE 1 ---------------- ---- */
        ControleVolume a = ControleVolume.getInstance();
        ControleVolume b = ControleVolume.getInstance();

        System.out.println("Mesma instancia? " + (a == b));

        /*----------------- TESTE 2 ---------------- ---- */
        BotaoFisicoVolume botao = new BotaoFisicoVolume();
        PlayerMusica player = new PlayerMusica();
        Alarme alarme = new Alarme();

        player.mostrarVolume();

        botao.pressionarMais();
        botao.pressionarMais();

        player.mostrarVolume();

        /*----------------- TESTE 3 ---------------- ---- */

        alarme.tocar();
        player.mostrarVolume();

        /*----------------- TESTE 4 ---------------- ---- */

        ControleVolume.getInstance().mutar();
        player.mostrarVolume();

        ControleVolume.getInstance().setVolume(95);
        botao.pressionarMais();
        botao.pressionarMais();

        player.mostrarVolume();
    }
}
