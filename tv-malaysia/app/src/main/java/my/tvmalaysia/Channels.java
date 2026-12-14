package my.tvmalaysia;

import java.util.Arrays;
import java.util.List;

/**
 * The built-in channel line-up, grouped into the shelves shown on screen.
 *
 * RTM channels use the public HLS manifests published by RTMKlik (the national
 * broadcaster's own streaming site). Everything else opens the rights holder's
 * own player: Tonton for Media Prima, MYTV Mana-Mana for the MYTV channels.
 * That keeps their login, ads and DRM on their side.
 */
public final class Channels {

    private static final String RTM_REFERER = "https://rtmklik.rtm.gov.my/";

    private static final String TONTON_NOTE =
            "Tonton ambil 10-20 saat. Kalau skrin kekal hitam, tekan \"Buka pelayar\".";

    private static String rtm(String slug, int id) {
        return "https://d25tgymtnqzu8s.cloudfront.net/smil:" + slug + "/playlist.m3u8?id=" + id;
    }

    private static String mytv(String slug) {
        return "https://mana2.my/channel/" + slug;
    }

    public static final class Section {
        public final String title;
        public final String hint;
        public final List<Channel> channels;

        Section(String title, String hint, List<Channel> channels) {
            this.title = title;
            this.hint = hint;
            this.channels = channels;
        }
    }

    public static final List<Section> SECTIONS = Arrays.asList(
            new Section("MAIN TERUS - RTM", "Tanpa login", Arrays.asList(
                    new Channel("TV1", "TV1", "RTM Klik", rtm("tv1", 1), Channel.TYPE_HLS, 0xFFD32F2F),
                    new Channel("TV2", "TV2", "RTM Klik", rtm("tv2", 2), Channel.TYPE_HLS, 0xFF1E88E5),
                    new Channel("TV Okey", "OKEY", "RTM Klik", rtm("okey", 3), Channel.TYPE_HLS, 0xFF00897B),
                    new Channel("Berita RTM", "BERITA", "RTM Klik", rtm("berita", 5), Channel.TYPE_HLS, 0xFF2E7D32),
                    new Channel("Sukan RTM", "SUKAN", "RTM Klik", rtm("sukan", 4), Channel.TYPE_HLS, 0xFF1565C0),
                    new Channel("TV6", "TV6", "RTM Klik", rtm("tv6", 6), Channel.TYPE_HLS, 0xFF5E35B1)
            )),
            new Section("MEDIA PRIMA - TONTON", "Login percuma sekali", Arrays.asList(
                    new Channel("TV3", "TV3", "Tonton", "https://watch.tonton.com.my/live/tv3", Channel.TYPE_WEB, 0xFFC62828, TONTON_NOTE),
                    new Channel("TV9", "TV9", "Tonton", "https://watch.tonton.com.my/live/tv9", Channel.TYPE_WEB, 0xFF6A1B9A, TONTON_NOTE),
                    new Channel("8TV", "8TV", "Tonton", "https://watch.tonton.com.my/live/8tv", Channel.TYPE_WEB, 0xFFEF6C00, TONTON_NOTE),
                    new Channel("DidikTV", "DIDIK", "Tonton", "https://watch.tonton.com.my/live/didiktv", Channel.TYPE_WEB, 0xFF00838F, TONTON_NOTE)
            )),
            new Section("MYTV MANA-MANA", "Percuma, tanpa akaun", Arrays.asList(
                    new Channel("TV AlHijrah", "HIJRAH", "MYTV 114", mytv("tv-alhijrah"), Channel.TYPE_WEB, 0xFF00695C),
                    new Channel("TVS", "TVS", "MYTV 122", mytv("tvs"), Channel.TYPE_WEB, 0xFF3949AB),
                    new Channel("Bernama TV", "BERNAMA", "MYTV 121", mytv("bernama"), Channel.TYPE_WEB, 0xFF283593),
                    new Channel("Astro Awani", "AWANI", "Astro", "https://www.astroawani.com/video-terkini", Channel.TYPE_WEB, 0xFFB71C1C),
                    new Channel("MySports", "SPORT", "MYTV 228", mytv("mysport"), Channel.TYPE_WEB, 0xFF2E7D32),
                    new Channel("Siara TV", "SIARA", "MYTV 200", mytv("siara-tv"), Channel.TYPE_WEB, 0xFFAD1457),
                    new Channel("Selangor TV", "SELANGOR", "MYTV 225", mytv("selangor-tv"), Channel.TYPE_WEB, 0xFFF9A825),
                    new Channel("TV Ikim", "IKIM", "MYTV 226", mytv("tv-ikim"), Channel.TYPE_WEB, 0xFF00838F),
                    new Channel("Borneo TV", "BORNEO", "MYTV 227", mytv("borneo-tv"), Channel.TYPE_WEB, 0xFF4E342E),
                    new Channel("USIM TV", "USIM", "MYTV 224", mytv("usim-tv"), Channel.TYPE_WEB, 0xFF558B2F)
            )),
            new Section("BERITA ANTARABANGSA", "Melalui MYTV", Arrays.asList(
                    new Channel("CNA", "CNA", "MYTV 215", mytv("cna"), Channel.TYPE_WEB, 0xFFC62828),
                    new Channel("Al Jazeera", "ALJAZ", "MYTV 216", mytv("al-jazeera-english-hd"), Channel.TYPE_WEB, 0xFFB8860B),
                    new Channel("NHK World", "NHK", "MYTV 220", mytv("nhk-world"), Channel.TYPE_WEB, 0xFF1565C0),
                    new Channel("DW", "DW", "MYTV 221", mytv("dw"), Channel.TYPE_WEB, 0xFF0277BD),
                    new Channel("Euronews", "EURONEWS", "MYTV 217", mytv("euronews"), Channel.TYPE_WEB, 0xFF283593),
                    new Channel("Arirang", "ARIRANG", "MYTV 218", mytv("arirang"), Channel.TYPE_WEB, 0xFF6A1B9A)
            ))
    );

    public static String refererFor(Channel channel) {
        return channel.type == Channel.TYPE_HLS ? RTM_REFERER : null;
    }

    public static int count() {
        int total = 0;
        for (Section section : SECTIONS) {
            total += section.channels.size();
        }
        return total;
    }

    private Channels() {
    }
}
