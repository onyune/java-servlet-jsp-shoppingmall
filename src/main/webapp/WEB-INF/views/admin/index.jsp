<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="관리자 대시보드"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<jsp:include page="/WEB-INF/views/layout/admin_header.jsp"/>

<div class="container my-5">


<div class="d-flex justify-content-between align-items-center mb-4">
  <h4 class="fw-bold mb-0">대시보드</h4>
  <span class="text-muted small">관리자: <strong>${adminUser.userName}</strong></span>
</div>

<div class="row g-3 mb-5">
  <div class="col-md-3">
    <div class="card stat-card p-3">
      <div class="text-muted small mb-1">전체 회원 수</div>
      <div class="fs-4 fw-bold text-primary">${totalUserCount}<span class="fs-6 fw-normal text-muted"> 명</span></div>
      <a href="/admin/user/list.do" class="small text-decoration-none text-primary mt-1 d-block">회원 목록 보기 →</a>
    </div>
  </div>
  <div class="col-md-3">
    <div class="card stat-card p-3">
      <div class="text-muted small mb-1">전체 상품 수</div>
      <div class="fs-4 fw-bold text-success">${totalProductCount}<span class="fs-6 fw-normal text-muted"> 개</span></div>
      <a href="/admin/product/list.do" class="small text-decoration-none text-success mt-1 d-block">상품 목록 보기 →</a>
    </div>
  </div>
  <div class="col-md-3">
    <div class="card stat-card p-3">
      <div class="text-muted small mb-1">카테고리 수</div>
      <div class="fs-4 fw-bold text-warning">${totalCategoryCount}<span class="fs-6 fw-normal text-muted"> 개</span></div>
      <a href="/admin/category/list.do" class="small text-decoration-none text-warning mt-1 d-block">카테고리 관리 →</a>
    </div>
  </div>
  <div class="col-md-3">
    <div class="card stat-card p-3">
      <div class="text-muted small mb-1">전체 주문 수</div>
      <div class="fs-4 fw-bold text-danger">${totalOrderCount}<span class="fs-6 fw-normal text-muted"> 건</span></div>
      <a href="/admin/order/list.do" class="small text-decoration-none text-warning mt-1 d-block">주문 관리 →</a>
    </div>
  </div>
</div>

<h6 class="fw-bold mb-3 text-muted">빠른 바로가기</h6>
<div class="row g-3">
  <div class="col-md-4">
    <div class="card stat-card p-4 text-center h-100">
      <div class="fs-2 mb-2"></div>
      <div class="fw-semibold mb-1">상품 등록</div>
      <div class="text-muted small mb-3">새 상품을 등록합니다</div>
      <a href="/admin/product/register.do" class="btn btn-sm btn-outline-success">바로가기</a>
    </div>
  </div>
  <div class="col-md-4">
    <div class="card stat-card p-4 text-center h-100">
      <div class="fs-2 mb-2"></div>
      <div class="fw-semibold mb-1">카테고리 관리</div>
      <div class="text-muted small mb-3">카테고리를 등록 및 관리합니다</div>
      <a href="/admin/category/list.do" class="btn btn-sm btn-outline-warning">바로가기</a>
    </div>
  </div>
  <div class="col-md-4">
    <div class="card stat-card p-4 text-center h-100">
      <div class="fs-2 mb-2"></div>
      <div class="fw-semibold mb-1">회원 관리</div>
      <div class="text-muted small mb-3">가입 회원 목록을 확인합니다</div>
      <a href="/admin/user/list.do" class="btn btn-sm btn-outline-primary">바로가기</a>
    </div>
  </div>
  <div class="col-md-4">
    <div class="card stat-card p-4 text-center h-100">
      <div class="fs-2 mb-2"></div>
      <div class="fw-semibold mb-1">주문 관리</div>
      <div class="text-muted small mb-3">주문 목록을 확인합니다</div>
      <a href="/admin/order/list.do" class="btn btn-sm btn-outline-success">바로가기</a>
    </div>
  </div>
</div>
</div>

<jsp:include page="/WEB-INF/views/layout/admin_footer.jsp"/>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>
```

---

## layout 구조 정리
```
/WEB-INF/views/layout/
├── header.jsp        ← shop용
├── footer.jsp        ← shop용
├── admin_header.jsp  ← admin용 (sidebar 포함)
└── admin_footer.jsp  ← admin용