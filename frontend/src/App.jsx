import { useTransactions } from './hooks/useTransactions';
import { calcTotal, calcIncome, calcExpenses } from './utils/calculations';
import TransactionForm from './components/TransactionForm';
import TransactionList from './components/TransactionList';
import SummaryChart from './components/SummaryChart';
import SummaryCards from './components/SummaryCards';

function App() {
  const { transactions, loading, error, addTransaction, removeTransaction }
      = useTransactions();

  if (loading) return (
      <div className="min-h-screen flex items-center justify-center">
        <p className="text-gray-400">Ładowanie...</p>
      </div>
  );

  const summary = {
    total: calcTotal(transactions),
    income: calcIncome(transactions),
    expenses: calcExpenses(transactions)
  };

  return (
      <div className="min-h-screen bg-gray-100">
        <div className="max-w-3xl mx-auto px-4 py-8">
          <h1 className="text-3xl font-bold text-gray-800 mb-6">
            💰 Finance Tracker
          </h1>
          {error && <p className="text-red-500 mb-4 text-center">{error}</p>}
          <SummaryCards summary={summary} />
          <TransactionForm onSubmit={addTransaction} />
          <SummaryChart transactions={transactions} />
          <TransactionList transactions={transactions} onDelete={removeTransaction} />
        </div>
      </div>
  );
}

export default App;