package util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.*;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;


public class XmlManager {

    public static boolean downloadFileFromInternet(String urlString, String fichName) throws MalformedURLException, URISyntaxException{
            java.net.URL url = new URI(urlString).toURL();
            BufferedInputStream in =null;
            FileOutputStream out= null;
            try
            {
                in = new BufferedInputStream(url.openStream());
                out = new FileOutputStream(fichName);
                byte dataBuffer[] = new byte[1024];
                int bytesRead;
                while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1){

                    out.write(dataBuffer, 0, bytesRead);
                }
            } catch (IOException e) { return false; }
            finally
            {
            try
                {
                if(in != null)
                in.close();
                if(out != null)
                out.close();
                }
            catch(IOException e)
            {System.err.println("error de E/S durante el cierre de los flujos"); return false;}
            }
            return true;
        }

        public static String obtenerFechaPortada(File ficheroXmlNoticias){

            DocumentBuilderFactory dbf = null;
            DocumentBuilder db = null;
            Document documento = null;
            
            // Formato de la fecha original en RSS (RFC_1123)
            DateTimeFormatter formatoEntrada = DateTimeFormatter.RFC_1123_DATE_TIME;
            // Formato de salida deseado: yyyyMMdd
            DateTimeFormatter formatoSalida = DateTimeFormatter.ofPattern("yyyyMMdd",
            Locale.ENGLISH);
            ZonedDateTime fecha = ZonedDateTime.now();
            try
            {
            dbf = DocumentBuilderFactory.newInstance();
            dbf.setValidating(false); // Cuando el xml a procesar no se valida
            db = dbf.newDocumentBuilder();
            db.setErrorHandler(new RssErrorHandler());
            documento = db.parse(ficheroXmlNoticias);
            Element elementoRss = documento.getDocumentElement();
            String fechaPortada =
            elementoRss.getElementsByTagName("lastBuildDate").item(0).getTextContent();
            fecha = ZonedDateTime.parse(fechaPortada, formatoEntrada);
            }
            catch (Exception e)
            {
            System.err.println("Error"+ e.getMessage());
            }
            return fecha.format(formatoSalida);
}

    
}
