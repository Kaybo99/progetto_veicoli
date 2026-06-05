package com.betacom.veicoli;

import java.util.Scanner;

import com.betacom.veicoli.models.Auto;
import com.betacom.veicoli.models.Bici;
import com.betacom.veicoli.models.Moto;

import com.betacom.veicoli.servizi.AutoService;
import com.betacom.veicoli.servizi.BiciService;
import com.betacom.veicoli.servizi.MotoService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MainVeicoliDB {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AutoService autoService = new AutoService();
        MotoService motoService = new MotoService();
        BiciService biciService = new BiciService();

        int scelta;

        log.info("AVVIO PROGRAMMA VEICOLI");

        do {

            System.out.println("""
                    
                    ===== MENU =====
                    1 - Aggiungi Auto
                    2 - Aggiungi Moto
                    3 - Aggiungi Bici
                    4 - Lista Auto
                    5 - Lista Moto
                    6 - Lista Bici
                    7 - Elimina Auto
                    8 - Elimina Moto
                    9 - Elimina Bici
                    0 - Esci
                    """);

            System.out.print("Scelta: ");
            scelta = sc.nextInt();
            sc.nextLine();

            try {

                switch (scelta) {

                    // ================= AUTO =================
                    case 1 -> {

                        Auto a = Auto.builder()
                                .numeroRuote(4)
                                .idAlimentazione(1)
                                .idColore(1)
                                .idMarca(1)
                                .categoria(leggi(sc, "Categoria"))
                                .annoProduzione(leggiInt(sc, "Anno produzione"))
                                .modello(leggi(sc, "Modello"))
                                .targa(leggi(sc, "Targa"))
                                .cilindrata(leggiInt(sc, "Cilindrata"))
                                .numeroPorte(leggiInt(sc, "Numero porte"))
                                .build();

                        autoService.insert(a);
                        log.info("AUTO INSERITA");
                    }

                    // ================= MOTO =================
                    case 2 -> {

                        Moto m = Moto.builder()
                                .numeroRuote(2)
                                .idAlimentazione(1)
                                .idColore(1)
                                .idMarca(1)
                                .categoria(leggi(sc, "Categoria"))
                                .annoProduzione(leggiInt(sc, "Anno"))
                                .modello(leggi(sc, "Modello"))
                                .targa(leggi(sc, "Targa"))
                                .cilindrata(leggiInt(sc, "Cilindrata"))
                                .build();

                        motoService.insert(m);
                        log.info("MOTO INSERITA");
                    }

                    // ================= BICI =================
                    case 3 -> {

                        Bici b = Bici.builder()
                                .numeroRuote(2)
                                .idAlimentazione(1)
                                .idColore(1)
                                .idMarca(1)
                                .categoria(leggi(sc, "Categoria"))
                                .annoProduzione(leggiInt(sc, "Anno"))
                                .modello(leggi(sc, "Modello"))
                                .elettrica(leggiBool(sc, "Elettrica (true/false)"))
                                .numeroMarce(leggiInt(sc, "Numero marce"))
                                .build();

                        biciService.insert(b);
                        log.info("BICI INSERITA");
                    }

                   
                    case 4 -> autoService.findAll()
                            .forEach(a -> log.info(a.toString()));

                    case 5 -> motoService.findAll()
                            .forEach(m -> log.info(m.toString()));

                    case 6 -> biciService.findAll()
                            .forEach(b -> log.info(b.toString()));

                    // ================= DELETE =================
                    case 7 -> {

                        int id = leggiInt(sc, "ID auto");
                        autoService.delete(id);

                        log.info("AUTO ELIMINATA");
                    }

                    case 8 -> {

                        int id = leggiInt(sc, "ID moto");
                        motoService.delete(id);

                        log.info("MOTO ELIMINATA");
                    }

                    case 9 -> {

                        int id = leggiInt(sc, "ID bici");
                        biciService.delete(id);

                        log.info("BICI ELIMINATA");
                    }

                    case 0 -> log.info("CHIUSURA PROGRAMMA");

                    default -> log.warn("SCELTA NON VALIDA");
                }

            } catch (Exception e) {
                log.error("ERRORE: {}", e.getMessage());
            }

        } while (scelta != 0);

        sc.close();
    }


    private static String leggi(Scanner sc, String msg) {
        System.out.print(msg + ": ");
        return sc.nextLine();
    }

    private static int leggiInt(Scanner sc, String msg) {
        System.out.print(msg + ": ");
        return sc.nextInt();
    }

    private static boolean leggiBool(Scanner sc, String msg) {
        System.out.print(msg + ": ");
        return sc.nextBoolean();
    }
}