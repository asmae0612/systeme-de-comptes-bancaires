package systeme_comptes_bancaires;

class CompteInexistantException extends Exception {
 public CompteInexistantException(String msg) {
     super(msg);
 }
}
