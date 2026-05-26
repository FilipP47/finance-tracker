function TransactionItem({ transaction, onDelete }) {
    const isExpense = transaction.amount < 0;

    return (
        <div className="flex items-center justify-between p-4
                        border-b last:border-0 hover:bg-gray-50">
            <div className="flex items-center gap-4">
                <span className="text-xs bg-blue-100 text-blue-700
                                 px-2 py-1 rounded-full font-medium">
                    {transaction.category}
                </span>
                <div>
                    <p className="font-medium">{transaction.description}</p>
                    <p className="text-sm text-gray-400">{transaction.date}</p>
                </div>
            </div>
            <div className="flex items-center gap-4">
                <span className={`font-bold ${isExpense ? 'text-red-500' : 'text-green-500'}`}>
                    {isExpense ? '' : '+'}{transaction.amount.toFixed(2)} zł
                </span>
                <button
                    onClick={() => onDelete(transaction.id)}
                    className="text-gray-300 hover:text-red-500 transition text-lg"
                >
                    ✕
                </button>
            </div>
        </div>
    );
}

export default TransactionItem;