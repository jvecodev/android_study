package com.meuapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {

    // Nome do banco de dados
    private static final String NOME_DB = "meu.db";

    // Versão do banco de dados
    private static final int VERSAO_DB = 1;

    /**
     * Construtor padrão que inicializa a classe com o contexto da aplicação.
     * @param context O contexto da aplicação ou activity que está criando o banco.
     */
    public BancoHelper(Context context) {
        super(context, NOME_DB, null, VERSAO_DB);
    }

    /**
     * Método chamado automaticamente ao criar o banco de dados pela primeira vez.
     * Aqui definimos a estrutura da tabela "resultados", contendo:
     * - _id: chave primária autoincrementável
     * - resultado: valor inteiro calculado
     * @param db Instância do banco de dados SQLite sendo criado.
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE resultados (_id INTEGER " +
                "PRIMARY KEY AUTOINCREMENT, resultado INTEGER)");
    }

    /**
     * Método chamado quando há mudança na versão do banco de dados.
     * Nesse caso, a tabela é descartada e recriada. Estratégia simples, mas que apaga os dados.
     * @param db         Instância do banco de dados.
     * @param oldVersion Versão anterior do banco.
     * @param newVersion Nova versão solicitada.
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS resultados");
        onCreate(db); // Recria a estrutura após descartar a antiga
    }
}

