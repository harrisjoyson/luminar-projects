
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Flowers Mart - Add Customer</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/customer.css">
</head>

<body>

    <!-- Sidebar -->
    <div class="sidebar">

        <h2>🌷 Flowers Castle</h2>

        <a href="${pageContext.request.contextPath}/flower">
            Add Flowers
        </a>

        <a href="${pageContext.request.contextPath}/index" class="active">
            Add Customer
        </a>

        <a href="${pageContext.request.contextPath}/saleitem">
            SaleItem
        </a>

        <a href="${pageContext.request.contextPath}/salesreport">
            Sales Report
        </a>

    </div>

    <!-- Main Content -->
    <div class="main-content">

        <div class="topbar">
            <h1>Add Customer Details</h1>
            <p>Enter customer and flower order information below</p>
        </div>

        <div class="form-container">

            <h2>Customer Order Information</h2>

            <form action="${pageContext.request.contextPath}/save-customer"
                  method="post">

                <div class="form-grid">

                    <!-- Customer Name -->
                    <div class="form-group">
                        <label>Customer Name</label>
                        <input type="text"
                               name="customer_name"
                               placeholder="Enter customer name"
                               required>
                    </div>

                    <!-- Phone -->
                    <div class="form-group">
                        <label>Phone Number</label>
                        <input type="tel"
                               name="phone"
                               placeholder="Enter phone number"
                               required>
                    </div>

                    <!-- Address -->
                    <div class="form-group full-width">
                        <label>Address</label>
                        <textarea name="address"
                                  rows="3"
                                  placeholder="Enter customer address"
                                  required></textarea>
                    </div>

                    <!-- Flower Name -->
                    <div class="form-group">
                        <label>Flower Name</label>

                        <select name="flower_name" required>
                            <option value="">-- Select Flower --</option>

                            <c:forEach items="${flowers}" var="flower">
                                <option value="${flower.flowerName}">
                                    ${flower.flowerName}
                                </option>
                            </c:forEach>

                        </select>
                    </div>

                    <!-- Order Date -->
                    <div class="form-group">
                        <label>Order Date</label>
                        <input type="date"
                               name="date"
                               required>
                    </div>

                    <!-- Flower Weight -->
                    <div class="form-group">
                        <label>Flower Weight (kg)</label>
                        <input type="number"
                               name="flower_weight"
                               step="0.01"
                               min="0"
                               placeholder="Enter weight in kg"
                               required>
                    </div>

                    <!-- Payment Mode -->
                    <div class="form-group">
                        <label>Payment Mode</label>

                        <select name="payment_mode" required>
                            <option value="">-- Select Payment Mode --</option>
                            <option value="Cash">Cash</option>
                            <option value="Online">Online Payment</option>
                        </select>
                    </div>

                </div>

                <!-- Buttons -->
                <div class="form-buttons">

                    <button type="submit" class="save-button">
                        Save Customer
                    </button>

                    <button type="reset" class="reset-button">
                        Clear Form
                    </button>

                </div>

            </form>

        </div>

    </div>

</body>
</html>
