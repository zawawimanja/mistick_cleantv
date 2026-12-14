package my.tvmalaysia;

/** One channel tile. RTM streams play natively; the rest open their official site. */
public final class Channel {

    public static final int TYPE_HLS = 0;
    public static final int TYPE_WEB = 1;

    public final String name;
    public final String tag;
    public final String source;
    public final String url;
    public final int type;
    public final int color;
    /** Optional one-line hint shown as a Toast when the channel is opened. */
    public final String note;

    public Channel(String name, String tag, String source, String url, int type, int color) {
        this(name, tag, source, url, type, color, null);
    }

    public Channel(String name, String tag, String source, String url, int type, int color, String note) {
        this.name = name;
        this.tag = tag;
        this.source = source;
        this.url = url;
        this.type = type;
        this.color = color;
        this.note = note;
    }

    public boolean isWeb() {
        return type == TYPE_WEB;
    }
}
