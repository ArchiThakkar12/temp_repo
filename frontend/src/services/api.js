const token = localStorage.getItem('token');

const headers = {
    'Content-Type': 'application/json',
    'Authorization': `Bearer ${token}`
};

export const getAccountDetails = async () => {
    const response = await fetch('/api/accounts/my-account', { headers });
    return response.json();
};

export const getTransactionHistory = async (accountId) => {
    const response = await fetch(`/api/transactions/${accountId}`, { headers });
    return response.json();
};

export const deposit = async (accountId, amount) => {
    const response = await fetch('/api/transactions/deposit', {
        method: 'POST',
        headers,
        body: JSON.stringify({ accountId, amount })
    });
    return response.json();
};

export const withdraw = async (accountId, amount) => {
    const response = await fetch('/api/transactions/withdraw', {
        method: 'POST',
        headers,
        body: JSON.stringify({ accountId, amount })
    });
    return response.json();
};

export const transfer = async (fromAccountId, toAccountId, amount) => {
    const response = await fetch('/api/transactions/transfer', {
        method: 'POST',
        headers,
        body: JSON.stringify({ fromAccountId, toAccountId, amount })
    });
    return response.json();
};
