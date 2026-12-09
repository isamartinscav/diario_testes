package br.ufu.tms.a09.moedas;
/** Dependência externa (entidade financeira); nos testes é dublê (Mockito). */
public interface ProvedorTaxaCambio { double taxa(Moeda origem, Moeda destino); }
