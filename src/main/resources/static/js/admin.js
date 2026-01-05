document.addEventListener("DOMContentLoaded", () => {

    /* -------------------- SECTION SWITCHING -------------------- */

    const transactionsSection = document.getElementById("transactionsSection");
    const usersSection = document.getElementById("usersSection");

    const showTransactionsBtn = document.getElementById("showTransactionsBtn");
    const showUsersBtn = document.getElementById("showUsersBtn");

    showUsersBtn.addEventListener("click", () => {
        transactionsSection.classList.add("hidden");
        usersSection.classList.remove("hidden");

        showUsersBtn.classList.add("active");
        showTransactionsBtn.classList.remove("active");

        renderUsers();
    });

    showTransactionsBtn.addEventListener("click", () => {
        usersSection.classList.add("hidden");
        transactionsSection.classList.remove("hidden");

        showTransactionsBtn.classList.add("active");
        showUsersBtn.classList.remove("active");

        renderTransactions();
    });

    /* -------------------- LOAD DEFAULT -------------------- */
    renderTransactions();

    /* -------------------- RENDER TRANSACTIONS -------------------- */

    async function renderTransactions() {

        let response = await fetch("/admin/transactions");

        if (!response.ok) {
            alert("Failed to load transactions");
            return;
        }

        let transactions = await response.json();

        let body = document.getElementById("adminTxnBody");
        body.innerHTML = "";

        let totalExpense = 0;

        transactions.forEach((t, index) => {

            totalExpense += t.amount;

            let row = document.createElement("tr");

            row.innerHTML = `
                <td>${index + 1}</td>
                <td>${t.id}</td>
                <td>${t.username}</td>
                <td>${t.date}</td>
                <td>${t.title}</td>
                <td>${t.category}</td>
                <td>₹${t.amount}</td>
                <td>
                    <button class="delete-btn" type="button">Delete</button>
                </td>
            `;

            row.querySelector(".delete-btn")
               .addEventListener("click", () => deleteTransaction(t.id));

            body.appendChild(row);
        });

        /* ---------- UPDATE SUMMARY ---------- */
        document.getElementById("totalTransactions").innerText = transactions.length;
        document.getElementById("totalExpense").innerText = "₹" + totalExpense;
    }

    /* -------------------- DELETE TRANSACTION -------------------- */

    async function deleteTransaction(id) {

        let confirmDelete = confirm("Are you sure you want to delete this transaction?");
        if (confirmDelete === false) {
            return;
        }

        let response = await fetch(`/admin/transactions/${id}`, {
            method: "DELETE"
        });

        if (response.status === 204) {
            alert("Transaction deleted");
            renderTransactions();
        } else {
            alert("Failed to delete transaction");
        }
    }

    /* -------------------- RENDER USERS -------------------- */

    async function renderUsers() {

        let response = await fetch("/admin/users");

        if (!response.ok) {
            alert("Failed to load users");
            return;
        }

        let users = await response.json();

        let body = document.getElementById("usersBody");
        body.innerHTML = "";

        users.forEach((u, index) => {

            let row = document.createElement("tr");

            row.innerHTML = `
                <td>${index + 1}</td>
                <td>${u.id}</td>
                <td>${u.username}</td>
                <td>${u.email}</td>
                <td>${u.role}</td>
          
            `;

            body.appendChild(row);
        });

        /* ---------- UPDATE SUMMARY ---------- */
        document.getElementById("totalUsers").innerText = users.length;
    }
	
	
	// Load users once to update total user count
	loadUserCount();

	async function loadUserCount() {
	    let response = await fetch("/admin/users");

	    if (!response.ok) {
	        return;
	    }

	    let users = await response.json();
	    document.getElementById("totalUsers").innerText = users.length;
	}


});
