import React, { useState, useEffect, useCallback } from 'react';
import * as api from '../services/api';

function Dashboard() {
    const [account, setAccount] = useState(null);
    const [transactions, setTransactions] = useState([]);
    const [depositAmount, setDepositAmount] = useState('');
    const [withdrawAmount, setWithdrawAmount] = useState('');
    const [toAccountId, setToAccountId] = useState('');
    const [transferAmount, setTransferAmount] = useState('');

    const token = localStorage.getItem('token');

    const fetchAccountDetails = useCallback(async () => {
        try {
            const accountData = await api.getAccountDetails();
            setAccount(accountData);
            fetchTransactionHistory(accountData.id);
        } catch (error) {
            console.error('Error fetching account details:', error);
            // Handle error, e.g., redirect to login
        }
    }, [fetchTransactionHistory]);

    const fetchTransactionHistory = async (accountId) => {
        try {
            const transactionData = await api.getTransactionHistory(accountId);
            setTransactions(transactionData);
        } catch (error) {
            console.error('Error fetching transaction history:', error);
        }
    };

    useEffect(() => {
        if (!token) {
            window.location.href = '/login';
            return;
        }
        fetchAccountDetails();
    }, [token, fetchAccountDetails]);

    const handleDeposit = async (e) => {
        e.preventDefault();
        try {
            await api.deposit(account.id, depositAmount);
            alert('Deposit successful');
            setDepositAmount('');
            fetchAccountDetails(); // Refresh data
        } catch (error) {
            alert('Deposit failed');
        }
    };

    const handleWithdraw = async (e) => {
        e.preventDefault();
        try {
            await api.withdraw(account.id, withdrawAmount);
            alert('Withdrawal successful');
            setWithdrawAmount('');
            fetchAccountDetails(); // Refresh data
        } catch (error) {
            alert('Withdrawal failed');
        }
    };

    const handleTransfer = async (e) => {
        e.preventDefault();
        try {
            await api.transfer(account.id, toAccountId, transferAmount);
            alert('Transfer successful');
            setToAccountId('');
            setTransferAmount('');
            fetchAccountDetails(); // Refresh data
        } catch (error) {
            alert('Transfer failed');
        }
    };

    return (
        <div>
            {account && (
                <div>
                    <h2>Dashboard</h2>
                    <p>Account ID: {account.id}</p>
                    <p>Balance: {account.balance}</p>

                    <div>
                        <h3>Deposit</h3>
                        <form onSubmit={handleDeposit}>
                            <input type="number" value={depositAmount} onChange={(e) => setDepositAmount(e.target.value)} placeholder="Amount" required />
                            <button type="submit">Deposit</button>
                        </form>
                    </div>

                    <div>
                        <h3>Withdraw</h3>
                        <form onSubmit={handleWithdraw}>
                            <input type="number" value={withdrawAmount} onChange={(e) => setWithdrawAmount(e.target.value)} placeholder="Amount" required />
                            <button type="submit">Withdraw</button>
                        </form>
                    </div>

                    <div>
                        <h3>Transfer Funds</h3>
                        <form onSubmit={handleTransfer}>
                            <input type="number" value={toAccountId} onChange={(e) => setToAccountId(e.target.value)} placeholder="To Account ID" required />
                            <input type="number" value={transferAmount} onChange={(e) => setTransferAmount(e.target.value)} placeholder="Amount" required />
                            <button type="submit">Transfer</button>
                        </form>
                    </div>

                    <h3>Transaction History</h3>
                    <table>
                        <thead>
                            <tr>
                                <th>Date</th>
                                <th>Type</th>
                                <th>Amount</th>
                            </tr>
                        </thead>
                        <tbody>
                            {transactions.map(transaction => (
                                <tr key={transaction.id}>
                                    <td>{new Date(transaction.timestamp).toLocaleString()}</td>
                                    <td>{transaction.type}</td>
                                    <td>{transaction.amount}</td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}
        </div>
    );
}

export default Dashboard;
