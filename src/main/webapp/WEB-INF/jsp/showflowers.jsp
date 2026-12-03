
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Flowers Mart - Show Flowers</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css/showflowers.css">
</head>

<body>

<div class="table-container">

    <h1>Flowers Mart</h1>
    <h2>Flower Details</h2>

    <table>

        <thead>
            <tr>
                <th>Flower ID</th>
                <th>Flower Name</th>
                <th>Rate</th>
                <th>Stock</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>

            <c:forEach var="flower" items="${flowers}">

                <tr>

                    <td>${flower.flower_id}</td>

                    <td>${flower.flowerName}</td>

                    <td>${flower.rate}</td>

                    <td>${flower.stock}</td>

                    <td>

                        <a href="${pageContext.request.contextPath}/editflower/${flower.flower_id}"
                           class="edit-btn">
                            Edit
                        </a>

                        <form action="${pageContext.request.contextPath}/delete-flower/${flower.flower_id}"
                              method="post"
                              style="display:inline;">

                            <button type="submit"
                                    class="delete-btn"
                                    onclick="return confirm('Are you sure you want to delete this flower?')">
                                Delete
                            </button>

                        </form>

                    </td>

                </tr>

            </c:forEach>

            <c:if test="${empty flowers}">
                <tr>
                    <td colspan="5">No flower details found!</td>
                </tr>
            </c:if>

        </tbody>

    </table>

    <a href="${pageContext.request.contextPath}/flower"
       class="back-btn">
        + Add New Flower
    </a>

</div>

</body>
</html>
