
package util;

import com.lowagie.text.BadElementException;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.List;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

import models.ModeloEstudante;
import interfaces.Relatorio;
import java.time.LocalDate;
import models.ModeloMensalidade;

/**
 * @author Julius Rapha
 */
public class RelatorioTodosEstudantes implements Relatorio {
    
    private LocalDate data;
    private List<ModeloEstudante> estudantes;
    private Document documentoPDF;
    private String caminhoRelatorio = "RelatorioTodosEstudante.pdf";
    
    /*================| CONSTRUCTOR |==============*/
    public RelatorioTodosEstudantes(List<ModeloEstudante> alunos) {
        this.data = LocalDate.now();
        this.estudantes = alunos;
        this.documentoPDF = new Document(PageSize.A4, 50, 50, 50, 50);
        try {
            PdfWriter.getInstance(this.documentoPDF, new FileOutputStream(caminhoRelatorio));
            this.adicionarPaginacao();
            this.documentoPDF.open();
        } catch (DocumentException | FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, e,"Construtor",JOptionPane.ERROR_MESSAGE); 
        }
    }
    
    @Override /*====================| GERA CBABECALHO DO PDF |=================*/
    public void gerarCabecalho() {
        try {
            this.adicionarImagem("LOGO_FLAT.png");
            this.adicionarParagrafoTitulo();
            this.pularLinha();
            this.adicionarDadosEstudante();
            this.adicionarQuebraDeSessao();
        } catch (DocumentException ex) {
            Logger.getLogger(RelatorioInfoEstudante.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override /*====================| GERA O CORPO DO PDF |=================*/
    public void gerarCorpo() {
        try {
            this.adicionarParagrafoItensVendidosTitulo();
            PdfPTable tableProdutos = this.criarTabelaComCabecalho();
            this.adicionarEstudantesTabela(tableProdutos);
            this.documentoPDF.add(tableProdutos);
            this.pularLinha();
            this.adicionarTotalDaVenda();
        } catch (DocumentException ex) {
            Logger.getLogger(RelatorioInfoEstudante.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override /*====================| GERA O RODAPE DO PDF |=================*/
    public void gerarRodape() {
        try {
            this.adicionarQuebraDeSessao();
            this.pularLinha();
            this.adicionarRodaPe();
        } catch (DocumentException ex) {
            Logger.getLogger(RelatorioInfoEstudante.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void imprimir() {
        if (this.documentoPDF != null && this.documentoPDF.isOpen()) {
            documentoPDF.close();
        }
    }
    
    private void adicionarPaginacao() {
        HeaderFooter paginacao = new HeaderFooter(new Phrase("Pág.", new Font(Font.BOLD)), true);
        paginacao.setAlignment(Element.ALIGN_RIGHT);
        paginacao.setBorder(Rectangle.NO_BORDER);
        documentoPDF.setHeader(paginacao);
    }

    private void adicionarDadosEstudante() throws DocumentException {
        Chunk chunkDataEstudante = new Chunk();
        chunkDataEstudante.append("Estudantes na base de dados - ");
        chunkDataEstudante.append(this.criarDataFormatada());

        Paragraph paragrafoDataEstudante = new Paragraph();
        paragrafoDataEstudante.add(chunkDataEstudante);
        this.documentoPDF.add(paragrafoDataEstudante);
    }

    private void adicionarQuebraDeSessao() throws DocumentException {
        Paragraph paragrafoSessao = new Paragraph("__________________________________________________________");
        paragrafoSessao.setAlignment(Element.ALIGN_CENTER);
        this.documentoPDF.add(paragrafoSessao);
    }

    private void adicionarParagrafoTitulo() throws DocumentException {
        Paragraph paragrafoTitulo = new Paragraph();
        paragrafoTitulo.setAlignment(Element.ALIGN_CENTER);
        Chunk cTitulo = new Chunk("RELATÓRIO DE TODOS ESTUDANTE");
        cTitulo.setFont(new Font(Font.COURIER, 24));
        cTitulo.setBackground(Color.lightGray, 2, 2, 2, 2);
        paragrafoTitulo.add(cTitulo);
        documentoPDF.add(paragrafoTitulo);
    }

    private void adicionarImagem(String caminhoImagem) throws DocumentException {
        Image imgTitulo = null;
        try {
            imgTitulo = Image.getInstance(caminhoImagem);
        } catch (BadElementException | IOException e) {
            JOptionPane.showMessageDialog(null, "IMG Não encontrada", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
        if (imgTitulo != null) {
            imgTitulo.setAlignment(Element.ALIGN_CENTER);
            this.documentoPDF.add(imgTitulo);
        }
    }

    private void pularLinha() {
        try {
            this.documentoPDF.add(new Paragraph(" "));
        } catch (DocumentException ex) {
            Logger.getLogger(RelatorioInfoEstudante.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private String criarDataFormatada() {
        StringBuilder dataVenda = new StringBuilder();
        dataVenda.append(" - Data: ");
        dataVenda.append(data.getDayOfMonth());
        dataVenda.append("/");
        dataVenda.append(data.getMonth());
        dataVenda.append("/");
        dataVenda.append(data.getYear());
        return dataVenda.toString();
    }

    private PdfPTable criarTabelaComCabecalho() throws DocumentException {
        // tabela com 4 colunas
        PdfPTable tableStudents = new PdfPTable(7);
        tableStudents.setWidthPercentage(95);
        tableStudents.setWidths(new float[] { 1.5f, 0.5f, 0.5f, 1f,1f,1f,1f });

        PdfPCell celulaTitulo = new PdfPCell(new Phrase("Nome"));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableStudents.addCell(celulaTitulo);

        celulaTitulo = new PdfPCell(new Phrase("SEXO"));
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        tableStudents.addCell(celulaTitulo);

        celulaTitulo = new PdfPCell(new Phrase("CLASSE"));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableStudents.addCell(celulaTitulo);

        celulaTitulo = new PdfPCell(new Phrase("TAXA"));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableStudents.addCell(celulaTitulo);
        
        celulaTitulo = new PdfPCell(new Phrase("INICIO"));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableStudents.addCell(celulaTitulo);
        
        celulaTitulo = new PdfPCell(new Phrase("ENCAR."));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableStudents.addCell(celulaTitulo);
        
        celulaTitulo = new PdfPCell(new Phrase("CONTAC."));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableStudents.addCell(celulaTitulo);

        return tableStudents;
    }

    private void adicionarEstudantesTabela(PdfPTable tableProdutos) {
        int contador = 1;
        for (ModeloEstudante es: this.estudantes) {

            PdfPCell celulaNome = new PdfPCell(new Phrase(es.getNome(),new Font(Font.TIMES_ROMAN, 10)));
            PdfPCell celulaSexo = new PdfPCell(new Phrase(String.valueOf(es.getSexo()),new Font(Font.TIMES_ROMAN, 10)));
            celulaSexo.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell celulaClasse = new PdfPCell(new Phrase(String.valueOf(es.getClasse() != 0 ? es.getClasse() : es.getCurso().charAt(0)+" "+Integer.toString(es.getNivel())),new Font(Font.TIMES_ROMAN, 10)));
            celulaClasse.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell celulaTaxa = new PdfPCell(new Phrase(String.valueOf(es.getMensalidade()),new Font(Font.TIMES_ROMAN, 10)));
            celulaTaxa.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell celulaInicio = new PdfPCell(new Phrase(String.valueOf(es.getDataInicio()),new Font(Font.TIMES_ROMAN, 10)));
            celulaInicio.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell celulaEncarregado = new PdfPCell(new Phrase(String.valueOf(es.getEncarregado()),new Font(Font.TIMES_ROMAN, 10)));
            celulaEncarregado.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell celulaContacto = new PdfPCell(new Phrase(String.valueOf(es.getContacto1()),new Font(Font.TIMES_ROMAN, 10)));
            celulaContacto.setHorizontalAlignment(Element.ALIGN_CENTER);

            if (contador % 2 == 0) {
                celulaNome.setBackgroundColor(Color.LIGHT_GRAY);
                celulaSexo.setBackgroundColor(Color.LIGHT_GRAY);
                celulaClasse.setBackgroundColor(Color.LIGHT_GRAY);
                celulaTaxa.setBackgroundColor(Color.LIGHT_GRAY);
                celulaInicio.setBackgroundColor(Color.LIGHT_GRAY);
                celulaEncarregado.setBackgroundColor(Color.LIGHT_GRAY);
                celulaContacto.setBackgroundColor(Color.LIGHT_GRAY);
            }

            tableProdutos.addCell(celulaNome);
            tableProdutos.addCell(celulaSexo);
            tableProdutos.addCell(celulaClasse);
            tableProdutos.addCell(celulaTaxa);
            tableProdutos.addCell(celulaInicio);
            tableProdutos.addCell(celulaEncarregado);
            tableProdutos.addCell(celulaContacto);

            contador++;
        }
    }

    private void adicionarTotalDaVenda() throws DocumentException {
        double total = 0;
        for (ModeloEstudante est: this.estudantes) {
            total += est.getMensalidade();
        }
        
        Paragraph pTotal = new Paragraph();
        pTotal.setAlignment(Element.ALIGN_RIGHT);
        pTotal.add(new Chunk("Total das mensalidades: " + total +"MT", new Font(Font.TIMES_ROMAN, 20)));
        this.documentoPDF.add(pTotal);
    }

    private void adicionarParagrafoItensVendidosTitulo() throws DocumentException {
        Paragraph pItensVendidos = new Paragraph();
        pItensVendidos.setAlignment(Element.ALIGN_CENTER);
        pItensVendidos.add(new Chunk("ESTUDANTES CADASTRADOS", new Font(Font.TIMES_ROMAN, 16)));
        documentoPDF.add(new Paragraph(pItensVendidos));
        documentoPDF.add(new Paragraph(" "));
    }

    private void adicionarRodaPe() throws DocumentException {
        Paragraph pRodape = new Paragraph();
        pRodape.setAlignment(Element.ALIGN_CENTER);
        pRodape.add(new Chunk("www.tsonyschool.co.mz/reports", new Font(Font.TIMES_ROMAN, 14)));
        this.documentoPDF.add(pRodape);
    }
}
