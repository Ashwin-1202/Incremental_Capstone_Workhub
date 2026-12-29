package dao;

import util.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseContext {

    private final Connection connection;

    public DatabaseContext() {
        this.connection = DBConnection.getConnection();
    }

    public Connection getConnection() {
        return connection;
    }

    /** Functional interface for work that may fail. */
    @FunctionalInterface
    public interface TransactionWork<T> {
        T run() throws Exception;
    }

    /**
     * Runs 'work' inside a transaction. Commits on success, rolls back on any exception.
     */
    public <T> T inTransaction(TransactionWork<T> work) throws Exception {
        boolean previousAutoCommit = connection.getAutoCommit();
        connection.setAutoCommit(false);
        try {
            T result = work.run();
            connection.commit();
            return result;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(previousAutoCommit);
        }
    }
}