const API = "/api";

/* ========================================
   FORM REFERENCES
======================================== */

const customerForm =
    document.getElementById("customerForm");

const loanForm =
    document.getElementById("loanForm");


/* ========================================
   PAGE START
======================================== */

document.addEventListener(
    "DOMContentLoaded",
    async () => {

        await refreshDashboard();

    }
);


/* ========================================
   DASHBOARD
======================================== */

async function refreshDashboard() {

    await loadCustomers();
    await loadLoans();
    await loadReports();

}


/* ========================================
   CUSTOMERS
======================================== */

async function loadCustomers() {

    try {

        const response =
            await fetch(`${API}/customers`);

        const customers =
            await response.json();

        document.getElementById(
            "totalCustomers"
        ).textContent = customers.length;


        const tableBody =
            document.getElementById(
                "customerTableBody"
            );

        tableBody.innerHTML = "";


        const customerSelect =
            document.getElementById(
                "customerId"
            );

        customerSelect.innerHTML =
            `<option value="">
                Select customer
             </option>`;


        customers.forEach(customer => {

            /* TABLE */

            const row =
                document.createElement("tr");

            row.innerHTML = `
                <td>${customer.id}</td>

                <td>
                    <strong>
                        ${customer.fullName}
                    </strong>
                    <br>
                    <small>
                        ${customer.email}
                    </small>
                </td>

                <td>
                    ${formatMoney(
                        customer.monthlyIncome
                    )}
                </td>

                <td>
                    ${customer.creditScore}
                </td>
            `;

            tableBody.appendChild(row);


            /* CUSTOMER DROPDOWN */

            const option =
                document.createElement(
                    "option"
                );

            option.value = customer.id;

            option.textContent =
                `${customer.id} - ${customer.fullName}`;

            customerSelect.appendChild(
                option
            );

        });

    } catch (error) {

        console.error(
            "Customer loading error:",
            error
        );

    }
}


/* ========================================
   CREATE CUSTOMER
======================================== */

customerForm.addEventListener(
    "submit",
    async event => {

        event.preventDefault();

        const customer = {

            fullName:
                document.getElementById(
                    "fullName"
                ).value,

            email:
                document.getElementById(
                    "email"
                ).value,

            phoneNumber:
                document.getElementById(
                    "phoneNumber"
                ).value,

            monthlyIncome:
                Number(
                    document.getElementById(
                        "monthlyIncome"
                    ).value
                ),

            creditScore:
                Number(
                    document.getElementById(
                        "creditScore"
                    ).value
                )
        };


        try {

            const response =
                await fetch(
                    `${API}/customers`,
                    {
                        method: "POST",

                        headers: {
                            "Content-Type":
                                "application/json"
                        },

                        body:
                            JSON.stringify(
                                customer
                            )
                    }
                );


            if (!response.ok) {

                const error =
                    await response.json();

                showMessage(
                    "customerMessage",
                    error.error ||
                    "Unable to create customer",
                    "error"
                );

                return;
            }


            showMessage(
                "customerMessage",
                "Customer created successfully.",
                "success"
            );


            customerForm.reset();

            await loadCustomers();

        } catch (error) {

            showMessage(
                "customerMessage",
                "Unable to connect to server.",
                "error"
            );

        }

    }
);


/* ========================================
   LOANS
======================================== */

async function loadLoans() {

    try {

        const response =
            await fetch(`${API}/loans`);

        const loans =
            await response.json();


        document.getElementById(
            "totalLoans"
        ).textContent = loans.length;


        const pending =
            loans.filter(
                loan =>
                    loan.status === "PENDING"
            ).length;


        const approved =
            loans.filter(
                loan =>
                    loan.status === "APPROVED"
            ).length;


        document.getElementById(
            "pendingLoans"
        ).textContent = pending;


        document.getElementById(
            "approvedLoans"
        ).textContent = approved;


        const totalValue =
            loans.reduce(
                (sum, loan) =>
                    sum + loan.loanAmount,
                0
            );


        document.getElementById(
            "totalLoanValue"
        ).textContent =
            formatMoney(totalValue);


        const tableBody =
            document.getElementById(
                "loanTableBody"
            );

        tableBody.innerHTML = "";


        loans.forEach(loan => {

            const row =
                document.createElement("tr");


            row.innerHTML = `

                <td>
                    ${loan.id}
                </td>

                <td>
                    ${loan.customer.fullName}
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
                    ${(loan.debtServiceRatio * 100)
                        .toFixed(1)}%
                </td>

                <td>
                    ${riskBadge(
                        loan.riskLevel
                    )}
                </td>

                <td>
                    ${loan.recommendation}
                </td>

                <td>

                    <select
                        onchange="
                            changeLoanStatus(
                                ${loan.id},
                                this.value
                            )
                        "
                    >

                        ${statusOptions(
                            loan.status
                        )}

                    </select>

                </td>
            `;


            tableBody.appendChild(row);

        });


    } catch (error) {

        console.error(
            "Loan loading error:",
            error
        );

    }

}


