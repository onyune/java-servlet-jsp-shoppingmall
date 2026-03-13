<%--
  Created by IntelliJ IDEA.
  User: chosun-nhn16
  Date: 26. 3. 13.
  Time: 오전 9:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>주문 내역</title>
    <style>
      table { width: 100%; border-collapse: collapse; margin-top: 20px; }
      th, td { border: 1px solid #ddd; padding: 12px; text-align: center; }
      th { background-color: #f8f9fa; }
    </style>
</head>
<body>
  <div style="max-width: 800px; margin: auto; padding: 20px">
    <h2>📦 내 주문 내역</h2>
    <a href="/index.do" style="display: inline-block; padding: 8px 16px; font-size: 14px; color: #555; background-color: white; border: 1px solid #999; border-radius: 4px; text-decoration: none; transition: background-color 0.2s;"
       onmouseover="this.style.backgroundColor='#f0f0f0';" onmouseout="this.style.backgroundColor='white';">메인으로 돌아가기</a>
    <table>
      <thead>
        <tr>
          <th>주문번호</th>
          <th>주문일시</th>
          <th>총 결제금액</th>
          <th>사용 포인트</th>
          <th>적립 포인트</th>
          <th>상태</th>
        </tr>
      </thead>
      <tbody>
      <c:forEach var="order" items="${orderList}">
        <tr>
          <td><b>${order.orderId}</b></td>
          <td>${order.orderDate.toString().replace('T', ' ')}</td>
          <td style="color: blue; font-weight: bold;">${order.totalAmount}원</td>
          <td style="color: red;">-${order.usedPoint}P</td>
          <td style="color: green;">+${order.savedPoint}P</td>
          <td>${order.status}</td>
        </tr>
      </c:forEach>
        <c:if test="${empty orderList}">
          <tr>
            <td colspan="6" style="padding: 30px; color: gray;">주문 내역이 없습니다.</td>
          </tr>
        </c:if>
      </tbody>
    </table>
    <style>
      .pagination {
        display: inline-flex;
        border: 1px solid #dee2e6;
        border-radius: 4px;
        overflow: hidden;
      }

      .page-item {
        padding: 8px 16px;
        border-right: 1px solid #dee2e6;
        text-decoration: none;
        color: #007bff;
        background-color: #fff;
        font-size: 14px;
        transition: background-color 0.2s;
      }

      .page-item:hover {
        background-color: #adb5bd;
        color: #0056b3;
      }


      .page-item.active:hover {
        background-color: #0d6efd;
        color: white;
      }

      .page-item.disabled:hover {
        background-color: #fff;
        color: #6c757d;
      }

      .page-item:last-child {
        border-right: none;
      }

      .page-item.active {
        background-color: #0d6efd;
        color: white;
      }

      .page-item.disabled {
        color: #6c757d;
        pointer-events: none;
      }
    </style>
    <div style="text-align: center; margin-top: 20px;">
      <div class="pagination">

        <a href="/mypage/order/list.do?page=${currentPage - 1}"
           class="page-item ${currentPage == 1 ? 'disabled' : ''}">이전</a>
        <c:forEach var="i" begin="1" end="${totalPages}">
          <a href="/mypage/order/list.do?page=${i}"
             class="page-item ${i == currentPage ? 'active' : ''}">
              ${i}
          </a>
        </c:forEach>
        <a href="/mypage/order/list.do?page=${currentPage + 1}"
           class="page-item ${currentPage == totalPages ? 'disabled' : ''}">다음</a>
      </div>
    </div>
  </div>

</body>
</html>
