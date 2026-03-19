<%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="주문 상세 내역"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<jsp:include page="/WEB-INF/views/layout/admin_header.jsp"/>

<div class="container my-5">


<style>
  table { width: 100%; border-collapse: collapse; margin-top: 20px; }
  th, td { border: 1px solid #ddd; padding: 12px; text-align: center; vertical-align: middle; }
  th { background-color: #f8f9fa; }
  .product-img { width: 60px; height: 60px; object-fit: cover; border-radius: 4px; border: 1px solid #ddd; }
  .pagination { display: inline-flex; border: 1px solid #dee2e6; border-radius: 4px; overflow: hidden; }
  .page-item { padding: 8px 16px; border-right: 1px solid #dee2e6; text-decoration: none; color: #007bff; background-color: #fff; font-size: 14px; }
  .page-item:hover { background-color: #adb5bd; color: #0056b3; }
  .page-item.active { background-color: #0d6efd; color: white; }
  .page-item.disabled { color: #6c757d; pointer-events: none; background-color: #f8f9fa; }
  .page-item:last-child { border-right: none; }
</style>

<div class="container py-4" style="max-width: 900px;">
  <h4 class="fw-bold mb-4">🔍 주문 상세 내역 (주문번호: ${param.order_id})</h4>

  <div class="mb-3 text-end">
    <a href="/admin/order/list.do" class="btn btn-outline-secondary btn-sm">목록으로 돌아가기</a>
  </div>

  <div class="table-responsive">
    <table class="table table-bordered table-hover align-middle">
      <thead class="table-light">
      <tr>
        <th style="width: 10%;">이미지</th>
        <th style="width: 40%;">상품명</th>
        <th style="width: 15%;">단가</th>
        <th style="width: 15%;">수량</th>
        <th style="width: 20%;">합계</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="item" items="${orderDetails}">
        <tr>
          <td>
            <img src="${empty item.productImage ? '/resources/no-image.png' : item.productImage}"
                 alt="${item.productName}" class="product-img">
          </td>
          <td class="text-start fw-bold">
              ${item.productName}<br>
            <span class="text-muted" style="font-size: 12px; font-weight: normal;">(상품번호: ${item.productId})</span>
          </td>
          <td>${item.productPrice}원</td>
          <td>${item.quantity}개</td>
          <td class="fw-bold text-primary">${item.productPrice * item.quantity}원</td>
        </tr>
      </c:forEach>
      <c:if test="${empty orderDetails}">
        <tr>
          <td colspan="5" class="text-center text-muted py-4">상세 주문 내역이 없습니다.</td>
        </tr>
      </c:if>
      </tbody>
    </table>
  </div>

  <c:if test="${totalPages > 0}">
    <div class="text-center mt-3">
      <div class="pagination">
        <a href="/admin/order/order_detail.do?order_id=${param.order_id}&page=${currentPage - 1}"
           class="page-item ${currentPage <= 1 ? 'disabled' : ''}">이전</a>
        <c:forEach var="i" begin="1" end="${totalPages}">
          <a href="/admin/order/order_detail.do?order_id=${param.order_id}&page=${i}"
             class="page-item ${i == currentPage ? 'active' : ''}">${i}</a>
        </c:forEach>
        <a href="/admin/order/order_detail.do?order_id=${param.order_id}&page=${currentPage + 1}"
           class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">다음</a>
      </div>
    </div>
  </c:if>
</div>
</div>

<jsp:include page="/WEB-INF/views/layout/admin_footer.jsp"/>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>