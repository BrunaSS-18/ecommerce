package br.com.ecommerce.controllers;


import br.com.ecommerce.models.Produto;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class ProdutoControllers {

    private List<Produto> produtos = List.of(
            new Produto("Base", 98, 1L,"https://ikesaki.vtexassets.com/arquivos/ids/375383/Base-Liquida-Payot-Retinol-40---7896609547595---img03.jpg?v=638998529904500000", "Uniformiza o tom da pele e criar uma base para a maquiagem."),
            new Produto("Lip Gloss", 80, 1L,"https://http2.mlstatic.com/D_NQ_NP_904320-MLU73076296181_112023-O.webp", "Proporciona brilho e hidratação aos lábios."),
            new Produto("Corretivo", 48, 1L,"https://cf.shopee.com.br/file/br-11134207-820lo-mlcexmlhy22tbb", "Cosmético para disfarçar olheiras, manchas e imperfeições da pele."),
            new Produto("Batom Líquido", 68, 1L,"https://images.tcdn.com.br/img/img_prod/1055762/batom_liquido_comfy_vermelho_sexy_330_1_f413e32fec638a77687fd38b0aaf8918.jpg", "Batom com textura líquida que proporciona cor intensa e acabamento uniforme aos lábios."),
            new Produto("Blush", 46, 1L,"https://ikesaki.vtexassets.com/arquivos/ids/362593/Stick-Niina-Secrets-Blush-Daily-Rosa---7891033598830---img01.jpg?v=638866239426170000","Cor e aspecto saudável às maçãs do rosto."),
            new Produto("Máscara de Cílios", 59, 1L,"https://www.drogaraia.com.br/_next/image?url=https%3A%2F%2Fproduct-data.raiadrogasil.io%2Fimages%2F3690623.webp&w=3840&q=40", "Alonga, dá volume e destaca o olhar.")
    );

    @GetMapping
    public String listar(Model model){
        model.addAttribute("lista", produtos);
        return "produtos";
    }
}