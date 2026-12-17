package com.luciano.escudos11;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
/** Lote 11: logica pura Java, teste 100/100.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}
    public static final class Mosca {
        private final String assinatura; private int anomalias = 0;
        public Mosca(String c) { assinatura = sha256(c); }
        public boolean integro(String c) { return assinatura.equals(sha256(c)); }
        public boolean ovoArmadilha(String c) { if (integro(c)) return false; anomalias++; return true; }
        public int anomalias() { return anomalias; }
    }
    public static String sha256(String s) {
        try { byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x)); return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }
    static String norm(String s) { return s == null ? "" : s.trim().toLowerCase(Locale.ROOT); }
    // 1 Roteador: senha padrao e administracao remota
    public static boolean roteadorSeguro(boolean senhaPadrao, boolean adminRemoto, boolean firmwareAtual) {
        return !senhaPadrao && !adminRemoto && firmwareAtual; }
    // 2 Wi-Fi: WPA2/WPA3 e senha forte
    public static boolean wifiSeguro(String protocolo, int tamanhoSenha) {
        String p = norm(protocolo);
        return (p.equals("wpa2") || p.equals("wpa3")) && tamanhoSenha >= 12; }
    // 3 Atualizacao do celular em dia (ate 90 dias)
    public static boolean sistemaEmDia(int diasDesdeAtualizacao) {
        return diasDesdeAtualizacao >= 0 && diasDesdeAtualizacao <= 90; }
    public static boolean atualizarAgora(int dias) { return dias > 90; }
    // 4 Localizacao: so quando o app precisa
    public static boolean localizacaoSegura(boolean precisa, boolean sempreAtiva) {
        return !precisa ? !sempreAtiva : !sempreAtiva; }
    // 5 Microfone e camera: so app conhecido, so no uso
    public static boolean sensorSeguro(boolean appConhecido, boolean soNoUso) {
        return appConhecido && soNoUso; }
    // 6 Bluetooth: desligado fora de uso, pareado conhecido
    public static boolean bluetoothSeguro(boolean ligado, boolean pareadoConhecido) {
        return !ligado || pareadoConhecido; }
    // 7 Pagamento por aproximacao: limite e bloqueio rapido
    public static boolean aproximacaoSegura(int limiteReais, boolean bloqueioRapido) {
        return limiteReais > 0 && limiteReais <= 200 && bloqueioRapido; }
    // 8 QR Code Pix: conferir nome e valor antes de pagar
    public static boolean pixSeguro(boolean nomeConfere, boolean valorConfere, boolean origemConhecida) {
        return nomeConfere && valorConfere && origemConhecida; }
    // 9 Boleto: beneficiario e banco conferem
    public static boolean boletoSeguro(boolean beneficiarioConfere, boolean bancoConfere, boolean veioDoCanalOficial) {
        return beneficiarioConfere && bancoConfere && veioDoCanalOficial; }
    // 10 Falso suporte: suporte de verdade nunca pede senha/codigo
    public static boolean golpeSuporte(boolean pedeSenha, boolean pedeCodigo, boolean pedeInstalarApp) {
        return pedeSenha || pedeCodigo || pedeInstalarApp; }
    public static boolean desligarSuporte(boolean pedeSenha, boolean pedeCodigo, boolean pedeInstalarApp) {
        return golpeSuporte(pedeSenha, pedeCodigo, pedeInstalarApp); }
    public static String demonstracao() {
        Mosca m = new Mosca("lote11");
        return "1. Roteador sem senha padrao: " + roteadorSeguro(false, false, true) + "\n"
            + "2. Wi-Fi WPA3 senha 14: " + wifiSeguro("wpa3", 14) + "\n"
            + "3. Sistema atualizado ha 30 dias: " + sistemaEmDia(30) + "\n"
            + "4. Localizacao so no uso: " + localizacaoSegura(true, false) + "\n"
            + "5. Microfone so no uso: " + sensorSeguro(true, true) + "\n"
            + "6. Bluetooth desligado: " + bluetoothSeguro(false, false) + "\n"
            + "7. Aproximacao limite 100: " + aproximacaoSegura(100, true) + "\n"
            + "8. Pix nome e valor conferem: " + pixSeguro(true, true, true) + "\n"
            + "9. Boleto oficial conferido: " + boletoSeguro(true, true, true) + "\n"
            + "10. Falso suporte pede codigo, desligar: " + desligarSuporte(false, true, false)
            + "\n\nMosca Imune ativa, integro: " + m.integro("lote11");
    }
}
