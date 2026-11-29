package view;

import java.awt.Color;

public class ThemeColors {

    // Core layout & text colors
    public static final Color BACKGROUND = Color.decode("#FFFDF9");
    public static final Color SURFACE = Color.decode("#F5EFE6");
    public static final Color ACCENT1 = Color.decode("#1B4332");
    public static final Color TEXT_PRIMARY = Color.decode("#18181B");
    public static final Color BORDER_SUBTLE = Color.decode("#D6CBB8");

    // Semantic financial colors  #EDE2D2  #f0c383
    public static final Color INCOME = Color.decode("#16A34A");
    public static final Color EXPENSE = Color.decode("#E11D48");

    // Helpful UI contrast & state variants  #fcc8d3
    public static final Color TEXT_ON_ACCENT = Color.decode("#FFFDF9");
    public static final Color ROW_ALT = Color.decode("#FAF7F1");
    public static final Color SELECTION_BG = Color.decode("#E6EFEA");
    public static final Color SELECTION_FG = Color.decode("#18181B");

    private ThemeColors() {
        // Prevent instantiation of utility color class
    }
}
