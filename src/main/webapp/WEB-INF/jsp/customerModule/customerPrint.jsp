<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.society.application.model.ClientMaster" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>

<%!
    public String safe(Object value) {
        if (value == null || value.toString().trim().isEmpty()) {
            return "-";
        }

        String text = value.toString();

        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
%>

<%
    ClientMaster customer =
        (ClientMaster) request.getAttribute("customer");

    String printedOn =
        new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(new Date());

    String customerId = customer != null ? safe(customer.getCustomerId()) : "-";
    String customerNo = customer != null ? safe(customer.getCustomerNo()) : "-";
    String customerName = customer != null ? safe(customer.getCustomerName()) : "-";
    String registrationDate = customer != null ? safe(customer.getRegistrationDate()) : "-";
    String dob = customer != null ? safe(customer.getDob()) : "-";
    String relativeName = customer != null ? safe(customer.getRelativeName()) : "-";
    String address = customer != null ? safe(customer.getAddress()) : "-";
    String mobileNo = customer != null ? safe(customer.getMobileNo()) : "-";
    String aadharNo = customer != null ? safe(customer.getAadharNo()) : "-";
    String panNo = customer != null ? safe(customer.getPanNo()) : "-";
    String branchName = customer != null ? safe(customer.getBranchName()) : "-";
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Customer Report - EQFI NIDHI LIMITED</title>

<style>

* {
    box-sizing: border-box;
}

body {
    margin: 0;
    padding: 25px;
    background: #f1f4f8;
    font-family: "Segoe UI", Arial, sans-serif;
    color: #263445;
}

.container {
    max-width: 900px;
    margin: auto;
}

/* ACTION BUTTONS */

.actions {
    display: flex;
    justify-content: flex-end;
    gap: 10px;
    margin-bottom: 15px;
}

.btn {
    padding: 10px 20px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    font-size: 13px;
    font-weight: 600;
}

.btn-print {
    background: #164b73;
    color: white;
}

.btn-close {
    background: #e5e9ef;
    color: #263445;
}

/* MAIN REPORT */

.report {
    background: white;
    border: 1px solid #dce3eb;
    box-shadow: 0 5px 20px rgba(0,0,0,0.06);
}

/* HEADER */

.header {
    padding: 28px 35px;
    border-bottom: 3px solid #164b73;
}

.header-top {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.company-name {
    font-size: 25px;
    font-weight: 800;
    color: #164b73;
    letter-spacing: 1px;
    margin: 0;
}

.company-subtitle {
    font-size: 12px;
    color: #718096;
    margin-top: 5px;
    letter-spacing: 1px;
}

.report-label {
    text-align: right;
}

.report-label span {
    background: #eaf1f8;
    color: #164b73;
    padding: 8px 15px;
    border-radius: 4px;
    font-size: 12px;
    font-weight: 700;
}

.print-date {
    margin-top: 12px;
    font-size: 11px;
    color: #718096;
}

.header-bottom {
    margin-top: 25px;
    padding-top: 18px;
    border-top: 1px solid #e5eaf0;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.report-title {
    font-size: 21px;
    font-weight: 700;
    color: #263445;
    margin: 0;
}

.report-description {
    font-size: 12px;
    color: #8793a2;
    margin-top: 5px;
}

.customer-id {
    background: #164b73;
    color: white;
    padding: 9px 15px;
    border-radius: 4px;
    font-size: 12px;
    font-weight: 600;
}

/* CONTENT */

.content {
    padding: 30px 35px;
}

.section-heading {
    font-size: 14px;
    font-weight: 700;
    color: #164b73;
    padding-bottom: 12px;
    margin-bottom: 18px;
    border-bottom: 1px solid #e4eaf0;
    text-transform: uppercase;
    letter-spacing: 0.7px;
}

/* CUSTOMER SUMMARY */

.summary-box {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 15px;
    margin-bottom: 30px;
}

.summary-item {
    background: #f5f8fb;
    border: 1px solid #e3eaf1;
    padding: 15px;
    border-radius: 5px;
}

.summary-label {
    font-size: 11px;
    color: #758397;
    margin-bottom: 7px;
    text-transform: uppercase;
    letter-spacing: 0.5px;
}

.summary-value {
    font-size: 15px;
    color: #263445;
    font-weight: 700;
}

/* DETAILS TABLE */

.details-table {
    width: 100%;
    border-collapse: collapse;
}

.details-table tr {
    border-bottom: 1px solid #e9edf2;
}

.details-table th {
    width: 35%;
    padding: 14px 15px;
    text-align: left;
    font-size: 12px;
    font-weight: 600;
    color: #65758a;
    background: #f7f9fb;
}

.details-table td {
    padding: 14px 15px;
    font-size: 13px;
    color: #263445;
    font-weight: 500;
}

/* FOOTER */

.footer {
    margin: 0 35px;
    padding: 18px 0;
    border-top: 1px solid #e3e8ef;
    display: flex;
    justify-content: space-between;
    font-size: 11px;
    color: #8793a2;
}

.footer strong {
    color: #164b73;
}

/* PRINT */

@media print {

    body {
        padding: 0;
        background: white;
    }

    .actions {
        display: none !important;
    }

    .container {
        max-width: 100%;
    }

    .report {
        border: none;
        box-shadow: none;
    }

    .header,
    .content {
        padding-left: 20px;
        padding-right: 20px;
    }

    .footer {
        margin-left: 20px;
        margin-right: 20px;
    }

    @page {
        size: A4 portrait;
        margin: 12mm;
    }

    * {
        -webkit-print-color-adjust: exact !important;
        print-color-adjust: exact !important;
    }

}

@media screen and (max-width: 600px) {

    body {
        padding: 10px;
    }

    .header-top,
    .header-bottom {
        flex-direction: column;
        align-items: flex-start;
        gap: 15px;
    }

    .report-label {
        text-align: left;
    }

    .summary-box {
        grid-template-columns: 1fr;
    }

    .content {
        padding: 20px 15px;
    }

    .header {
        padding: 20px 15px;
    }

    .footer {
        margin: 0 15px;
    }

}

</style>

</head>

<body>

<div class="container">

    <!-- ACTION BUTTONS -->

    <div class="actions">

        <button class="btn btn-close"
                onclick="window.close();">
            Close
        </button>

        <button class="btn btn-print"
                onclick="window.print();">
            Print / Save as PDF
        </button>

    </div>


    <!-- REPORT -->

    <div class="report">

        <!-- HEADER -->

        <div class="header">

            <div class="header-top">

                <div>

                    <h1 class="company-name">
                        EQFI NIDHI LIMITED
                    </h1>

                    <div class="company-subtitle">
                        CUSTOMER INFORMATION MANAGEMENT
                    </div>

                </div>

                <div class="report-label">

                    <span>CUSTOMER REPORT</span>

                    <div class="print-date">
                        Generated On: <%= printedOn %>
                    </div>

                </div>

            </div>


            <div class="header-bottom">

                <div>

                    <h2 class="report-title">
                        Customer Details
                    </h2>

                    <div class="report-description">
                        Official Customer Information Record
                    </div>

                </div>

                <div class="customer-id">
                    CUSTOMER ID: <%= customerId %>
                </div>

            </div>

        </div>


        <!-- CONTENT -->

        <div class="content">

            <% if (customer == null) { %>

                <p>Customer record not found.</p>

            <% } else { %>


            <!-- CUSTOMER SUMMARY -->

            <h3 class="section-heading">
                Customer Overview
            </h3>

            <div class="summary-box">

                <div class="summary-item">

                    <div class="summary-label">
                        Customer Name
                    </div>

                    <div class="summary-value">
                        <%= customerName %>
                    </div>

                </div>


                <div class="summary-item">

                    <div class="summary-label">
                        Customer Number
                    </div>

                    <div class="summary-value">
                        <%= customerNo %>
                    </div>

                </div>

            </div>


            <!-- PERSONAL DETAILS -->

            <h3 class="section-heading">
                Personal Information
            </h3>

            <table class="details-table">

                <tr>
                    <th>Customer ID</th>
                    <td><%= customerId %></td>
                </tr>

                <tr>
                    <th>Customer Name</th>
                    <td><%= customerName %></td>
                </tr>

                <tr>
                    <th>Relative Name</th>
                    <td><%= relativeName %></td>
                </tr>

                <tr>
                    <th>Date of Birth</th>
                    <td><%= dob %></td>
                </tr>

                <tr>
                    <th>Registration Date</th>
                    <td><%= registrationDate %></td>
                </tr>

            </table>


            <!-- CONTACT DETAILS -->

            <h3 class="section-heading" style="margin-top:30px;">
                Contact Information
            </h3>

            <table class="details-table">

                <tr>
                    <th>Mobile Number</th>
                    <td><%= mobileNo %></td>
                </tr>

                <tr>
                    <th>Address</th>
                    <td><%= address %></td>
                </tr>

                <tr>
                    <th>Branch Name</th>
                    <td><%= branchName %></td>
                </tr>

            </table>


            <!-- DOCUMENT DETAILS -->

            <h3 class="section-heading" style="margin-top:30px;">
                Identification Details
            </h3>

            <table class="details-table">

                <tr>
                    <th>Aadhaar Number</th>
                    <td><%= aadharNo %></td>
                </tr>

                <tr>
                    <th>PAN Number</th>
                    <td><%= panNo %></td>
                </tr>

            </table>

            <% } %>

        </div>


        <!-- FOOTER -->

        <div class="footer">

            <div>
                This is a system-generated document.
            </div>

            <div>
                <strong>EQFI NIDHI LIMITED</strong>
            </div>

        </div>

    </div>

</div>

</body>
</html>