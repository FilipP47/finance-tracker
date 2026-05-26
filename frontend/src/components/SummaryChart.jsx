import {
    BarChart, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer, Cell,
    ReferenceLine, CartesianGrid, Rectangle
} from 'recharts';

const CATEGORY_COLORS = {
    SALARY: '#10b981',        // Zielony
    FOOD: '#ef4444',          // Czerwony
    TRANSPORT: '#f59e0b',     // Pomarańczowy
    ENTERTAINMENT: '#8b5cf6', // Fioletowy
    HEALTH: '#3b82f6',        // Niebieski
    OTHER: '#6b7280'          // Szary
};

function SummaryChart({ transactions }) {

    const data = transactions.reduce((acc, t) => {
        const existing = acc.find(item => item.category === t.category);
        const amount = Number(t.amount);

        if (existing) {
            existing.amount += amount;
        } else {
            acc.push({ category: t.category, amount: amount });
        }
        return acc;
    }, []);

    if (data.length === 0) return null;

    return (
        <div className="bg-white rounded-2xl shadow p-6 mb-6">
            <h2 className="text-xl font-semibold mb-4 text-gray-800">Bilans według kategorii</h2>

            <ResponsiveContainer width="100%" height={300}>
                <BarChart data={data} margin={{ top: 20, right: 30, left: 20, bottom: 5 }}>
                    <CartesianGrid strokeDasharray="3 3" vertical={false} stroke="#e5e7eb" />
                    <XAxis dataKey="category" tick={{ fontSize: 12, fill: '#6b7280' }} axisLine={false} tickLine={false} />
                    <YAxis tick={{ fontSize: 12, fill: '#6b7280' }} axisLine={false} tickLine={false} tickFormatter={(val) => `${val} zł`} />

                    <Tooltip
                        formatter={(value) => `${value > 0 ? '+' : ''}${value.toFixed(2)} zł`}
                        cursor={{ fill: '#f3f4f6' }}
                        contentStyle={{ borderRadius: '8px', border: 'none', boxShadow: '0 4px 6px -1px rgba(0, 0, 0, 0.1)' }}
                    />

                    <ReferenceLine y={0} stroke="#9ca3af" strokeWidth={2} />

                    <Bar
                        dataKey="amount"
                        shape={(props) => {
                            const category = props.payload.category;

                            const color = CATEGORY_COLORS[category] || '#9ca3af';

                            return <Rectangle {...props} fill={color} radius={[4, 4, 4, 4]} />;
                        }}
                    />
                </BarChart>
            </ResponsiveContainer>
        </div>
    );
}

export default SummaryChart;