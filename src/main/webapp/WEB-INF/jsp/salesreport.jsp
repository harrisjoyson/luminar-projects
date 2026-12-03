<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sales Report | Flower Castle</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/salesreport.css">

</head>

<body>

<div class="container">

    <div class="page-heading">
        <div>
            <h1>Sales Report</h1>
            <p>View and manage your flower sales records</p>
        </div>

        <a href="${pageContext.request.contextPath}/index"
           class="back-btn">Back to Dashboard</a>
    </div>

    <!-- Summary Cards -->
    <div class="summary-container">

        <div class="summary-card">
            <h3>Total Bills</h3>
            <h2>${totalBills}</h2>
        </div>

        <div class="summary-card">
            <h3>Total Sales</h3>
            <h2>₹ <c:out value="${totalSales}" /></h2>
        </div>

    </div>

    <!-- Sales Table -->
    <div class="table-card">

        <div class="table-heading">
            <h2>Sales Details</h2>
            <span>All saved transactions</span>
        </div>

        <div class="table-wrapper">

            <table>

                <thead>
                    <tr>
                        <th>Bill No</th>
                        <th>Sale ID</th>
                        <th>Customer ID</th>
                        <th>Date</th>
                        <th>Payment Mode</th>
                        <th>Customer Name</th>
                        <th>Flower ID</th>
                        <th>Flower Name</th>
                        <th>Weight (KG)</th>
                        <th>Rate</th>
                        <th>Amount</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach var="sale" items="${salesList}">

                        <tr>

                            <td class="bill-no">
                                ${sale.billNo}
                            </td>

                            <td>${sale.saleId}</td>

                            <td>${sale.customerId}</td>

                            <td>${sale.date}</td>

                            <td>
                                <span class="payment-mode">
                                    <c:out value="${sale.paymentMode}" />
                                </span>
                            </td>

                            <td class="customer-name">
                                <c:out value="${sale.customerName}" />
                            </td>

                            <td>${sale.flowerId}</td>

                            <td class="flower-name">
                                <c:out value="${sale.flowerName}" />
                            </td>

                            <td>${sale.flowerWeight}</td>

                            <td>₹ ${sale.rate}</td>

                            <td class="amount">
                                ₹ ${sale.amount}
                            </td>

                        </tr>

                    </c:forEach>

                    <c:if test="${empty salesList}">
                        <tr>
                            <td colspan="11" class="empty-message">
                                No sales records found.
                            </td>
                        </tr>
                    </c:if>

                </tbody>

            </table>

        </div>

    </div>

</div>

</body>
</html>