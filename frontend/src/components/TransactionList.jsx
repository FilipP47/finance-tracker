import TransactionItem from './TransactionItem';

function TransactionList({ transactions, onDelete }) {
    if (transactions.length === 0) {
        return (
            <div className="bg-white rounded-2xl shadow p-6 text-center text-gray-400">
                Brak transakcji. Dodaj pierwszą!
            </div>
        );
    }

    return (
        <div className="bg-white rounded-2xl shadow">
            <h2 className="text-xl font-semibold p-6 pb-2">Historia</h2>
            {transactions.map(t => (
                <TransactionItem key={t.id} transaction={t} onDelete={onDelete} />
            ))}
        </div>
    );
}

export default TransactionList;