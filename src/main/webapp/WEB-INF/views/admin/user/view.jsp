<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="pageTitle" value="주문 내역 관리"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<jsp:include page="/WEB-INF/views/layout/admin_header.jsp"/>
<div class="container py-4" style="max-width: 600px;">

  <div class="d-flex align-items-center gap-3 mb-4">
    <a href="/admin/user/list.do" class="btn btn-sm btn-outline-secondary">← 목록</a>
    <h4 class="fw-bold mb-0">회원 상세</h4>
  </div>

  <div class="card border-0 shadow-sm">
    <div class="card-body p-4">

      <%-- 권한 뱃지 --%>
      <div class="mb-3">
        <c:choose>
          <c:when test="${user.userAuth.name() == 'ROLE_ADMIN'}">
            <span class="badge bg-danger">ROLE_ADMIN</span>
          </c:when>
          <c:otherwise>
            <span class="badge bg-primary">ROLE_USER</span>
          </c:otherwise>
        </c:choose>
      </div>

      <table class="table table-borderless mb-0">
        <tbody>
        <tr>
          <th class="text-muted fw-normal" style="width: 140px;">아이디</th>
          <td class="fw-semibold">${user.userId}</td>
        </tr>
        <tr>
          <th class="text-muted fw-normal">이름</th>
          <td>${user.userName}</td>
        </tr>
        <tr>
          <th class="text-muted fw-normal">생년월일</th>
          <td>${user.userBirth}</td>
        </tr>
        <tr>
          <th class="text-muted fw-normal">보유 포인트</th>
          <td>
            <fmt:formatNumber value="${user.userPoint}" pattern="#,###"/> P
          </td>
        </tr>
        <tr>
          <th class="text-muted fw-normal">가입일</th>
          <td>${user.createdAt.toString().substring(0, 10)}</td>
        </tr>
        <tr>
          <th class="text-muted fw-normal">마지막 로그인</th>
          <td>
            <c:choose>
              <c:when test="${not empty user.latestLoginAt}">
                ${user.latestLoginAt.toString().substring(0, 16).replace('T', ' ')}
              </c:when>
              <c:otherwise><span class="text-muted">-</span></c:otherwise>
            </c:choose>
          </td>
        </tr>
        </tbody>
      </table>

    </div>
  </div>

</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<jsp:include page="/WEB-INF/views/layout/admin_footer.jsp"/>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>
