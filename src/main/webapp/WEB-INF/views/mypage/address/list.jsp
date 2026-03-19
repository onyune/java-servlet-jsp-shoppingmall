<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="pageTitle" value="주소 관리"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<div class="container my-5">

<div class="row">
  <div class="col-md-3">
    <jsp:include page="/WEB-INF/views/layout/mypage_sidebar.jsp">
      <jsp:param name="menu" value="home"/>
    </jsp:include>
  </div>

  <div class="col-md-9">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h5 class="fw-bold mb-0">주소 관리</h5>
      <a href="${pageContext.request.contextPath}/mypage/address/register.do"
         class="btn btn-dark btn-sm">+ 주소 추가</a>
    </div>

    <c:if test="${not empty errorMessage}">
      <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <c:choose>
      <c:when test="${empty addresses}">
        <div class="text-center text-muted py-5">
          <p>등록된 주소가 없습니다.</p>
          <a href="${pageContext.request.contextPath}/mypage/address/register.do"
             class="btn btn-outline-dark btn-sm">주소 추가하기</a>
        </div>
      </c:when>
      <c:otherwise>
        <ul class="list-group">
          <c:forEach var="address" items="${addresses}">
            <li class="list-group-item d-flex justify-content-between align-items-center">
              <span>📌 ${address.address}</span>
              <div>
                <a href="${pageContext.request.contextPath}/mypage/address/modify.do?addressId=${address.addressId}"
                   class="btn btn-outline-secondary btn-sm me-1">수정</a>
                <form action="${pageContext.request.contextPath}/mypage/address/delete.do"
                      method="post" style="display:inline;"
                      onsubmit="return confirm('정말 삭제하시겠습니까?')">
                  <input type="hidden" name="addressId" value="${address.addressId}">
                  <button type="submit" class="btn btn-outline-danger btn-sm">삭제</button>
                </form>
              </div>
            </li>
          </c:forEach>
        </ul>
      </c:otherwise>
    </c:choose>
  </div>
</div>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>