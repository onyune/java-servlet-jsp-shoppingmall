<%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="주문 내역 관리"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<jsp:include page="/WEB-INF/views/layout/admin_header.jsp"/>

<div class="container my-5">


<style>
  table { width: 100%; border-collapse: collapse; margin-top: 20px; }
  th, td { border: 1px solid #ddd; padding: 12px; text-align: center; vertical-align: middle; }
  th { background-color: #f8f9fa; }
  .clickable-row { cursor: pointer; transition: background-color 0.2s; }
  .clickable-row:hover { background-color: #e9ecef; }
  .pagination { display: inline-flex; border: 1px solid #dee2e6; border-radius: 4px; overflow: hidden; }
  .page-item { padding: 8px 16px; border-right: 1px solid #dee2e6; text-decoration: none; color: #007bff; background-color: #fff; font-size: 14px; transition: background-color 0.2s; }
  .page-item:hover { background-color: #adb5bd; color: #0056b3; }
  .page-item.active { background-color: #0d6efd; color: white; border-color: #0d6efd; }
  .page-item.disabled { color: #6c757d; pointer-events: none; background-color: #f8f9fa; }
  .page-item:last-child { border-right: none; }
  .search-box { display: flex; gap: 10px; justify-content: flex-start; margin-bottom: 20px; }
  .search-box select, .search-box input { padding: 8px; border: 1px solid #ccc; border-radius: 4px; }
  .search-box button { padding: 8px 16px; background-color: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }
  .search-box button:hover { background-color: #0056b3; }
</style>

<div style="max-width: 900px; margin: auto; padding: 20px">
  <h2>📋 전체 주문 관리 (관리자)</h2>

  <div style="display: flex; justify-content: space-between; align-items: flex-end;">
    <form action="/admin/order/list.do" method="get" class="search-box" style="margin: 0;">
      <select name="searchType">
        <option value="orderId" ${searchType == 'orderId' ? 'selected' : ''}>주문번호</option>
        <option value="userId" ${searchType == 'userId' ? 'selected' : ''}>유저 ID</option>
        <option value="totalAmount" ${searchType == 'totalAmount' ? 'selected' : ''}>결제금액 (이상)</option>
      </select>
      <input type="text" name="keyword" value="${keyword}" placeholder="검색어를 입력하세요">
      <button type="submit">검색</button>
      <c:if test="${not empty keyword}">
        <a href="/admin/order/list.do" style="margin-left: 10px; line-height: 35px; color: gray; text-decoration: none;">초기화</a>
      </c:if>
    </form>
    <a href="/admin/index.do" style="display: inline-block; padding: 8px 16px; font-size: 14px; color: #555; background-color: white; border: 1px solid #999; border-radius: 4px; text-decoration: none;">메인으로 돌아가기</a>
  </div>

  <table>
    <thead>
    <tr>
      <th>주문번호</th>
      <th>주문일시</th>
      <th>총 결제금액</th>
      <th>사용 포인트</th>
      <th>적립 포인트</th>
      <th>상태</th>
      <th>유저</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
      <c:when test="${not empty orderList}">
        <c:forEach var="order" items="${orderList}">
          <tr class="clickable-row" onclick="location.href='/admin/order/order_detail.do?order_id=${order.orderId}'">
            <td><b style="color: #007bff;">${order.orderId}</b></td>
            <td>${order.orderDate}</td>
            <td style="color: blue; font-weight: bold;">${order.totalAmount}원</td>
            <td style="color: red;">-${order.usedPoint}P</td>
            <td style="color: green;">+${order.savedPoint}P</td>
            <td>${order.status}</td>
            <td><b>${order.userId}</b></td>
          </tr>
        </c:forEach>
      </c:when>
      <c:otherwise>
        <tr>
          <td colspan="7" style="padding: 30px; color: gray;">검색 조건에 맞는 주문 내역이 없습니다.</td>
        </tr>
      </c:otherwise>
    </c:choose>
    </tbody>
  </table>

  <c:set var="query" value=""/>
  <c:if test="${not empty keyword}">
    <c:set var="query" value="&searchType=${searchType}&keyword=${keyword}"/>
  </c:if>

  <c:if test="${totalPages > 0}">
    <div style="text-align: center; margin-top: 20px;">
      <div class="pagination">
        <c:choose>
          <c:when test="${currentPage <= 1}">
            <a href="#" class="page-item disabled" onclick="return false;">이전</a>
          </c:when>
          <c:otherwise>
            <a href="/admin/order/list.do?page=${currentPage - 1}${query}" class="page-item">이전</a>
          </c:otherwise>
        </c:choose>

        <c:forEach var="i" begin="1" end="${totalPages}">
          <a href="/admin/order/list.do?page=${i}${query}"
             class="page-item ${i == currentPage ? 'active' : ''}">${i}</a>
        </c:forEach>

        <c:choose>
          <c:when test="${currentPage >= totalPages}">
            <a href="#" class="page-item disabled" onclick="return false;">다음</a>
          </c:when>
          <c:otherwise>
            <a href="/admin/order/list.do?page=${currentPage + 1}${query}" class="page-item">다음</a>
          </c:otherwise>
        </c:choose>
      </div>
    </div>
  </c:if>
</div>
</div>


<jsp:include page="/WEB-INF/views/layout/admin_footer.jsp"/>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>