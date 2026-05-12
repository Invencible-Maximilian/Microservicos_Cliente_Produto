package br.com.maxw.produto.exception;

public class ProdutoAlreadyExistsException extends RuntimeException {
    public ProdutoAlreadyExistsException(String message) {
        super(message);
    }
}
