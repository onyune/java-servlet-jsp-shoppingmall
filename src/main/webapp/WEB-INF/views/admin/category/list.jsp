<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 소수점 버림 처리를 위해 fmt 태그 라이브러리 추가 (선택사항이지만 더 안전합니다) --%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>카테고리 관리</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container-fluid px-4 py-4">

  <div class="d-flex justify-content-between align-items-center mb-4">
    <div>
      <h4 class="fw-bold mb-0 d-inline-block me-3">카테고리 관리</h4>
      <span class="text-muted small">전체 <strong>${categories.totalCount}</strong> 개</span>
    </div>
    <a href="/admin/category/register.do" class="btn btn-primary">신규 카테고리 등록</a>
  </div>

  <h6 class="fw-semibold text-secondary mb-2">카테고리 목록</h6>
  <div class="table-responsive mb-5">
    <table class="table table-bordered table-hover align-middle text-center">
      <thead class="table-secondary">
      <tr>
        <th style="width: 15%;">ID</th>
        <th style="width: 55%;">카테고리명</th>
        <th style="width: 30%;">관리</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="cat" items="${categories.content}">
        <tr>
          <td>${cat.categoryId}</td>
          <td class="text-start ps-4">${cat.categoryName}</td>
          <td>
            <a href="/admin/category/modify.do?categoryId=${cat.categoryId}" class="btn btn-sm btn-outline-primary me-2">수정</a>

            <form action="/admin/category/delete.do" method="post" class="d-inline" onsubmit="return confirm('이 카테고리를 정말 삭제하시겠습니까?');">
              <input type="hidden" name="categoryId" value="${cat.categoryId}">
              <button type="submit" class="btn btn-sm btn-outline-danger">삭제</button>
            </form>
          </td>
        </tr>
      </c:forEach>

      <c:if test="${empty categories.content}">
        <tr>
          <td colspan="3" class="text-center text-muted py-4">등록된 카테고리가 없습니다.</td>
        </tr>
      </c:if>
      </tbody>
    </table>
  </div>

  <c:if test="${not empty categories.content}">
    <fmt:formatNumber var="totalPages" value="${(categories.totalCount + pageSize - 1) / pageSize}" maxFractionDigits="0" pattern="#"/>
    <nav>
      <ul class="pagination justify-content-center">
        <li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">
          <a class="page-link" href="/admin/category/list.do?page=${currentPage - 1}">이전</a>
        </li>

        <c:forEach var="i" begin="1" end="${totalPages}">
          <li class="page-item ${i == currentPage ? 'active' : ''}">
            <a class="page-link" href="/admin/category/list.do?page=${i}">${i}</a>
          </li>
        </c:forEach>

        <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
          <a class="page-link" href="/admin/category/list.do?page=${currentPage + 1}">다음</a>
        </li>
      </ul>
    </nav>
  </c:if>

</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>