/* ========================================
   CREATE LOAN
======================================== */

loanForm.addEventListener(
    "submit",
    async event => {

        event.preventDefault();


        const loanRequest = {

            customerId:
                Number(
                    document.getElementById(
                        "customerId"
                    ).value
                ),

            loanType:
                document.getElementById(
                    "loanType"
                ).value,

            loanAmount:
                Number(
                    document.getElementById(
                        "loanAmount"
                    ).value
                ),

            loanTermMonths:
                Number(
                    document.getElementById(
                        "loanTermMonths"
                    ).value
                ),

            monthlyCommitments:
                Number(
                    document.getElementById(
                        "monthlyCommitments"
                    ).value
                )
        };


        try {

            const response =
                await fetch(
                    `${API}/loans`,
                    {
                        method: "POST",

                        headers: {
                            "Content-Type":
                                "application/json"
                        },

                        body:
                            JSON.stringify(
                                loanRequest
                            )
                    }
                );


            if (!response.ok) {

                const error =
                    await response.json();

                showMessage(
                    "loanMessage",
                    error.error ||
                    "Unable to create loan.",
                    "error"
                );

                return;
            }


            const createdLoan =
                await response.json();


            showMessage(
                "loanMessage",

                `Application created. 
                 Risk: ${createdLoan.riskLevel}. 
                 Recommendation: ${createdLoan.recommendation}.`,

                "success"
            );


            loanForm.reset();

            await refreshDashboard();


        } catch (error) {

            showMessage(
                "loanMessage",
                "Unable to connect to server.",
                "error"
            );

        }

    }
);


/* ========================================
   UPDATE STATUS
======================================== */

async function changeLoanStatus(
    loanId,
    status
) {

    try {

        const response =
            await fetch(
                `${API}/loans/${loanId}/status?status=${status}`,
                {
                    method: "PUT"
                }
            );


        if (!response.ok) {

            alert(
                "Could not update status."
            );

            return;
        }


        await loadLoans();


    } catch (error) {

        alert(
            "Server connection error."
        );

    }

}


/* ========================================
   REPORT
======================================== */

async function loadReports() {

    try {

        const response =
            await fetch(
                `${API}/reports/loan-summary`
            );


        if (!response.ok) {

            console.error(
                "Report request failed"
            );

            return;
        }


        const reports =
            await response.json();


        const tableBody =
            document.getElementById(
                "reportTableBody"
            );


        tableBody.innerHTML = "";


        reports.forEach(report => {

            const row =
                document.createElement("tr");


            row.innerHTML = `

                <td>
                    ${report.CUSTOMER_NAME}
                </td>

                <td>
                    ${report.TOTAL_APPLICATIONS}
                </td>

                <td>
                    ${formatMoney(
                        report.TOTAL_REQUESTED
                    )}
                </td>

                <td>
                    ${formatMoney(
                        report.AVERAGE_LOAN_AMOUNT
                    )}
                </td>

                <td>
                    ${formatMoney(
                        report.LARGEST_LOAN
                    )}
                </td>
            `;


            tableBody.appendChild(row);

        });


    } catch (error) {

        console.error(
            "Report loading error:",
            error
        );

    }

}


/* ========================================
   HELPER FUNCTIONS
======================================== */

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


function riskBadge(risk) {

    const cssClass =
        risk === "LOW"
            ? "badge-low"
            : risk === "MEDIUM"
                ? "badge-medium"
                : "badge-high";


    return `
        <span class="badge ${cssClass}">
            ${risk}
        </span>
    `;

}


function statusOptions(
    currentStatus
) {

    const statuses = [
        "PENDING",
        "UNDER_REVIEW",
        "APPROVED",
        "REJECTED"
    ];


    return statuses
        .map(status => {

            const selected =
                status === currentStatus
                    ? "selected"
                    : "";


            return `
                <option
                    value="${status}"
                    ${selected}
                >
                    ${status.replace(
                        "_",
                        " "
                    )}
                </option>
            `;

        })
        .join("");

}


function showMessage(
    elementId,
    message,
    type
) {

    const element =
        document.getElementById(
            elementId
        );


    element.textContent =
        message;


    element.className =
        `message ${type}`;


    setTimeout(
        () => {

            element.className =
                "message";

        },
        5000
    );

}