import axios from 'axios';

const BASE_URL = '/api/transactions';

export const getTransactions = () =>
    axios.get(BASE_URL);

export const createTransaction = (data) =>
    axios.post(BASE_URL, data);

export const updateTransaction = (id, data) =>
    axios.put(`${BASE_URL}/${id}`, data);

export const deleteTransaction = (id) =>
    axios.delete(`${BASE_URL}/${id}`);