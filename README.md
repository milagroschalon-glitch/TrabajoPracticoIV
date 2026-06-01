# TP4 - Programación II: Asociación, Agregación y Composición

**Facultad de Ingeniería – Ingeniería Informática – UNSTA**
Profesor: Ing. Tulio Ruesjas Martín — Entrega: 01/06/2026


## Problemas encontrados y solución

- **`record` y composición:** un `record` público obliga a constructor canónico público, lo que rompería la creación controlada. Se resolvió declarando los records de composición (`RegistroClinico`, `Galardon`) con **visibilidad de paquete**, de modo que solo su contenedor pueda instanciarlos.
- **Validaciones en records:** se usaron **constructores compactos** (p. ej. validar `tope >= 0` en `Tarjeta` o `toneladas > 0` en `Vagon`) para garantizar invariantes sin perder la concisión del record.
- **Demostrar la diferencia de ciclo de vida:** cada `App` cierra el contenedor y comprueba que las partes compuestas desaparecen mientras las agregadas/asociadas siguen vivas.
- **Conversión entre divisas (Ej. 1):** se modeló la cotización en el `enum Divisa` para que el saldo consolidado y las transferencias no alteren el patrimonio total.
