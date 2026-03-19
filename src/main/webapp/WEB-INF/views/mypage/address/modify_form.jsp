<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="pageTitle" value="주소 관리"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<div class="container my-5">

<div class="row">
  <div class="col-md-3">
    <jsp:include page="/WEB-INF/views/mypage/sidebar.jsp">
      <jsp:param name="menu" value="address"/>
    </jsp:include>
  </div>

  <div class="col-md-9">
    <h5 class="fw-bold mb-4">📍 주소 수정</h5>

    <c:if test="${not empty errorMessage}">
      <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/mypage/address/modify.do" method="post">
      <input type="hidden" name="addressId" value="${address.addressId}">
      <div class="mb-3">
        <label for="address" class="form-label fw-bold">주소</label>
        <input type="text" class="form-control" id="address" name="address"
               value="${address.address}" required>
      </div>
      <div class="d-flex gap-2">
        <button type="submit" class="btn btn-dark">수정</button>
        <a href="${pageContext.request.contextPath}/mypage/address/list.do"
           class="btn btn-outline-secondary">취소</a>
      </div>
    </form>
  </div>
</div>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>