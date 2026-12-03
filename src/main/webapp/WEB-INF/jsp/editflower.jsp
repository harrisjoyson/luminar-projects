
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Flower</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css/editflower.css">
</head>

<body>

<div class="container">

    <h1>Flowers Mart</h1>
    <h2>Edit Flower Details</h2>

    <form action="${pageContext.request.contextPath}/update-flower"
          method="post">

        <input type="hidden"
               name="flower_id"
               value="${flower.flower_id}">

        <label>Flower Name:</label>
        <input type="text"
               name="flowerName"
               value="${flower.flowerName}"
               required>

        <label>Rate:</label>
        <input type="number"
               name="rate"
               step="0.01"
               min="0"
               value="${flower.rate}"
               required>

        <label>Stock:</label>
        <input type="number"
               name="stock"
               min="0"
               value="${flower.stock}"
               required>

        <button type="submit" class="save-btn">
            Update Flower
        </button>

    </form>

    <a href="${pageContext.request.contextPath}/showflowers"
       class="back-btn">
        Back to Flowers
    </a>

</div>

</body>
</html>
