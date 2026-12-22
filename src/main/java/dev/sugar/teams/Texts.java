package dev.sugar.teams.utils;

import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@UtilityClass
public class Texts {

    private static final Pattern MINI_PATTERN = Pattern.compile("&(?:#([A-Fa-f0-9]{6})|([0-9a-fA-Fk-orK-OR]))");
    private static final Map<String, String> tags = Map.ofEntries(
            Map.entry("0", "<reset><!italic><black>"), Map.entry("1", "<reset><!italic><dark_blue>"),
            Map.entry("2", "<reset><!italic><dark_green>"), Map.entry("3", "<reset><!italic><dark_aqua>"),
            Map.entry("4", "<reset><!italic><dark_red>"), Map.entry("5", "<reset><!italic><dark_purple>"),
            Map.entry("6", "<reset><!italic><gold>"), Map.entry("7", "<reset><!italic><gray>"),
            Map.entry("8", "<reset><!italic><dark_gray>"), Map.entry("9", "<reset><!italic><blue>"),
            Map.entry("a", "<reset><!italic><green>"), Map.entry("b", "<reset><!italic><aqua>"),
            Map.entry("c", "<reset><!italic><red>"), Map.entry("d", "<reset><!italic><light_purple>"),
            Map.entry("e", "<reset><!italic><yellow>"), Map.entry("f", "<reset><!italic><white>"),
            Map.entry("k", "<obfuscated>"), Map.entry("l", "<bold>"),
            Map.entry("m", "<strikethrough>"), Map.entry("n", "<underlined>"),
            Map.entry("o", "<italic>"), Map.entry("r", "<reset><!italic>")
    );

    public static Component colorize (String message) {
        if (message == null || message.isBlank()) {
            return Component.empty();
        }
        Matcher matcher = MINI_PATTERN.matcher(message);
        StringBuilder sb = new StringBuilder("<!italic>");

        while (matcher.find()) {
            String hexGroup = matcher.group(1);
            if (hexGroup != null) {
                matcher.appendReplacement(sb, Matcher.quoteReplacement("<!italic><#" + hexGroup + ">"));
            } else {
                String code = matcher.group(2).toLowerCase();
                String replacement = tags.getOrDefault(code, matcher.group());
                matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
            }
        }
        matcher.appendTail(sb);
        return MiniMessage.miniMessage().deserialize(sb.toString());
    }

}
