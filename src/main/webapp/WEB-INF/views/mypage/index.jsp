<%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<c:set var="pageTitle" value="마이페이지"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<div class="container my-5">


<div class="row">
<%--  <div class="col-md-3">--%>
<%--    <jsp:include page="/WEB-INF/views/mypage/sidebar.jsp">--%>
<%--      <jsp:param name="menu" value="home"/>--%>
<%--    </jsp:include>--%>
<%--  </div>--%>

  <div class="col-md-3">
    <jsp:include page="/WEB-INF/views/layout/mypage_sidebar.jsp">
      <jsp:param name="menu" value="home"/>
    </jsp:include>
  </div>


  <div class="col-md-9">
    <h4 class="mb-4 fw-bold">안녕하세요, ${user.userName}님!</h4>

    <div class="row g-3">
      <div class="col-sm-6">
        <div class="card text-center shadow-sm">
          <div class="card-body">
            <h6 class="card-title text-muted">보유 포인트</h6>
            <p class="card-text fs-4 fw-bold text-warning">
              <fmt:formatNumber value="${user.userPoint}" pattern="#,###"/>P
            </p>
          </div>
        </div>
      </div>
      <div class="col-sm-6">
        <div class="card text-center shadow-sm">
          <div class="card-body">
            <h6 class="card-title text-muted">바로가기</h6>
            <a href="${pageContext.request.contextPath}/mypage/address/list.do"
               class="btn btn-outline-dark btn-sm mt-1">주소 관리</a>
            <a href="${pageContext.request.contextPath}/mypage/order/list.do"
               class="btn btn-outline-dark btn-sm mt-1">주문 내역</a>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>
</div>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>