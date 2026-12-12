package ru.mynuke.openmining;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Сообщения об ошибках API для компьютеров OC.
 * Язык задаётся в конфиге: general.apiLanguage = en | ru | uk | de | fr.
 */
public class Msg {
    private static final String[] LANGS = {"en", "ru", "uk", "de", "fr"};
    private static final Map<String, String[]> M = new HashMap<>();

    private static void p(String key, String... texts) {
        M.put(key, texts);
    }

    static {
        p("no_cards", "no graphics cards installed", "в риге нет видеокарт",
                "у риґу немає відеокарт", "keine Grafikkarten eingebaut", "aucune carte graphique installée");
        p("player_not_found", "player not found: %s", "игрок не найден: %s",
                "гравця не знайдено: %s", "Spieler nicht gefunden: %s", "joueur introuvable : %s");
        p("nick_required", "nick required", "укажите ник",
                "вкажіть нік", "Spielername erforderlich", "pseudo requis");
        p("server_unavailable", "server not available", "сервер недоступен",
                "сервер недоступний", "Server nicht verfügbar", "serveur indisponible");
        p("no_power", "antenna has no power", "у антенны нет энергии",
                "в антени немає енергії", "die Antenne hat keinen Strom", "l'antenne n'a pas d'énergie");
        p("bad_count", "count must be 1..%d", "количество должно быть от 1 до %d",
                "кількість має бути від 1 до %d", "Anzahl muss zwischen 1 und %d liegen", "la quantité doit être entre 1 et %d");
        p("no_item", "no such item: %d", "нет товара с номером %d",
                "немає товару з номером %d", "kein Artikel mit der Nummer %d", "aucun article numéro %d");
        p("no_owner", "antenna has no owner (right-click it to claim)",
                "у антенны нет владельца (нажмите на неё ПКМ, чтобы стать им)",
                "в антени немає власника (натисніть на неї ПКМ, щоб стати ним)",
                "die Antenne hat keinen Besitzer (Rechtsklick, um sie zu beanspruchen)",
                "l'antenne n'a pas de propriétaire (clic droit pour la revendiquer)");
        p("funds", "insufficient funds: need %s, have %s", "недостаточно средств: нужно %s, есть %s",
                "недостатньо коштів: потрібно %s, є %s", "nicht genug Guthaben: benötigt %s, vorhanden %s",
                "fonds insuffisants : %s requis, %s disponibles");
        p("no_space", "not enough space in antenna inventory", "в инвентаре антенны не хватает места",
                "в інвентарі антени не вистачає місця", "nicht genug Platz im Inventar der Antenne",
                "pas assez de place dans l'inventaire de l'antenne");
        p("no_energy_order", "not enough energy for the order", "не хватает энергии для заказа",
                "не вистачає енергії для замовлення", "nicht genug Energie für die Bestellung",
                "pas assez d'énergie pour la commande");
    }

    private static int langIndex() {
        String l = ModConfig.apiLanguage == null ? "en" : ModConfig.apiLanguage.toLowerCase(Locale.ROOT);
        for (int i = 0; i < LANGS.length; i++) if (l.startsWith(LANGS[i])) return i;
        return 0;
    }

    public static String t(String key, Object... args) {
        String[] v = M.get(key);
        if (v == null) return key;
        return String.format(Locale.ROOT, v[Math.min(langIndex(), v.length - 1)], args);
    }
}
