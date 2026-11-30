public class Kombinationsbehandling extends Behandling {
    private final String terapiform;
    private final String lakemedel;

    public Kombinationsbehandling(String patientkod, int veckor, String terapiform, String lakemedel) {
        super(patientkod, veckor);
        this.terapiform = terapiform;
        this.lakemedel = lakemedel;
    }

    @Override
    public String aterfallsrisk() {
        return " får " + terapiform + " och " + lakemedel
                + " och har lägst återfallsrisk, eftersom patienten lär sig strategier som skyddar mot återfall även när medicineringen avslutas";
    }
}