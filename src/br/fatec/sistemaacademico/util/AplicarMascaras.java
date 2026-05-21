package br.fatec.sistemaacademico.util;

import javax.swing.JFormattedTextField;
import javax.swing.text.MaskFormatter;
import java.text.ParseException;

public class AplicarMascaras {
//formatando as entradas do usuario
    public static void aplicar(JFormattedTextField campo, String tipo) {
        try {
            MaskFormatter mascara = null;

            switch (tipo.toUpperCase()) {
                case "RA":
                    mascara = new MaskFormatter("#############");
                    mascara.setPlaceholderCharacter('_');
                    break;

                case "CEP":
                    mascara = new MaskFormatter("#####-###");
                    mascara.setPlaceholderCharacter('_');
                    break;

                case "CPF":
                    mascara = new MaskFormatter("###.###.###-##");
                    mascara.setPlaceholderCharacter('_');
                    break;

                case "TELEFONE":
                    mascara = new MaskFormatter("(##) #####-####");
                    mascara.setPlaceholderCharacter('_');
                    break;
                    
                case "DATA":
                    mascara = new MaskFormatter("##/##/####");
                    mascara.setPlaceholderCharacter('_');
                    break;

                default:
                    System.out.println("Máscara não encontrada para: " + tipo);
                    return;
            }

            // Instala a máscara no campo
            mascara.install(campo);

        } catch (ParseException e) {
            System.err.println("Erro ao aplicar máscara: " + e.getMessage());
        }
    }
}