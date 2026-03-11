<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="list-group mb-4">
  <span class="list-group-item list-group-item-dark fw-bold">마이페이지</span>
  <a href="${pageContext.request.contextPath}/mypage/info.do"
     class="list-group-item list-group-item-action ${param.menu eq 'info' ? 'active' : ''}">회원 정보 수정</a>
  <a href="${pageContext.request.contextPath}/mypage/order/list.do"
     class="list-group-item list-group-item-action ${param.menu eq 'order' ? 'active' : ''}">주문 내역</a>
  <a href="${pageContext.request.contextPath}/mypage/point/list.do"
     class="list-group-item list-group-item-action ${param.menu eq 'point' ? 'active' : ''}">포인트 내역</a>
  <a href="${pageContext.request.contextPath}/mypage/address/list.do"
     class="list-group-item list-group-item-action ${param.menu eq 'address' ? 'active' : ''}">주소 관리</a>
</div>