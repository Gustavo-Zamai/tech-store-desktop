package com.sistema.gestao.loja.bs.utils;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Window;
import java.util.prefs.Preferences;

/**
 * Controla o Look and Feel (FlatLaf) do sistema, permitindo alternar entre
 * tema claro e escuro em tempo real, e lembrando a escolha entre execuções
 * (via Preferences, não precisa de banco/arquivo de config).
 */
public class ThemeManager {

    private static final String PREF_KEY = "tema";
    private static final String DARK = "dark";
    private static final String LIGHT = "light";

    private static final Preferences prefs = Preferences.userNodeForPackage(ThemeManager.class);

    // Azul-marinho já usado em labels/títulos nas telas originais - reaproveitado
    // como cor de destaque (accent) para o tema ficar visualmente coerente com
    // o resto do sistema.
    private static final Color ACCENT_COLOR = new Color(25, 25, 112);

    private ThemeManager() {
    }

    /** Aplica o tema salvo da última execução (chamar antes de abrir qualquer tela). */
    public static void applySavedTheme() {
        aplicar(isDarkSaved());
    }

    public static boolean isDarkSaved() {
        return DARK.equals(prefs.get(PREF_KEY, LIGHT));
    }

    public static boolean isDarkActive() {
        return UIManager.getLookAndFeel() instanceof FlatDarkLaf;
    }

    /** Alterna o tema atual e atualiza todas as janelas já abertas. */
    public static void toggle() {
        boolean novoEstadoEscuro = !isDarkActive();
        aplicar(novoEstadoEscuro);
        prefs.put(PREF_KEY, novoEstadoEscuro ? DARK : LIGHT);
        atualizarJanelasAbertas();
    }

    private static void aplicar(boolean escuro) {
        if (escuro) {
            FlatDarkLaf.setup();
        } else {
            FlatLightLaf.setup();
        }

        // Esses overrides têm que vir DEPOIS do setup() - instalar o Look and
        // Feel repopula a tabela de defaults do UIManager e apagaria qualquer
        // valor colocado antes.
        UIManager.put("Component.focusColor", ACCENT_COLOR);
        UIManager.put("Component.accentColor", ACCENT_COLOR);
        UIManager.put("Button.default.background", ACCENT_COLOR);
        UIManager.put("TabbedPane.underlineColor", ACCENT_COLOR);
        UIManager.put("ProgressBar.foreground", ACCENT_COLOR);
    }

    private static void atualizarJanelasAbertas() {
        for (Window window : Window.getWindows()) {
            SwingUtilities.updateComponentTreeUI(window);
            window.repaint();
        }
    }
}
