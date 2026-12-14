# sparkel-representasjon

Svarer på behovet `HarFullmakt`: om personen har en aktiv fullmakt på sykepenger, det vil si at noen kan handle på vegne av personen. Svaret er bare ja eller nei og hentes fra v2 av `repr-api`.

Spesialist bruker svaret til å vise saksbehandleren at personen har en fullmektig.

## Integrasjoner

- **Mottar** behov fra rapiden, sendt av Spesialist.
- **Henter** fullmakter fra Representasjon (`repr-api`).
- **Svarer** med løsningen på rapiden.
