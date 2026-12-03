
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Flowers Mart - Add Flower</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css/flower.css">
</head>
<body>

<div class="container">

    <h1>Flowers Mart</h1>
    <h2>Add Flower Details</h2>

    <form action="${pageContext.request.contextPath}/save-flower"
          method="post">

        <label>Flower Name:</label>
        <input type="text" name="flowerName" required>

        <label>Rate:</label>
        <input type="number" name="rate" step="0.01" min="0" required>

        <label>Stock:</label>
        <input type="number" name="stock" min="0" required>

        <button type="submit" class="save-btn">
            Save Flower
        </button>

    </form>

    <a href="${pageContext.request.contextPath}/showflowers"
       class="show-btn">
        Show Flowers
    </a>

    <a href="${pageContext.request.contextPath}/index"
       class="back-btn">
        Back to Home
    </a>

</div>

</body>
</html>
