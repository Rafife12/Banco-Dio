
package com.banco.entities;

import com.banco.enums.TipoTransacao;
import java.time.LocalDateTime;

public record Transacao(TipoTransacao tipo, double valor, LocalDateTime data, String descricao) {}
