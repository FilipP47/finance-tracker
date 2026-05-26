import { useState, useEffect } from 'react';
import {
    getTransactions,
    createTransaction,
    deleteTransaction
} from '../api/transactionApi';

export function useTransactions() {
    const [transactions, setTransactions] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        fetchAll();
    }, []);

    const fetchAll = async () => {
        try {
            setLoading(true);
            const res = await getTransactions();
            setTransactions(res.data);
            setError(null);
        } catch {
            setError('Nie można połączyć się z backendem.');
        } finally {
            setLoading(false);
        }
    };

    const addTransaction = async (formData) => {
        await createTransaction(formData);
        await fetchAll();
    };

    const removeTransaction = async (id) => {
        await deleteTransaction(id);
        await fetchAll();
    };

    return {
        transactions,
        loading,
        error,
        addTransaction,
        removeTransaction
    };
}