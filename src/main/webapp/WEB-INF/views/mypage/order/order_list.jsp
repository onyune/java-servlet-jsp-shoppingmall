<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>주문 내역</title>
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
    </style>
</head>
<body>
<div style="max-width: 800px; margin: auto; padding: 20px">
    <h2>주문 내역</h2>

    <div style="margin-bottom: 20px; text-align: right;">
        <a href="/mypage/order/list.do" style="display: inline-block; padding: 8px 16px; font-size: 14px; color: #555; background-color: white; border: 1px solid #999; border-radius: 4px; text-decoration: none; transition: background-color 0.2s;"
           onmouseover="this.style.backgroundColor='#f0f0f0';" onmouseout="this.style.backgroundColor='white';">메인으로 돌아가기</a>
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
                    <tr class="clickable-row" onclick="location.href='/mypage/order/order_detail.do?order_id=${order.orderId}'">
                        <td>
                            <b style="color: #007bff;">${order.orderId}</b>
                        </td>
                        <td>${order.orderDate}</td>
                        <td style="color: blue; font-weight: bold;">${order.totalAmount}원</td>
                        <td style="color: red;">-${order.usedPoint}P</td>
                        <td style="color: green;">+${order.savedPoint}P</td>
                        <td>${order.status}</td>
                        <td>${order.userId}</td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="6" style="padding: 30px; color: gray;">주문 내역이 없습니다.</td>
                </tr>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>

    <c:if test="${totalPages > 0}">
        <div style="text-align: center; margin-top: 20px;">
            <div class="pagination">

                <c:choose>
                    <c:when test="${currentPage <= 1}">
                        <a href="#" class="page-item disabled" onclick="return false;">이전</a>
                    </c:when>
                    <c:otherwise>
                        <a href="/mypage/order/list.do?page=${currentPage - 1}" class="page-item">이전</a>
                    </c:otherwise>
                </c:choose>

                <c:forEach var="i" begin="1" end="${totalPages}">
                    <a href="/mypage/order/list.do?page=${i}"
                       class="page-item ${i == currentPage ? 'active' : ''}">
                            ${i}
                    </a>
                </c:forEach>

                <c:choose>
                    <c:when test="${currentPage >= totalPages}">
                        <a href="#" class="page-item disabled" onclick="return false;">다음</a>
                    </c:when>
                    <c:otherwise>
                        <a href="/mypage/order/list.do?page=${currentPage + 1}" class="page-item">다음</a>
                    </c:otherwise>
                </c:choose>

            </div>
        </div>
    </c:if>
</div>
<script>
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('error') === 'unauthorized') {
        alert('본인의 주문 내역만 확인할 수 있습니다.');

        window.history.replaceState({}, document.title, window.location.pathname);
    }
</script>
</body>
</html>