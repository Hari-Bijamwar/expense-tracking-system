document.addEventListener("DOMContentLoaded", () => {

    /* -------------------- STATE -------------------- */
    let currentEditId = null;
    let allTransactions = [];

    let username = localStorage.getItem("loggedInUser");
    if (!username) {
        window.location.href = "login.html";
        return;
    }

    document.getElementById("username").innerText = username;

    /* -------------------- LOGOUT -------------------- */
    document.getElementById("logoutBtn").addEventListener("click", () => {
        if (!confirm("Are you sure you want to logout?")) return;
        localStorage.removeItem("loggedInUser");
        window.location.href = "login.html";
    });

    /* -------------------- MODAL OPEN -------------------- */
    document.getElementById("addTxnBtn").addEventListener("click", () => {
        currentEditId = null;
        document.getElementById("saveTxnBtn").innerText = "Save Transaction";
        clearForm();
        document.getElementById("txnModal").classList.add("show");
    });

    /* -------------------- MODAL CLOSE -------------------- */
    document.getElementById("closeModalBtn").addEventListener("click", closeModal);

    function closeModal() {
        document.getElementById("txnModal").classList.remove("show");
        clearForm();
        currentEditId = null;
    }

    function clearForm() {
        ["title", "category", "note", "amount", "date"].forEach(id => {
            document.getElementById(id).value = "";
        });
        document.getElementById("modalMsg").innerHTML = "";
        document.getElementById("saveTxnBtn").innerText = "Save Transaction";
    }

    /* -------------------- SAVE / UPDATE -------------------- */
    document.getElementById("saveTxnBtn").addEventListener("click", async (e) => {
        e.preventDefault();

        let txnObj = {
            title: title.value.trim(),
            category: category.value.trim(),
            note: note.value.trim(),
            amount: amount.value.trim(),
            date: date.value,
            username: username
        };

        if (!txnObj.title || !txnObj.category || !txnObj.amount || !txnObj.date) {
            modalMsg.innerHTML = "All required fields must be filled";
            modalMsg.className = "message error";
            return;
        }

        let url = currentEditId
            ? `/api/transactions/${currentEditId}`
            : `/api/transactions/add`;

        let method = currentEditId ? "PUT" : "POST";

        await fetch(url, {
            method: method,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(txnObj)
        });

        closeModal();
        renderTable();
    });

    /* -------------------- FETCH & RENDER -------------------- */
    async function renderTable() {
        let response = await fetch(`/api/transactions/user/${username}`);
        allTransactions = await response.json();

        displayTransactions(allTransactions);
        insertMonthlyIncome(allTransactions);
        insertYearlyIncome(allTransactions);
    }

    function displayTransactions(transactions) {
        let body = document.getElementById("txnBody");
        body.innerHTML = "";

        transactions.forEach((t, index) => {
            let row = document.createElement("tr");

            row.innerHTML = `
                <td>${index + 1}</td>
                <td>${t.id}</td>
                <td>${t.date}</td>
                <td>${t.title}</td>
                <td>${t.category}</td>
                <td>${t.note}</td>
                <td>₹${Number(t.amount)}</td>
                <td>
                    <button class="edit-btn">Edit</button>
                    <button class="delete-btn">Delete</button>
                </td>
            `;

            row.querySelector(".edit-btn").onclick = () => openEditModal(t);
            row.querySelector(".delete-btn").onclick = () => deleteTxn(t.id);

            body.appendChild(row);
        });
    }

    /* -------------------- DELETE -------------------- */
    async function deleteTxn(id) {
        let res = await fetch(`/api/transactions/${id}`, { method: "DELETE" });
        if (res.status === 204) renderTable();
    }

    /* -------------------- EDIT -------------------- */
    function openEditModal(t) {
        currentEditId = t.id;

        title.value = t.title;
        category.value = t.category;
        note.value = t.note;
        amount.value = t.amount;
        date.value = t.date;

        saveTxnBtn.innerText = "Update Transaction";
        txnModal.classList.add("show");
    }

    /* -------------------- SORT -------------------- */
    document.getElementById("sortField").addEventListener("change", (e) => {
        let value = e.target.value;

        if (value === "") {
            displayTransactions(allTransactions);
            return;
        }

        let sorted = [...allTransactions];

        if (value === "amount_asc") {
            sorted.sort((a, b) => a.amount - b.amount);
        }
        else if (value === "amount_desc") {
            sorted.sort((a, b) => b.amount - a.amount);
        }
        else if (value === "date_asc") {
            sorted.sort((a, b) => new Date(a.date) - new Date(b.date));
        }
        else if (value === "date_desc") {
            sorted.sort((a, b) => new Date(b.date) - new Date(a.date));
        }

        displayTransactions(sorted);
    });

    /* -------------------- MONTHLY TOTAL -------------------- */
    function insertMonthlyIncome(transactions) {
        let total = 0;
        let now = new Date();

        transactions.forEach(t => {
            let d = new Date(t.date);
            if (d.getMonth() === now.getMonth() && d.getFullYear() === now.getFullYear()) {
                total += Number(t.amount);
            }
        });

        monthlyTotal.innerHTML = "₹" + total;
    }

    /* -------------------- YEARLY TOTAL -------------------- */
    function insertYearlyIncome(transactions) {
        let total = 0;
        let year = new Date().getFullYear();

        transactions.forEach(t => {
            if (new Date(t.date).getFullYear() === year) {
                total += Number(t.amount);
            }
        });

        yearlyTotal.innerHTML = "₹" + total;
    }

	
	
	document.getElementById("searchAmount").addEventListener("input",(event)=>
	{
		
		let value=document.getElementById("searchAmount").value.trim();
		if(value=="")
			{
				displayTransactions(allTransactions);
				return;
			}
		let searchValue=Number(value);
		let filteredTransactions=allTransactions.filter((t)=>
			{
				return Number(t.amount)==searchValue;
			}
		)
		

		displayTransactions(filteredTransactions);
		
	})
	
	
	document.getElementById("searchCategory").addEventListener("input",(event)=>
	{
		let category=document.getElementById("searchCategory").value.trim();
		
		if(category=="")
			{
				displayTransactions(allTransactions);
				return;
			}
		let filteredTransactions=allTransactions.filter((t)=>
		{
			return t.category.toLowerCase().includes(category.toLowerCase());
		})
		displayTransactions(filteredTransactions);

	})
	
    /* -------------------- INITIAL LOAD -------------------- */
    renderTable();

});
