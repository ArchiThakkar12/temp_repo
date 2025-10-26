const accountDetails = document.getElementById('account-details');
const transferForm = document.getElementById('transfer-form');
const transactionTable = document.getElementById('transaction-table').getElementsByTagName('tbody')[0];

const token = localStorage.getItem('token');

if (!token) {
    window.location.href = '/index.html';
}

async function getAccountDetails() {
    const response = await fetch('/api/accounts/my-account', {
        headers: {
            'Authorization': `Bearer ${token}`
        }
    });
    const account = await response.json();
    accountDetails.innerHTML = `
        <p>Account ID: ${account.id}</p>
        <p>Balance: ${account.balance}</p>
    `;
    getTransactionHistory(account.id);
}

async function getTransactionHistory(accountId) {
    const response = await fetch(`/api/transactions/${accountId}`, {
        headers: {
            'Authorization': `Bearer ${token}`
        }
    });
    const transactions = await response.json();
    transactionTable.innerHTML = '';
    transactions.forEach(transaction => {
        const row = transactionTable.insertRow();
        row.innerHTML = `
            <td>${new Date(transaction.date).toLocaleString()}</td>
            <td>${transaction.type}</td>
            <td>${transaction.amount}</td>
        `;
    });
}

transferForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const toAccountId = document.getElementById('to-account-id').value;
    const amount = document.getElementById('amount').value;

    const response = await fetch('/api/transactions/transfer', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify({ fromAccountId: 1, toAccountId, amount }) // Assuming fromAccountId is 1 for now
    });

    if (response.ok) {
        alert('Transfer successful');
        getAccountDetails();
    } else {
        alert('Transfer failed');
    }
});

getAccountDetails();
