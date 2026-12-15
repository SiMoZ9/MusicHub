package org.musichub.com.utils;

import org.musichub.com.enumerator.ModalitaGUI;

public class ModalitaUI {
    private static ModalitaGUI corrente;

    private ModalitaUI() {}

    public static void setModalita(ModalitaGUI nuovaModalita) {
        corrente = nuovaModalita;
    }

    public static ModalitaGUI getModalita() {
        return corrente;
    }
}
