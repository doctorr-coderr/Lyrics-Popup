import javax.swing.*;
import java.awt.*;

public class LyricsPopup {
    public static void main(String[] args) {
        String[] lyrics = {
            "",
            "Baby try me",
            "ohhh",
            "ohhh uhh",
            "Don't you miss me baby",
            "Don't you miss me baby",
            "The way I kissed your scars",
            "The way I fixed your problems",
            "Don't you miss me baby",
            "Don't you miss me baby",
            "",
        };

        // Try different fonts that support Amharic
        Font lyricFont = findAmharicFont(14);
        Dimension popupSize = new Dimension(200, 30);

        for (String line : lyrics) {
            JLabel label = new JLabel("<html><center>" + line + "</center></html>");
            label.setFont(lyricFont);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setPreferredSize(popupSize);

            JOptionPane.showMessageDialog(
                null,
                label,
                "🎧 ቴዲ አፍሮ - ካብ ዳህላክ",
                JOptionPane.INFORMATION_MESSAGE
            );
        }

      
    }

    // Method to find a font that supports Amharic
    private static Font findAmharicFont(int size) {
        String[] amharicFonts = {
            "Nyala",                       // Windows Amharic font
            "Abyssinica SIL",              // Popular Amharic font
            "Kefa",                        // macOS Amharic font
            "Droid Sans Ethiopic",         // Android/Google font
            "Code2000",                    // Unicode font
            "Arial Unicode MS",            // Microsoft Unicode font
            "Times New Roman",             // Often supports Amharic
            "DejaVu Sans"                  // Free Unicode font
        };

        for (String fontName : amharicFonts) {
            Font font = new Font(fontName, Font.BOLD, size);
            if (font.getFamily().equals(fontName)) {
                System.out.println("Using font: " + fontName);
                return font;
            }
        }
        
        // Fallback to dialog font
        System.out.println("No Amharic font found, using default");
        return new Font("SansSerif", Font.BOLD, size);
    }
}