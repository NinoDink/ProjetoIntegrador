USE projetointegrador;

CREATE TABLE IF NOT EXISTS gastos_agua (
    id BIGINT NOT NULL AUTO_INCREMENT,
    data DATE NOT NULL,
    consumo DECIMAL(10,2) NOT NULL COMMENT 'Consumo em m3',
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS gastos_energia (
    id BIGINT NOT NULL AUTO_INCREMENT,
    data DATE NOT NULL,
    consumo DECIMAL(10,2) NOT NULL COMMENT 'Consumo em kWh',
    PRIMARY KEY (id)
);