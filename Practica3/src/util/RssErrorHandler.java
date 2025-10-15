package util;

import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

public class RssErrorHandler {

     public void warning(SAXParseException exception) throws SAXException {

        System.out.println("Alerta [" + exception.getLineNumber()+ "]["+exception.getMessage()+"]");
    }

    
    public void error(SAXParseException exception) throws SAXException {
        
        System.err.println("Alerta [" + exception.getLineNumber()+ "]["+exception.getMessage()+"]");
        throw exception;
    }

    
    public void fatalError(SAXParseException exception) throws SAXException {

        System.err.println("Fatal error [" + exception.getLineNumber()+ "]["+exception.getMessage()+"]");
        throw exception;
       
    }

}
