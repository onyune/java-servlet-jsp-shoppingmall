<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle != null ? pageTitle : '관리자 페이지'}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .sidebar { min-height: 100vh; background-color: #212529; }
        .sidebar a { color: #adb5bd; text-decoration: none; display: block; padding: 10px 20px; font-size: 0.9rem; }
        .sidebar a:hover, .sidebar a.active { color: #fff; background-color: #343a40; }
        .sidebar .menu-title { color: #6c757d; font-size: 0.75rem; text-transform: uppercase; letter-spacing: 0.08em; padding: 16px 20px 6px; }
        .stat-card { border: none; border-radius: 12px; box-shadow: 0 1px 4px rgba(0,0,0,0.08); }
    </style>
</head>
<body>
<div class="d-flex">
    <div class="sidebar d-flex flex-column" style="width: 220px; min-width: 220px;">
        <div class="py-4 px-4 border-bottom border-secondary">
            <span class="text-white fw-bold fs-5">관리자</span>
        </div>
        <nav class="mt-2 flex-grow-1">
            <a href="/admin/index.do">홈</a>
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