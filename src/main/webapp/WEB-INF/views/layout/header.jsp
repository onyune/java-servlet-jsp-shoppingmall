<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    <title>${pageTitle != null ? pageTitle : 'nhn아카데미 shopping mall'}</title></head>
<body>
<div class="mainContainer">
    <header class="p-3 bg-dark text-white">
        <div class="container">
            <div class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
                <a href="/" class="d-flex align-items-center mb-2 mb-lg-0 text-white text-decoration-none">
                    <svg class="bi me-2" width="40" height="32" role="img" aria-label="Bootstrap">
                        <use xlink:href="#bootstrap"></use>
                    </svg>
                </a>
                <ul class="nav col-12 col-lg-auto me-lg-auto mb-2 justify-content-center mb-md-0">
                    <li><a href="/index.do" class="nav-link px-2 text-secondary">Home</a></li>
                    <c:if test="${not empty sessionScope.user}">
                        <li><a href="${pageContext.request.contextPath}/mypage/index.do" class="nav-link px-2 text-white">마이페이지</a></li>
                    </c:if>
                    <c:if test="${sessionScope.user.userAuth eq 'ROLE_ADMIN'}">
                        <li><a href="${pageContext.request.contextPath}/admin/index.do" class="nav-link px-2 text-warning">관리자</a></li>
                    </c:if>
                </ul>
                <form class="col-12 col-lg-auto mb-3 mb-lg-0 me-lg-3">
                    <input type="search" class="form-control form-control-dark" placeholder="Search..." aria-label="Search">
                </form>
                <div class="text-end">
                    <a href="${pageContext.request.contextPath}/cart/list.do" class="btn btn-warning me-3 position-relative">
                        🛒 장바구니
                        <c:if test="${not empty sessionScope.cart and fn:length(sessionScope.cart) > 0}">
                            <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                                    ${fn:length(sessionScope.cart)}
                            </span>
                        </c:if>
                    </a>
                    <c:choose>
                        <c:when test="${not empty sessionScope.user}">
                            <span class="text-white me-3 fw-bold">${sessionScope.user.userName}님 환영합니다!</span>
                            <form action="${pageContext.request.contextPath}/logout.do" method="get" style="display:inline;">
                                <button type="submit" class="btn btn-outline-light me-2">로그아웃</button>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <a class="btn btn-outline-light me-2" href="${pageContext.request.contextPath}/login.do">로그인</a>
                            <a class="btn btn-warning" href="${pageContext.request.contextPath}/signup.do">회원가입</a>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </header>
    <main>