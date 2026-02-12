package br.com.eduardopassos.relogio.mapper;

import br.com.eduardopassos.relogio.dto.RelogioDto;
import br.com.eduardopassos.relogio.entity.Relogio;
import br.com.eduardopassos.relogio.entity.enums.MaterialCaixa;
import br.com.eduardopassos.relogio.entity.enums.TipoMovimento;
import br.com.eduardopassos.relogio.entity.enums.TipoVidro;
import org.springframework.stereotype.Component;

@Component
public class RelogioMapper {

    public RelogioDto toDto(Relogio r){
        return Relogio.builder()
                .id(r.getId())
                .marca(r.getMarca())
                .referencia(r.getReferencia())
                .tipoMovimento(r.getTipoMovimento().toApi())
                .materialCaixa(r.getMaterialCaixa().toApi())
                .tipoVidro(r.getTipoVidro().toApi())
                .resistenciaAquaM(r.getResistenciaAquaM())
                .diametroMm(r.getDiametroMm())
                .lugToLugMm(r.getLugToLugMm())
                .espessuraMm(r.getEspessuraMm())
                .larguraLugMm(r.getLarguraLugMm())
                .precoEmCentavos(r.getPrecoEmCentavos())
                .urlImagem(r.getUrlImagem());
    }

    private String  etiquetaResistencia(int resistenciaM){
        if(resistenciaM < 50) return "respingos";
        if(resistenciaM < 100) return "uso_diario";
        if(resistenciaM < 200) return "natacao";
        return "mergulho";
    }

    private int pontuacaoColecionador(Relogio r){
        int pontos = 0;

        if(r.getTipoVidro() == TipoVidro.SAFIRA) pontos += 25;
        if(r.getResistenciaAquaM() >= 100) pontos += 15;
        if(r.getResistenciaAquaM() >= 200) pontos += 10;

        if(r.getTipoMovimento() == TipoMovimento.AUTOMATICO) pontos += 20;
        if(r.getMaterialCaixa() == MaterialCaixa.ACO) pontos +=10;
        if(r.getMaterialCaixa() == MaterialCaixa.TITANIO) pontos += 12;
        if(r.getDiametroMm() >= 38 && r.getDiametroMm() <= 42) pontos += 8;

        return pontos;
    }
}
