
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
import models.ModeloMensalidade;
/**
 * @author Julius Rapha
 */

public class RelatorioInfoEstudante implements Relatorio {
    
    private ModeloEstudante estudante;
    private List<ModeloMensalidade> mensalidade;
    private Document documentoPDF;
    private String caminhoRelatorio;
    
    
    /*================| CONTRUTOR |==============*/
    public RelatorioInfoEstudante(ModeloEstudante es, List<ModeloMensalidade> mesesPagos) {
        this.estudante = es;
        this.caminhoRelatorio = "RelatorioEstudante"+es.getId()+".pdf";
        this.mensalidade = mesesPagos;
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
            this.adicionarProdutosATabela(tableProdutos);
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
        chunkDataEstudante.append("ID: " + this.estudante.getId()+" | ");
        chunkDataEstudante.append("Estudante: " + this.estudante.getNome());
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
        Chunk cTitulo = new Chunk("RELATÓRIO DE MENSALIDADES");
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
        String dia="",mes="",ano="";
        for (int j=0; j < this.estudante.getDataInicio().length(); j++) {
            if (j<4) ano += this.estudante.getDataInicio().charAt(j);
            if (j>4 && j<7) mes += this.estudante.getDataInicio().charAt(j);
            if (j>7) dia += this.estudante.getDataInicio().charAt(j);
        }
        
        StringBuilder dataVenda = new StringBuilder();
        dataVenda.append(" - Data da inscrição: ");
        dataVenda.append(dia);
        dataVenda.append("/");
        dataVenda.append(mes);
        dataVenda.append("/");
        dataVenda.append(ano);
        return dataVenda.toString();
    }

    private PdfPTable criarTabelaComCabecalho() throws DocumentException {
        // tabela com 4 colunas
        PdfPTable tableProdutos = new PdfPTable(4);
        tableProdutos.setWidthPercentage(98);
        tableProdutos.setWidths(new float[] { 1.5f, 1f, 1f, 1f });

        PdfPCell celulaTitulo = new PdfPCell(new Phrase("MÊS PAGO"));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableProdutos.addCell(celulaTitulo);

        celulaTitulo = new PdfPCell(new Phrase("MONTANTE"));
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        tableProdutos.addCell(celulaTitulo);

        celulaTitulo = new PdfPCell(new Phrase("DATA PGMT"));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableProdutos.addCell(celulaTitulo);

        celulaTitulo = new PdfPCell(new Phrase("ANO LECT."));
        celulaTitulo.setHorizontalAlignment(Element.ALIGN_CENTER);
        celulaTitulo.setBackgroundColor(Color.LIGHT_GRAY);
        tableProdutos.addCell(celulaTitulo);

        return tableProdutos;
    }

    private void adicionarProdutosATabela(PdfPTable tableProdutos) {
        int contador = 1;
        for (ModeloMensalidade mes: mensalidade) {

            PdfPCell celulaMesPago = new PdfPCell(new Phrase(mes.getMesPago()));
            PdfPCell celulaMontante = new PdfPCell(new Phrase(String.valueOf(mes.getValor())));
            celulaMontante.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell celulaDataPagamento = new PdfPCell(new Phrase(String.valueOf(mes.getDataPagamento())));
            celulaDataPagamento.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell celulaAnoLectivo = new PdfPCell(new Phrase(String.valueOf(mes.getAnolectivo())));
            celulaAnoLectivo.setHorizontalAlignment(Element.ALIGN_CENTER);

            if (contador % 2 == 0) {
                celulaMesPago.setBackgroundColor(Color.LIGHT_GRAY);
                celulaMontante.setBackgroundColor(Color.LIGHT_GRAY);
                celulaDataPagamento.setBackgroundColor(Color.LIGHT_GRAY);
                celulaAnoLectivo.setBackgroundColor(Color.LIGHT_GRAY);
            }

            tableProdutos.addCell(celulaMesPago);
            tableProdutos.addCell(celulaMontante);
            tableProdutos.addCell(celulaDataPagamento);
            tableProdutos.addCell(celulaAnoLectivo);

            contador++;
        }
    }

    private void adicionarTotalDaVenda() throws DocumentException {
        double total = 0;
        for (ModeloMensalidade m: this.mensalidade) {
            total += m.getValor();
        }
        
        Paragraph pTotal = new Paragraph();
        pTotal.setAlignment(Element.ALIGN_RIGHT);
        pTotal.add(new Chunk("Total da pago: " + total +"MT", new Font(Font.TIMES_ROMAN, 20)));
        this.documentoPDF.add(pTotal);
    }

    private void adicionarParagrafoItensVendidosTitulo() throws DocumentException {
        Paragraph pItensVendidos = new Paragraph();
        pItensVendidos.setAlignment(Element.ALIGN_CENTER);
        pItensVendidos.add(new Chunk("MENSALIDADES PAGAS ", new Font(Font.TIMES_ROMAN, 16)));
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
