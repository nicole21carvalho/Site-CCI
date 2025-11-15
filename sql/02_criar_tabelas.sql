CREATE TABLE Empresa (
    id_empresa VARCHAR(36) PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cnpj CHAR(14) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    endereco VARCHAR(200)
);

CREATE TABLE Fornecedor (
    id_fornecedor VARCHAR(36) PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cnpj CHAR(14) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    endereco VARCHAR(200)
);

CREATE TABLE Insumo (
    id_insumo VARCHAR(36) PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    descricao TEXT,
    unidade VARCHAR(20)
);

CREATE TABLE Produto (
    id_produto VARCHAR(36) PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    descricao TEXT,
    preco DECIMAL(10,2) NOT NULL
);

CREATE TABLE Cliente (
    id_cliente VARCHAR(36) PRIMARY KEY,
    tipo ENUM('FISICA','JURIDICA') NOT NULL,
    nome VARCHAR(150) NOT NULL,
    cpf CHAR(11),
    cnpj CHAR(14),
    telefone VARCHAR(20),
    endereco VARCHAR(200)
);

CREATE TABLE Venda (
    id_venda VARCHAR(36) PRIMARY KEY,
    id_cliente VARCHAR(36) NOT NULL,
    data_venda DATE NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES Cliente(id_cliente)
);

CREATE TABLE Comprovante (
    id_comprovante VARCHAR(36) PRIMARY KEY,
    id_venda VARCHAR(36) NOT NULL,
    data_emissao DATE NOT NULL,
    FOREIGN KEY (id_venda) REFERENCES Venda(id_venda)
);

CREATE TABLE ProdutoInsumo (
    id_produto VARCHAR(36),
    id_insumo VARCHAR(36),
    quantidade DECIMAL(10,2),
    PRIMARY KEY (id_produto, id_insumo),
    FOREIGN KEY (id_produto) REFERENCES Produto(id_produto),
    FOREIGN KEY (id_insumo) REFERENCES Insumo(id_insumo)
);

CREATE TABLE VendaProduto (
    id_venda VARCHAR(36),
    id_produto VARCHAR(36),
    quantidade INT NOT NULL,
    preco_unit DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (id_venda, id_produto),
    FOREIGN KEY (id_venda) REFERENCES Venda(id_venda),
    FOREIGN KEY (id_produto) REFERENCES Produto(id_produto)
);

CREATE TABLE Fornece (
    id_fornecedor VARCHAR(36),
    id_insumo VARCHAR(36),
    data_fornecimento DATE NOT NULL,
    quantidade DECIMAL(10,2),
    PRIMARY KEY (id_fornecedor, id_insumo),
    FOREIGN KEY (id_fornecedor) REFERENCES Fornecedor(id_fornecedor),
    FOREIGN KEY (id_insumo) REFERENCES Insumo(id_insumo)
);
