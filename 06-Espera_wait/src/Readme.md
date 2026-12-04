# Activitat 06: Espera wait

Preguntes teòriques

1. Per què s'atura l'execució al cap d'un temps?

Perquè es bloqueja. Quan no queden places, els fils es queden esperant amb wait() i, com que ningú pot cancel·lar, ningú crida notifyAll() per despertar-los.

2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats? → Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

Cas 70% ferReserva - 30% cancel·lar. Les places s'omplen de pressa i el programa s'atura aviat.

```java
if (random.nextDouble() < 0.7) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-2 ha fet una reserva. Places disponibles: 3
Assistent-3 ha fet una reserva. Places disponibles: 2
Assistent-5 ha fet una reserva. Places disponibles: 1
Assistent-6 ha fet una reserva. Places disponibles: 0
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

Cas 30% ferReserva - 70% cancel·lar. Hi ha moltes cancel·lacions inexistents i el programa dura més.

```java
if (random.nextDouble() < 0.3) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-9 ha fet una reserva. Places disponibles: 3
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-0 ha cancel·lat una reserva. Places disponibles: 4
```

3. Perquè creus que fa falta la llista i no valdria només amb una variable sencera de reserves?

Perquè cal saber qui té cada reserva, no només quantes n'hi ha. Amb un número, un assistent sense reserva podria cancel·lar la d'un altre.
