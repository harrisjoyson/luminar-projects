
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Flower Castle - Edit Sale</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/editSale.css">
</head>

<body>

<div class="edit-container">

    <div class="form-heading">
        <span class="subtitle">FLOWER CASTLE</span>
        <h1>Edit Sale Item</h1>
        <p>Update the details of this sale</p>
    </div>

    <form action="${pageContext.request.contextPath}/saleitem/update"
          method="post">

        <input type="hidden" name="saleId" value="${sale.saleId}">

        <label>Flower ID</label>
        <input type="number" name="flowerId"
               value="${sale.flowerId}" required>

        <label>Flower Name</label>
        <input type="text" name="flowerName"
               value="${sale.flowerName}" required>

        <label>Customer Name</label>
        <input type="text" name="customerName"
               value="${sale.customerName}" required>

        <label>Flower Weight (kg)</label>
        <input type="number" step="0.01" name="flowerWeight"
               value="${sale.flowerWeight}" required>

        <label>Rate</label>
        <input type="number" step="0.01" name="rate"
               value="${sale.rate}" required>

        <div class="form-actions">
            <button type="submit" class="update-btn">Save Changes</button>

            <a href="${pageContext.request.contextPath}/saleitem"
               class="cancel-btn">Cancel</a>
        </div>

    </form>

</div>

</body>
</html>
