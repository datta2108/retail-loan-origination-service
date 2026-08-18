let currentCustomerId = null;

async function fakeLogin() {

    const customerId =
        Number(
            document.getElementById(
                "loginCustomerId"
            ).value
        );

    const enteredName =
        document.getElementById(
            "loginName"
        ).value
            .trim()
            .toLowerCase();

    const message =
        document.getElementById(
            "loginMessage"
        );

    message.textContent = "";

    if (!customerId || !enteredName) {

        message.textContent =
            "Enter customer ID and name.";

        return;
    }

    try {

        const response =
            await fetch(
                `/api/customers/${customerId}`
            );

        if (!response.ok) {

            message.textContent =
                "Customer not found.";

            return;
        }

        const customer =
            await response.json();

        if (
            customer.fullName
                .trim()
                .toLowerCase()
            !== enteredName
        ) {

            message.textContent =
                "Customer ID and name do not match.";

            return;
        }

        currentCustomerId =
            customer.id;

        document.getElementById(
            "loginScreen"
        ).classList.add("hidden");

        document.getElementById(
            "portalScreen"
        ).classList.remove("hidden");

        loadCustomerProfile(customer);

        await loadCustomerLoans();

    } catch (error) {

        message.textContent =
            "Unable to connect to server.";
    }
}


function loadCustomerProfile(customer) {

    document.getElementById(
        "welcomeName"
    ).textContent =
        `Welcome, ${customer.fullName}`;

    document.getElementById(
        "profileId"
    ).textContent =
        customer.id;

    document.getElementById(
        "profileName"
    ).textContent =
        customer.fullName;

    document.getElementById(
        "profileEmail"
    ).textContent =
        customer.email;

    document.getElementById(
        "profilePhone"
    ).textContent =
        customer.phoneNumber;

    document.getElementById(
        "profileIncome"
    ).textContent =
        formatMoney(
            customer.monthlyIncome
        );

    document.getElementById(
        "profileCreditScore"
    ).textContent =
        customer.creditScore;
}


async function loadCustomerLoans() {

    try {

        const response =
            await fetch("/api/loans");

        const loans =
            await response.json();

        const customerLoans =
            loans.filter(
                loan =>
                    loan.customer.id
                    === currentCustomerId
            );

        updateOverview(
            customerLoans
        );

        displayLoans(
            customerLoans
        );

    } catch (error) {

        console.error(
            "Loan loading error:",
            error
        );
    }
}


function updateOverview(loans) {

    document.getElementById(
        "totalApplications"
    ).textContent =
        loans.length;

    document.getElementById(
        "pendingApplications"
    ).textContent =
        loans.filter(
            loan =>
                loan.status === "PENDING"
        ).length;

    document.getElementById(
        "approvedApplications"
    ).textContent =
        loans.filter(
            loan =>
                loan.status === "APPROVED"
        ).length;

    const total =
        loans.reduce(
            (sum, loan) =>
                sum + loan.loanAmount,
            0
        );

    document.getElementById(
        "totalRequested"
    ).textContent =
        formatMoney(total);
}


function displayLoans(loans) {

    const tableBody =
        document.getElementById(
            "loanTableBody"
        );

    const emptyState =
        document.getElementById(
            "noApplications"
        );

    tableBody.innerHTML = "";

    if (loans.length === 0) {

        emptyState.classList.remove(
            "hidden"
        );

        return;
    }

    emptyState.classList.add(
        "hidden"
    );

    loans.forEach(loan => {

        const row =
            document.createElement(
                "tr"
            );

        row.innerHTML = `

            <td>
                ${loan.id}
            </td>

            <td>
                ${formatLoanType(
                    loan.loanType
                )}
            </td>

            <td>
                ${formatMoney(
                    loan.loanAmount
                )}
            </td>

            <td>
                ${loan.loanTermMonths}
                months
            </td>

            <td>
                ${formatMoney(
                    loan.estimatedMonthlyPayment
                )}
            </td>

            <td>
                ${(loan.debtServiceRatio * 100)
                    .toFixed(1)}%
            </td>

            <td>
                ${createBadge(
                    loan.riskLevel
                )}
            </td>

            <td>
                ${createBadge(
                    loan.recommendation
                )}
            </td>

            <td>
                ${createBadge(
                    loan.status
                )}
            </td>
        `;

        tableBody.appendChild(row);
    });
}


async function refreshCustomerData() {

    if (!currentCustomerId) {
        return;
    }

    try {

        const response =
            await fetch(
                `/api/customers/${currentCustomerId}`
            );

        if (response.ok) {

            const customer =
                await response.json();

            loadCustomerProfile(
                customer
            );
        }

        await loadCustomerLoans();

    } catch (error) {

        console.error(
            error
        );
    }
}


function logout() {

    currentCustomerId = null;

    document.getElementById(
        "portalScreen"
    ).classList.add("hidden");

    document.getElementById(
        "loginScreen"
    ).classList.remove("hidden");

    document.getElementById(
        "loginCustomerId"
    ).value = "";

    document.getElementById(
        "loginName"
    ).value = "";
}


function formatMoney(value) {

    return new Intl.NumberFormat(
        "en-MY",
        {
            style: "currency",
            currency: "MYR"
        }
    ).format(value);
}


function formatLoanType(type) {

    if (type === "PERSONAL") {
        return "Personal";
    }

    if (type === "HOME") {
        return "Home";
    }

    if (type === "VEHICLE") {
        return "Vehicle";
    }

    return type;
}


function createBadge(value) {

    const cssClass =
        value
            .toLowerCase()
            .replaceAll("_", "-");

    const displayValue =
        value
            .replaceAll("_", " ");

    return `
        <span class="badge ${cssClass}">
            ${displayValue}
        </span>
    `;
}