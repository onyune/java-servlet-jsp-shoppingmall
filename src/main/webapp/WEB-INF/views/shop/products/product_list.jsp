<%--
  Created by IntelliJ IDEA.
  User: chosun-nhn16
  Date: 26. 3. 10.
  Time: 오후 5:32
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>관리자 - 상품 목록</title>
    <style>
      table{width: 100%; border-collapse: collapse;}
      th, td {
        border: 1px solid #ddd; padding: 8px; text-align: center;
      }th{
        background-color: #f2f2f2;
             }
    </style>
</head>
<body>
  <h2>등록된 상품 목록</h2>
  <a href="/admin/product/register.do">새 상품 등록</a>
  <br><br>

  <table>
    <thead>
      <tr>
        <th>상품번호</th>
        <th>이미지</th>
        <th>상품명</th>
        <th>가격</th>
        <th>재고</th>
        <th>카테고리</th>
        <th>관리</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="product" items="${productList}">
        <tr>
          <td>${product.productId}</td>
          <td>
            <img src="${product.displayImage}" alt="상품 이미지" width="50" height="50">
          </td>

          <td>${product.productName}</td>
          <td>${product.productPrice}원</td>
          <td>${product.productStock}개</td>
          <td>${product.categoryId}</td>
          <td>
          <td>
            <button onclick="location.href='/admin/product/update.do?productId=${product.productId}'">수정</button>
            <form action="/admin/product/delete.do" method="post" style="display:inline;">
              <input type="hidden" name="productId" value="${product.productId}">
              <button type="submit" onclick="return confirm('정말 삭제하시겠습니까?');">삭제</button>
            </form>
          </td>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty productList}">
        <tr>
          <td colspan="7">창고가 텅 ~~</td>
        </tr>
      </c:if>
    </tbody>
  </table>
</body>
</html>
