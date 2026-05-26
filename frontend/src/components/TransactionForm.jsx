import { useState } from 'react';

const CATEGORIES = ['FOOD', 'TRANSPORT', 'ENTERTAINMENT', 'HEALTH', 'SALARY', 'OTHER'];

function TransactionForm({ onSubmit }) {
    const [form, setForm] = useState({
        amount: '',
        description: '',
        category: 'FOOD',
        date: ''
    });

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        onSubmit({ ...form, amount: parseFloat(form.amount) });
        setForm({ amount: '', description: '', category: 'FOOD', date: '' });
    };

    return (
        <div className="bg-white rounded-2xl shadow p-6 mb-6">
            <h2 className="text-xl font-semibold mb-4">Dodaj transakcję</h2>
            <div className="grid grid-cols-2 gap-4">
                <input
                    name="amount"
                    type="number"
                    placeholder="Kwota (np. -45.50)"
                    value={form.amount}
                    onChange={handleChange}
                    className="border rounded-lg p-2 col-span-1"
                    required
                />
                <input
                    name="description"
                    type="text"
                    placeholder="Opis"
                    value={form.description}
                    onChange={handleChange}
                    className="border rounded-lg p-2 col-span-1"
                    required
                />
                <select
                    name="category"
                    value={form.category}
                    onChange={handleChange}
                    className="border rounded-lg p-2"
                >
                    {CATEGORIES.map(cat => (
                        <option key={cat} value={cat}>{cat}</option>
                    ))}
                </select>
                <input
                    name="date"
                    type="date"
                    value={form.date}
                    onChange={handleChange}
                    className="border rounded-lg p-2"
                    required
                />
                <button
                    onClick={handleSubmit}
                    className="col-span-2 bg-blue-600 hover:bg-blue-700
                               text-white font-semibold py-2 rounded-lg transition"
                >
                    Dodaj
                </button>
            </div>
        </div>
    );
}

export default TransactionForm;