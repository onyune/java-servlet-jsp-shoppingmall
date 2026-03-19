<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="관리자"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<jsp:include page="/WEB-INF/views/layout/admin_header.jsp"/>


<div class="container my-5">


<div class="container-fluid px-4 py-4">

  <div class="d-flex justify-content-between align-items-center mb-4">
    <h4 class="fw-bold mb-0">회원 관리</h4>
    <span class="text-muted small">전체 <strong>${users.totalCount}</strong> 명</span>
  </div>

  <h6 class="fw-semibold text-danger mb-2">관리자 (ROLE_ADMIN)</h6>
  <div class="table-responsive mb-5">
    <table class="table table-bordered table-hover align-middle">
      <thead class="table-danger">
      <tr>
        <th>아이디</th>
        <th>이름</th>
        <th>가입일</th>
        <th>상세</th>
      </tr>
      </thead>
      <tbody>
      <c:set var="hasAdmin" value="false"/>
      <c:forEach var="user" items="${users.content}">
        <c:if test="${user.userAuth.name() == 'ROLE_ADMIN'}">
          <c:set var="hasAdmin" value="true"/>
          <tr>
            <td>${user.userId}</td>
            <td>${user.userName}</td>
            <td>${user.createdAt.toString().substring(0, 10)}</td>
            <td>
              <a href="/admin/user/view.do?userId=${user.userId}" class="btn btn-sm btn-outline-danger">상세</a>
            </td>
          </tr>
        </c:if>
      </c:forEach>
      <c:if test="${hasAdmin == 'false'}">
        <tr><td colspan="4" class="text-center text-muted">관리자 회원이 없습니다.</td></tr>
      </c:if>
      </tbody>
    </table>
  </div>

  <h6 class="fw-semibold text-primary mb-2">일반 회원 (ROLE_USER)</h6>
  <div class="table-responsive mb-4">
    <table class="table table-bordered table-hover align-middle">
      <thead class="table-primary">
      <tr>
        <th>아이디</th>
        <th>이름</th>
        <th>가입일</th>
        <th>상세</th>
      </tr>
      </thead>
      <tbody>
      <c:set var="hasUser" value="false"/>
      <c:forEach var="user" items="${users.content}">
        <c:if test="${user.userAuth.name() == 'ROLE_USER'}">
          <c:set var="hasUser" value="true"/>
          <tr>
            <td>${user.userId}</td>
            <td>${user.userName}</td>
            <td>${user.createdAt.toString().substring(0, 10)}</td>
            <td>
              <a href="/admin/user/view.do?userId=${user.userId}" class="btn btn-sm btn-outline-primary">상세</a>
            </td>
          </tr>
        </c:if>
      </c:forEach>
      <c:if test="${hasUser == 'false'}">
        <tr><td colspan="4" class="text-center text-muted">일반 회원이 없습니다.</td></tr>
      </c:if>
      </tbody>
    </table>
  </div>

  <c:set var="totalPages" value="${(users.totalCount + pageSize - 1) / pageSize}"/>
  <nav>
    <ul class="pagination justify-content-center">
      <li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">
        <a class="page-link" href="/admin/user/list.do?page=${currentPage - 1}">이전</a>
      </li>
      <c:forEach var="i" begin="1" end="${totalPages}">
        <li class="page-item ${i == currentPage ? 'active' : ''}">
          <a class="page-link" href="/admin/user/list.do?page=${i}">${i}</a>
        </li>
      </c:forEach>
      <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
        <a class="page-link" href="/admin/user/list.do?page=${currentPage + 1}">다음</a>
      </li>
    </ul>
  </nav>

</div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<jsp:include page="/WEB-INF/views/layout/admin_footer.jsp"/>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>
