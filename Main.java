import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        MenuComponent menuUtama = new Menu("HIDANGAN UTAMA", "Pilihan makanan berat mengenyangkan");
        MenuComponent menuMie = new Menu("VARIAN MIE", "Pilihan mie hangat dan lezat");
        MenuComponent menuMinuman = new Menu("MINUMAN SEGAR", "Aneka minuman untuk menemani hidangan Anda");
        MenuComponent menuCamilan = new Menu("CAMILAN & PENUTUP", "Jajanan ringan dan hidangan penutup");

        MenuComponent semuaMenuIndonesia = new Menu("DAFTAR LENGKAP MENU NUSANTARA", "Jelajahi Kekayaan Kuliner Indonesia");

        semuaMenuIndonesia.add(menuUtama);
        semuaMenuIndonesia.add(menuMie); 
        semuaMenuIndonesia.add(menuMinuman);
        semuaMenuIndonesia.add(menuCamilan);

        menuUtama.add(new MenuItem("Nasi Goreng Spesial", 
            "Nasi goreng dengan telur, sosis, ayam suwir, dan acar", false, 28000));
        menuUtama.add(new MenuItem("Ayam Bakar Madu", 
            "Ayam bakar dengan bumbu madu, dilengkapi lalapan dan sambal", false, 35000));
        menuUtama.add(new MenuItem("Rawon Daging Sapi",
            "Kuah kluwek hitam pekat dengan potongan daging sapi empuk", false, 32000));
        menuUtama.add(new MenuItem("Soto Ayam Lamongan",
            "Soto ayam kuah bening dengan koya gurih dan telur", false, 25000));

            
        menuMie.add(new MenuItem("Mie Ayam Bakso", 
            "Mie kenyal dengan topping ayam, bakso, dan sayuran", false, 22000));
        menuMie.add(new MenuItem("Mie Goreng Jawa", 
            "Mie goreng dengan bumbu khas Jawa, sayuran, dan irisan bakso", false, 24000));
        menuMie.add(new MenuItem("Ifumie Siram Seafood",
            "Mie kering renyah disiram kuah kental seafood", false, 38000));
        
        menuMinuman.add(new MenuItem("Es Teh Manis", 
            "Es teh segar", true, 5000));
        menuMinuman.add(new MenuItem("Es Jeruk Peras", 
            "Jeruk peras asli dengan es batu", true, 10000));
        menuMinuman.add(new MenuItem("Jus Alpukat",
            "Jus buah alpukat segar dengan susu cokelat", true, 15000));
        
        menuCamilan.add(new MenuItem("Tahu Gejrot",
            "Potongan tahu goreng dengan kuah pedas manis asam", true, 12000));
        menuCamilan.add(new MenuItem("Pisang Goreng Keju",
            "Pisang goreng krispi dengan taburan keju dan susu", true, 15000));
        menuCamilan.add(new MenuItem("Es Campur",
            "Es serut dengan aneka buah, agar-agar, dan sirup", true, 18000));

        SwingUtilities.invokeLater(() -> {
            RestoGUI gui = new RestoGUI(semuaMenuIndonesia);
            gui.setVisible(true);
        });
    }
}