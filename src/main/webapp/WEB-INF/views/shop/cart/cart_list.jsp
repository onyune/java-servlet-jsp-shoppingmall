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
<a href="/index.do" style="display: inline-block; padding: 8px 16px; font-size: 14px; color: #555; background-color: white; border: 1px solid #999; border-radius: 4px; text-decoration: none; transition: background-color 0.2s;"
   onmouseover="this.style.backgroundColor='#f0f0f0';" onmouseout="this.style.backgroundColor='white';">쇼핑 계속하기</a>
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
        <c:if test="${not empty sessionScope.cart}">
            <div style="margin-top: 30px; text-align: right; border: 1px solid #ddd; padding: 20px; background-color: #f8f9fa;">
                <h3>💳 결제 정보</h3>

                <form action="/order/pay.do" method="post">

                    <c:if test="${not empty errorMessage}">
                        <p style="color: red; font-weight: bold;">🚨 ${errorMessage}</p>
                    </c:if>

                    <div style="margin-bottom: 15px;">
                        <label for="usedPoint" style="font-weight: bold;">사용할 포인트 : </label>
                        <input type="number" name="usedPoint" id="usedPoint" value="0" min="0" style="padding: 5px; width: 120px; text-align: right;"> P
                        <br>
                        <small style="color: gray;">* 보유 포인트 내에서 숫자만 입력해주세요.</small>
                    </div>

                    <button type="submit" style="padding: 10px 20px; font-size: 18px; font-weight: bold; background-color: #007bff; color: white; border: none; cursor: pointer; border-radius: 5px;">
                        장바구니 상품 결제하기
                    </button>
                </form>
            </div>
        </c:if>

</body>
</html>
