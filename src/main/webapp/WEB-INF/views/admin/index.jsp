<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>관리자 페이지</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body {
      background-color: #f8f9fa;
    }
    .sidebar {
      min-height: 100vh;
      background-color: #212529;
    }
    .sidebar a {
      color: #adb5bd;
      text-decoration: none;
      display: block;
      padding: 10px 20px;
      font-size: 0.9rem;
    }
    .sidebar a:hover,
    .sidebar a.active {
      color: #fff;
      background-color: #343a40;
    }
    .sidebar .menu-title {
      color: #6c757d;
      font-size: 0.75rem;
      text-transform: uppercase;
      letter-spacing: 0.08em;
      padding: 16px 20px 6px;
    }
    .stat-card {
      border: none;
      border-radius: 12px;
      box-shadow: 0 1px 4px rgba(0,0,0,0.08);
    }
  </style>
</head>
<body>
<div class="d-flex">

  <div class="sidebar d-flex flex-column" style="width: 220px; min-width: 220px;">
    <div class="py-4 px-4 border-bottom border-secondary">
      <span class="text-white fw-bold fs-5">관리자</span>
    </div>

    <nav class="mt-2 flex-grow-1">
      <a href="/admin/index.do" class="active">홈</a>

      <a href="/admin/category/list.do">카테고리 관리</a>
      <a href="/admin/product/list.do">상품 관리</a>

      <a href="/admin/user/list.do">회원 목록</a>
      <a href="/admin/order/list.do">주문 목록</a>
    </nav>

    <div class="p-3 border-top border-secondary">
      <a href="/logout.do" class="text-danger">로그아웃</a>
    </div>
  </div>

  <div class="flex-grow-1 p-4">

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
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
