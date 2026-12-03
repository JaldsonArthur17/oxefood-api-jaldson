package br.edu.ifpe.oxefood.util;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;

import org.springframework.web.multipart.MultipartFile;

public class Util {

    // Altere o caminho abaixo para a pasta do seu projeto onde os ficheiros serão guardados
    public static final String LOCAL_ARMAZENAMENTO_IMAGENS = "C:/oxefood-web/public/";

    public static String fazerUploadImagem(MultipartFile imagem) {
        boolean sucessoUpload = false;
        String nomeArquivoComDataHora = null;

        if (imagem != null && !imagem.isEmpty()) {
            String nomeOriginalArquivo = imagem.getOriginalFilename();
            
            String dataHora = LocalDateTime.now().getYear() + "-"
                    + LocalDateTime.now().getMonthValue() + "-"
                    + LocalDateTime.now().getDayOfMonth() + "-"
                    + LocalDateTime.now().getHour() + "-"
                    + LocalDateTime.now().getMinute() + "-"
                    + LocalDateTime.now().getSecond() + "_";

            nomeArquivoComDataHora = dataHora + nomeOriginalArquivo;

            try {
                // Criar o diretório para armazenar o arquivo
                String imagensProjetos = LOCAL_ARMAZENAMENTO_IMAGENS + "/imagens_cadastradas";
                File dir = new File(imagensProjetos);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                // Criar o arquivo no diretório
                File serverFile = new File(dir.getAbsolutePath() + File.separator + nomeArquivoComDataHora);
                BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
                stream.write(imagem.getBytes());
                stream.close();

                System.out.println("Arquivo armazenado em: " + serverFile.getAbsolutePath());
                sucessoUpload = true;

            } catch (Exception e) {
                System.out.println("Falha ao carregar o arquivo: " + e.getMessage());
            }
        } else {
            System.out.println("O arquivo fornecido está vazio.");
        }

        if (sucessoUpload) {
            return nomeArquivoComDataHora;
        } else {
            return null;
        }
    }
}