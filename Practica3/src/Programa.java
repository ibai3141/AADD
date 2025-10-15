import java.net.MalformedURLException;
import java.net.URISyntaxException;

import util.XmlManager;

public class Programa {
    
    public static void main(String[] args) {

        try {
            Boolean valor =XmlManager.downloadFileFromInternet("https://feeds.elpais.com/mrss-s/pages/ep/site/elpais.com/portada", "Noticias.txt");
        } catch (MalformedURLException | URISyntaxException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}
