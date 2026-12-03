
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Flower Castle - Sale Items</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/saleitem.css">
</head>

<body>

<div class="container">

    <div class="page-heading">
        <span class="subtitle">FLOWER CASTLE MANAGEMENT</span>
        <h1>Sale Items</h1>
        <p>Manage your flower sales and customer purchases</p>
    </div>

    <div class="table-card">
        <div class="table-wrapper">

            <table>
                <thead>
                    <tr>
                        <th>Sale ID</th>
                        <th>Flower ID</th>
                        <th>Flower Name</th>
                        <th>Weight (kg)</th>
                        <th>Rate</th>
                        <th>Amount</th>
                        <th>Customer Name</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach var="item" items="${saleitem}">
                        <tr>
                            <td>${item.saleId}</td>
                            <td>${item.flowerId}</td>
                            <td class="flower-name">${item.flowerName}</td>
                            <td>${item.flowerWeight}</td>
                            <td>₹ ${item.rate}</td>
                            <td class="amount">₹ ${item.amount}</td>
                            <td class="customer-name">${item.customerName}</td>

                            <td>
                                <div class="actions">

                                    <a class="edit-btn"
                                    href="${pageContext.request.contextPath}/saleitem/edit/${item.saleId}">
                                        Edit
                                    </a>

                                    <form action="${pageContext.request.contextPath}/saleitem/delete/${item.saleId}"
                                          method="post"
                                          onsubmit="return confirm('Are you sure you want to delete this sale?');">

                                        <button type="submit" class="delete-btn">
                                            Delete
                                        </button>

                                    </form>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty saleitem}">
                        <tr>
                            <td colspan="8" class="empty-message">
                                No sale items available.
                            </td>
                        </tr>
                    </c:if>

                </tbody>
            </table>

        </div>
    </div>

    <a href="${pageContext.request.contextPath}/index" class="back-btn">
        ← Back to Dashboard
    </a>

</div>

</body>
</html>
