<%--
  Created by IntelliJ IDEA.
  User: chosun-nhn16
  Date: 26. 3. 11.
  Time: 오후 5:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container mt-5 mb-5">
  <div class="row">
    <div class="col-md-6 text-center">
      <img src="${pageContext.request.contextPath}${product.productImage}"
           class="img-fluid rounded shadow-sm"
           alt="${product.productName}"
           style="max-height: 500px; object-fit: cover;">
    </div>

    <div class="col-md-6">
      <h2 class="display-5 fw-bold mb-3">${product.productName}</h2>
      <hr>

      <div class="mb-4">
        <p class="fs-3 text-danger fw-bold mb-1">${product.productPrice}원</p>
        <p class="text-muted">남은 수량: ${product.productStock}개</p>
      </div>

      <div class="d-grid gap-2 mt-5">
        <button class="btn btn-dark btn-lg" type="button" onclick="alert('장바구니 기능은 준비 중입니다!')">
          🛒 장바구니 담기
        </button>

        <div class="d-flex justify-content-between mt-2">
          <a href="${pageContext.request.contextPath}/index.do" class="btn btn-outline-secondary btn-lg w-100 me-1">
            목록으로
          </a>

          <a href="/admin/product/update.do?productId=${product.productId}" class="btn btn-warning btn-lg w-100 mx-1">
            ✏️ 수정하기
          </a>

          <form action="/admin/product/delete.do" method="post" class="w-100 ms-1" onsubmit="return confirm('정말 삭제하시겠어요 ?');">
            <input type="hidden" name="productId" value="${product.productId}">
            <button type="submit" class="btn btn-danger btn-lg w-100">
              🗑️ 삭제하기
            </button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
