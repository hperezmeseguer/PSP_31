# DECLARACIÓN USO DE IA

Usé ChatGPT para comprobar si el código iba cumpliendo los requisitos del enunciado y para que me ayudara con una excepción.

La excepción `HttpTimeoutException` me daba error porque la había colocado después de `IOException`. No se debe hacer así porque primero hay que capturar la excepción más específica y luego la más general. Para solucionarlo invertí el orden.
