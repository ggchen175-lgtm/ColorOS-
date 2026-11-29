package cn.zhe.chaojibeauty;

/** Picks hook-side UI text by the system language: Chinese, Korean, otherwise English. */
final class Lang {
    private Lang() {}

    static String t(String zh, String ko, String en) {
        java.util.Locale locale = android.content.res.Resources.getSystem().getConfiguration().getLocales().get(0);
        String language = locale == null ? "" : locale.getLanguage();
        if ("zh".equals(language)) return zh;
        if ("ko".equals(language)) return ko;
        return en;
    }
}
