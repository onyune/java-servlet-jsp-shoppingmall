<%--
  Created by IntelliJ IDEA.
  User: chosun-nhn16
  Date: 26. 3. 12.
  Time: 오전 10:56
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>내 장바구니</title>
    <style>
        table{ width: 100%; border-collapse: collapse;}
        th, td{ border: 1px solid #ddd; padding: 10px; text-align: center;}
        th{ background-color: #f8f9fa;}
    </style>
</head>
<br>
    <h2>🛒 내 장바구니</h2>
    <a href="/index.do">쇼핑 계속하기</a>
    <br></br>

    <table>
        <thead>
            <tr>
                <th>이미지</th>
                <th>상품명</th>
                <th>단가</th>
                <th>수량</th>
                <th>합계</th>
                <th>관리</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="item" items="${sessionScope.cart}">
                <tr>
                    <td><img src="${item.productImage}" alt="상품" width="50" height="50"> </td>
                    <td>${item.productName}</td>
                    <td>${item.productPrice}원</td>
                    <td>
                        <form action="/cart/update.do" method="post" class="d-flex justify-content-center align-items-center mb-0">
                            <input type="hidden" name="productId" value="${item.productId}">

                            <input type="number" name="quantity" value="${item.quantity}" min="1" class="form-control form-control-sm text-center me-1" style="width: 70px;">

                            <button type="submit" class="btn btn-sm btn-secondary">변경</button>
                        </form>
                    </td>
                    <td>${item.productPrice * item.quantity}원</td>
                    <td>
                        <form action="/cart/delete.do" method="post" style="display:inline;">
                            <input type="hidden" name="productId" value="${item.productId}">
                            <button type="submit" class="btn btn-sm btn-danger">🗑️ 삭제</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty sessionScope.cart}">
                <tr>
                    <td colspan="6">장바구니가 비었습니다.</td>
                </tr>
            </c:if>
        </tbody>
    </table>
</body>
</html>
