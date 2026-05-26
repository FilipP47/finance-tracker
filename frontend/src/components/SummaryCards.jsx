function SummaryCards({ summary }) {
    const { total, income, expenses } = summary;

    return (
        <div className="grid grid-cols-3 gap-4 mb-6">
            <Card label="Bilans" value={total} colored />
            <Card label="Przychody" value={income} positive />
            <Card label="Wydatki" value={expenses} negative />
        </div>
    );
}

function Card({ label, value, colored, positive, negative }) {
    const colorClass = colored
        ? value >= 0 ? 'text-green-500' : 'text-red-500'
        : positive ? 'text-green-500'
            : 'text-red-500';

    const prefix = positive && value > 0 ? '+' : '';

    return (
        <div className="bg-white rounded-2xl shadow p-4 text-center">
            <p className="text-sm text-gray-400">{label}</p>
            <p className={`text-xl font-bold ${colorClass}`}>
                {prefix}{value.toFixed(2)} zł
            </p>
        </div>
    );
}

export default SummaryCards;