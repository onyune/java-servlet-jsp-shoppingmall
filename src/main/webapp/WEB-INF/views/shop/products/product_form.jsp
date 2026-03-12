<%--
  Created by IntelliJ IDEA.
  User: chosun-nhn16
  Date: 26. 3. 10.
  Time: 오후 4:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>관리자 - 상품 관리</title>
</head>
<body>
  <h2>${empty product ? '신규 상품 등록' : '기존 상품 수정'}</h2>
  <c:choose>
  <c:when test="${empty product}">
  <form action="/admin/product/register.do" method="post" enctype="multipart/form-data">
    </c:when>
    <c:otherwise>
    <form action="/admin/product/updateAction.do?productId=${product.productId}" method="post" enctype="multipart/form-data">
      </c:otherwise>
      </c:choose>

    <div>
      <label>상품명:</label>
      <input type="text" name="productName" value="${product.productName}" required>
    </div>
    <div>
      <label>가격:</label>
      <input type="number" name="productPrice" value="${product.productPrice}" min="0"  required>
    </div>
    <div>
      <label>재고:</label>
      <input type="number" name="productStock" value="${product.productStock}" min="0" required>
    </div>
    <div>
      <label>카테고리:</label>
      <select name="categoryId" required>
        <option value="1" ${product.categoryId == 1 ? 'selected' : ''}>카페</option>
        <option value="2" ${product.categoryId == 2 ? 'selected' : ''}>전자기기</option>
        <option value="3" ${product.categoryId == 3 ? 'selected' : ''}>의류</option>
      </select>
    </div>
    <div>
      <label>상품 이미지:</label>
      <c:if test="${not empty product}">
        <p>현재 이미지: <img src="${product.displayImage}" width="50"></p>
      </c:if>
      <input type="file" name="productImage" accept="image/*">
    </div>
    <hr>
    <button type="submit">${empty product ? '등록' : '수정 내용 저장'}</button>
  </form>

</body>
</html>
