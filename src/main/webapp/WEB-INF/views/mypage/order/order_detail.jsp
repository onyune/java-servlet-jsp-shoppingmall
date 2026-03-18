<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>주문 상세 내역</title>
    <style>
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: center; vertical-align: middle; }
        th { background-color: #f8f9fa; }

        .pagination { display: inline-flex; border: 1px solid #dee2e6; border-radius: 4px; overflow: hidden; }
        .page-item { padding: 8px 16px; border-right: 1px solid #dee2e6; text-decoration: none; color: #007bff; background-color: #fff; font-size: 14px; transition: background-color 0.2s; }
        .page-item:hover { background-color: #adb5bd; color: #0056b3; }
        .page-item.active { background-color: #0d6efd; color: white; border-color: #0d6efd; }
        .page-item.disabled { color: #6c757d; pointer-events: none; background-color: #f8f9fa; }
        .page-item:last-child { border-right: none; }

        .product-img { width: 60px; height: 60px; object-fit: cover; border-radius: 4px; border: 1px solid #ddd; }
    </style>
</head>
<body>
<div style="max-width: 800px; margin: auto; padding: 20px">
    <h2>🔍 주문 상세 내역 (주문번호: ${param.order_id})</h2>

    <div style="margin-bottom: 20px; text-align: right;">
        <a href="/mypage/order/list.do" style="display: inline-block; padding: 8px 16px; font-size: 14px; color: #555; background-color: white; border: 1px solid #999; border-radius: 4px; text-decoration: none; transition: background-color 0.2s;"
           onmouseover="this.style.backgroundColor='#f0f0f0';" onmouseout="this.style.backgroundColor='white';">목록으로 돌아가기</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>이미지</th>
            <th>상품명</th>
            <th>단가</th>
            <th>수량</th>
            <th>합계</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${orderDetails}">
            <tr>
                <td>
                    <img src="${empty item.productImage ? '/resources/no-image.png' : item.productImage}"
                         alt="${item.productName}"
                         class="product-img">
                </td>
                <td style="text-align: left; font-weight: bold;">
                        ${item.productName} <br>
                    <span style="font-size: 12px; color: gray; font-weight: normal;">(상품번호: ${item.productId})</span>
                </td>
                <td>${item.productPrice}원</td>
                <td>${item.quantity}개</td>
                <td style="color: blue; font-weight: bold;">
                        ${item.productPrice * item.quantity}원
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty orderDetails}"><%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" %>
            <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

            <c:set var="pageTitle" value="주문 상세 내역"/>

            <jsp:include page="/WEB-INF/views/layout/header.jsp"/>

            <style>
                table { width: 100%; border-collapse: collapse; margin-top: 20px; }
                th, td { border: 1px solid #ddd; padding: 12px; text-align: center; vertical-align: middle; }
                th { background-color: #f8f9fa; }
                .pagination { display: inline-flex; border: 1px solid #dee2e6; border-radius: 4px; overflow: hidden; }
                .page-item { padding: 8px 16px; border-right: 1px solid #dee2e6; text-decoration: none; color: #007bff; background-color: #fff; font-size: 14px; transition: background-color 0.2s; }
                .page-item:hover { background-color: #adb5bd; color: #0056b3; }
                .page-item.active { background-color: #0d6efd; color: white; border-color: #0d6efd; }
                .page-item.disabled { color: #6c757d; pointer-events: none; background-color: #f8f9fa; }
                .page-item:last-child { border-right: none; }
                .product-img { width: 60px; height: 60px; object-fit: cover; border-radius: 4px; border: 1px solid #ddd; }
            </style>

            <div style="max-width: 800px; margin: auto; padding: 20px">
                <h2>🔍 주문 상세 내역 (주문번호: ${param.order_id})</h2>

                <div style="margin-bottom: 20px; text-align: right;">
                    <a href="/mypage/order/list.do"
                       style="display: inline-block; padding: 8px 16px; font-size: 14px; color: #555; background-color: white; border: 1px solid #999; border-radius: 4px; text-decoration: none;"
                       onmouseover="this.style.backgroundColor='#f0f0f0';"
                       onmouseout="this.style.backgroundColor='white';">목록으로 돌아가기</a>
                </div>

                <table>
                    <thead>
                    <tr>
                        <th>이미지</th>
                        <th>상품명</th>
                        <th>단가</th>
                        <th>수량</th>
                        <th>합계</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="item" items="${orderDetails}">
                        <tr>
                            <td>
                                <img src="${empty item.productImage ? '/resources/no-image.png' : item.productImage}"
                                     alt="${item.productName}" class="product-img">
                            </td>
                            <td style="text-align: left; font-weight: bold;">
                                    ${item.productName}<br>
                                <span style="font-size: 12px; color: gray; font-weight: normal;">(상품번호: ${item.productId})</span>
                            </td>
                            <td>${item.productPrice}원</td>
                            <td>${item.quantity}개</td>
                            <td style="color: blue; font-weight: bold;">${item.productPrice * item.quantity}원</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty orderDetails}">
                        <tr>
                            <td colspan="5" style="padding: 30px; color: gray;">상세 주문 내역이 없습니다.</td>
                        </tr>
                    </c:if>
                    </tbody>
                </table>

                <c:if test="${totalPages > 0}">
                    <div style="text-align: center; margin-top: 20px;">
                        <div class="pagination">
                            <a href="/mypage/order/order_detail.do?order_id=${param.order_id}&page=${currentPage - 1}"
                               class="page-item ${currentPage <= 1 ? 'disabled' : ''}">이전</a>
                            <c:forEach var="i" begin="1" end="${totalPages}">
                                <a href="/mypage/order/order_detail.do?order_id=${param.order_id}&page=${i}"
                                   class="page-item ${i == currentPage ? 'active' : ''}">${i}</a>
                            </c:forEach>
                            <a href="/mypage/order/order_detail.do?order_id=${param.order_id}&page=${currentPage + 1}"
                               class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">다음</a>
                        </div>
                    </div>
                </c:if>
            </div>

            <jsp:include page="/WEB-INF/views/layout/footer.jsp"/>
            <tr>
                <td colspan="5" style="padding: 30px; color: gray;">상세 주문 내역이 없습니다.</td>
            </tr>
        </c:if>
        </tbody>
    </table>

    <c:if test="${totalPages > 0}">
        <div style="text-align: center; margin-top: 20px;">
            <div class="pagination">
                <a href="/mypage/order/order_detail.do?order_id=${param.order_id}&page=${currentPage - 1}"
                   class="page-item ${currentPage <= 1 ? 'disabled' : ''}">이전</a>

                <c:forEach var="i" begin="1" end="${totalPages}">
                    <a href="/mypage/order/order_detail.do?order_id=${param.order_id}&page=${i}"
                       class="page-item ${i == currentPage ? 'active' : ''}">
                            ${i}
                    </a>
                </c:forEach>

                <a href="/mypage/order/order_detail.do?order_id=${param.order_id}&page=${currentPage + 1}"
                   class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">다음</a>
            </div>
        </div>
    </c:if>
</div>
</body>
</html>