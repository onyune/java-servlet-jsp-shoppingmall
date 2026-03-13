<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>관리자 - 상품 목록</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container-fluid px-4 py-4">

  <div class="d-flex justify-content-between align-items-center mb-4">
    <h4 class="fw-bold mb-0">상품 목록</h4>
    <a href="/admin/product/register.do" class="btn btn-dark btn-sm">+ 새 상품 등록</a>
  </div>

  <div class="table-responsive mb-4">
    <table class="table table-bordered table-hover align-middle">
      <thead class="table-light">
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
      <c:choose>
        <c:when test="${not empty productList}">
          <c:forEach var="product" items="${productList}">
            <tr>
              <td>${product.productId}</td>
              <td>
                <img src="${not empty product.displayImage ? product.displayImage : '/resources/no-image.png'}"
                     alt="상품 이미지"
                     width="50" height="50"
                     style="object-fit: cover; border-radius: 6px;">
              </td>
              <td>${product.productName}</td>
              <td>${product.productPrice}원</td>
              <td>${product.productStock}개</td>
              <td>
                <c:forEach var="cat" items="${product.categories}" varStatus="status">
                  ${cat.categoryName}<c:if test="${!status.last}">, </c:if>
                </c:forEach>
              </td>
              <td>
                <a href="/admin/product/update.do?productId=${product.productId}"
                   class="btn btn-sm btn-outline-secondary me-1">수정</a>
                <form action="/admin/product/delete.do" method="post" style="display:inline;">
                  <input type="hidden" name="productId" value="${product.productId}">
                  <button type="submit"
                          class="btn btn-sm btn-outline-danger"
                          onclick="return confirm('정말 삭제하시겠습니까?');">삭제</button>
                </form>
              </td>
            </tr>
          </c:forEach>
        </c:when>
        <c:otherwise>
          <tr>
            <td colspan="7" class="text-center text-muted py-4">등록된 상품이 없습니다.</td>
          </tr>
        </c:otherwise>
      </c:choose>
      </tbody>
    </table>
  </div>

  <c:if test="${totalPages > 1}">
    <nav>
      <ul class="pagination justify-content-center">
        <li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">
          <a class="page-link" href="/admin/product/list.do?page=${currentPage - 1}">이전</a>
        </li>
        <c:forEach var="i" begin="1" end="${totalPages}">
          <li class="page-item ${i == currentPage ? 'active' : ''}">
            <a class="page-link" href="/admin/product/list.do?page=${i}">${i}</a>
          </li>
        </c:forEach>
        <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
          <a class="page-link" href="/admin/product/list.do?page=${currentPage + 1}">다음</a>
        </li>
      </ul>
    </nav>
  </c:if>



</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
