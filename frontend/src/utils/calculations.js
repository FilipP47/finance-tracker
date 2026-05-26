export function calcTotal(transactions) {
    return transactions.reduce((sum, t) => sum + Number(t.amount), 0);
}

export function calcIncome(transactions) {
    return transactions
        .filter(t => t.amount > 0)
        .reduce((sum, t) => sum + Number(t.amount), 0);
}

export function calcExpenses(transactions) {
    return transactions
        .filter(t => t.amount < 0)
        .reduce((sum, t) => sum + Number(t.amount), 0);
}