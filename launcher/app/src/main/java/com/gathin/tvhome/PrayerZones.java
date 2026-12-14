package com.gathin.tvhome;

/**
 * JAKIM e-solat prayer zones, as published on e-solat.gov.my.
 *
 * CODES and NAMES are kept in step by position; the list is the site's own
 * dropdown, so a new zone only needs a rebuild here.
 */
final class PrayerZones {

    static final String[] CODES = {
            "JHR01",
            "JHR02",
            "JHR03",
            "JHR04",
            "KDH01",
            "KDH02",
            "KDH03",
            "KDH04",
            "KDH05",
            "KDH06",
            "KDH07",
            "KTN01",
            "KTN02",
            "MLK01",
            "NGS01",
            "NGS02",
            "NGS03",
            "PHG01",
            "PHG02",
            "PHG03",
            "PHG04",
            "PHG05",
            "PHG06",
            "PHG07",
            "PLS01",
            "PNG01",
            "PRK01",
            "PRK02",
            "PRK03",
            "PRK04",
            "PRK05",
            "PRK06",
            "PRK07",
            "SBH01",
            "SBH02",
            "SBH03",
            "SBH04",
            "SBH05",
            "SBH06",
            "SBH07",
            "SBH08",
            "SBH09",
            "SGR01",
            "SGR02",
            "SGR03",
            "SWK01",
            "SWK02",
            "SWK03",
            "SWK04",
            "SWK05",
            "SWK06",
            "SWK07",
            "SWK08",
            "SWK09",
            "TRG01",
            "TRG02",
            "TRG03",
            "TRG04",
            "WLY01",
            "WLY02"
    };

    static final String[] NAMES = {
            "Pulau Aur dan Pulau Pemanggil",
            "Johor Bahru, Kota Tinggi, Mersing, Kulai",
            "Kluang, Pontian",
            "Batu Pahat, Muar, Segamat, Gemas Johor, Tangkak",
            "Kota Setar, Kubang Pasu, Pokok Sena (Daerah Kecil)",
            "Kuala Muda, Yan, Pendang",
            "Padang Terap, Sik",
            "Baling",
            "Bandar Baharu, Kulim",
            "Langkawi",
            "Puncak Gunung Jerai",
            "Bachok, Kota Bharu, Machang, Pasir Mas, Pasir Puteh, Tanah Merah, Tumpat, Kuala Krai, Mukim Chiku",
            "Gua Musang (Daerah Galas Dan Bertam), Jeli, Jajahan Kecil Lojing",
            "SELURUH NEGERI MELAKA",
            "Tampin, Jempol",
            "Jelebu, Kuala Pilah, Rembau",
            "Port Dickson, Seremban",
            "Pulau Tioman",
            "Kuantan, Pekan, Muadzam Shah",
            "Jerantut, Temerloh, Maran, Bera, Chenor, Jengka",
            "Bentong, Lipis, Raub",
            "Genting Sempah, Janda Baik, Bukit Tinggi",
            "Cameron Highlands, Genting Higlands, Bukit Fraser",
            "Daerah Rompin, (Mukim Rompin, Mukim Endau, Mukim Pontian)",
            "Kangar, Padang Besar, Arau",
            "Seluruh Negeri Pulau Pinang",
            "Tapah, Slim River, Tanjung Malim",
            "Kuala Kangsar, Sg. Siput , Ipoh, Batu Gajah, Kampar",
            "Lenggong, Pengkalan Hulu, Grik",
            "Temengor, Belum",
            "Kg Gajah, Teluk Intan, Bagan Datuk, Seri Iskandar, Beruas, Parit, Lumut, Sitiawan, Pulau Pangkor",
            "Selama, Taiping, Bagan Serai, Parit Buntar",
            "Bukit Larut",
            "Bahagian Sandakan (Timur), Bukit Garam, Semawang, Temanggong, Tambisan, Bandar Sandakan, Sukau",
            "Beluran, Telupid, Pinangah, Terusan, Kuamut, Bahagian Sandakan (Barat)",
            "Lahad Datu, Silabukan, Kunak, Sahabat, Semporna, Tungku, Bahagian Tawau (Timur)",
            "Bandar Tawau, Balong, Merotai, Kalabakan, Bahagian Tawau (Barat)",
            "Kudat, Kota Marudu, Pitas, Pulau Banggi, Bahagian Kudat",
            "Gunung Kinabalu",
            "Kota Kinabalu, Ranau, Kota Belud, Tuaran, Penampang, Papar, Putatan, Bahagian Pantai Barat",
            "Pensiangan, Keningau, Tambunan, Nabawan, Bahagian Pendalaman (Atas)",
            "Beaufort, Kuala Penyu, Sipitang, Tenom, Long Pasia, Membakut, Weston, Bahagian Pendalaman (Bawah)",
            "Gombak, Petaling, Sepang, Hulu Langat, Hulu Selangor, S.Alam",
            "Kuala Selangor, Sabak Bernam",
            "Klang, Kuala Langat",
            "Limbang, Lawas, Sundar, Trusan",
            "Miri, Niah, Bekenu, Sibuti, Marudi",
            "Pandan, Belaga, Suai, Tatau, Sebauh, Bintulu",
            "Sibu, Mukah, Dalat, Song, Igan, Oya, Balingian, Kanowit, Kapit",
            "Sarikei, Matu, Julau, Rajang, Daro, Bintangor, Belawai",
            "Lubok Antu, Sri Aman, Roban, Debak, Kabong, Lingga, Engkelili, Betong, Spaoh, Pusa, Saratok",
            "Serian, Simunjan, Samarahan, Sebuyau, Meludam",
            "Kuching, Bau, Lundu, Sematan",
            "Zon Khas (Kampung Patarikan)",
            "Kuala Terengganu, Marang, Kuala Nerus",
            "Besut, Setiu",
            "Hulu Terengganu",
            "Dungun, Kemaman",
            "Kuala Lumpur, Putrajaya",
            "Labuan"
    };

    static int indexOf(String code) {
        if (code == null) return -1;
        for (int i = 0; i < CODES.length; i++) {
            if (CODES[i].equals(code)) return i;
        }
        return -1;
    }

    /** "WLY01  -  Kuala Lumpur, Putrajaya" for the picker, trimmed so a row stays one line. */
    static String[] displayNames() {
        String[] out = new String[CODES.length];
        for (int i = 0; i < CODES.length; i++) {
            out[i] = CODES[i] + "  -  " + shorten(NAMES[i], 46);
        }
        return out;
    }

    static String labelFor(String code) {
        int i = indexOf(code);
        return i < 0 ? code : NAMES[i];
    }

    /** "Kuala Lumpur, Putrajaya (WLY01)", the line under the location pin. */
    static String placeFor(String code) {
        return shorten(labelFor(code), 30) + " (" + code + ")";
    }

    /** Cut at a comma so a long district list does not push the Hijri date off the card. */
    private static String shorten(String text, int limit) {
        if (text.length() <= limit) return text;
        int cut = text.lastIndexOf(',', limit);
        if (cut < 8) cut = limit;
        return text.substring(0, cut).trim() + "…";
    }

    private PrayerZones() {
    }
}