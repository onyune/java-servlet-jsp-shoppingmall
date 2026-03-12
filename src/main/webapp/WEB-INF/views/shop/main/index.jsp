<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:if test="${not empty recentProducts}">
    <h5>최근 본 상품</h5>
    <div class="row row-cols-5">
        <c:forEach var="product" items="${recentProducts}">
            <div class="col">
                <a href="/product/detail.do?productId=${product.productId}">
                    <img src="${product.productImage}" width="100%" alt="${product.productName}">
                    <p>${product.productName}</p>
                    <p>${product.productPrice}원</p>
                </a>
            </div>
        </c:forEach>
    </div>
</c:if>

<div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 g-3">
    <c:forEach var="product" items="${productList}">
        <div class="col">
            <div class="card shadow-sm">
                <img src="${pageContext.request.contextPath}${product.productImage}"
                     class="card-img-top" width="100%" height="225" alt="${product.productName}">
                <div class="card-body">
                    <h5 class="card-title">${product.productName}</h5>
                    <p class="card-text">${product.productPrice}원</p>
                    <div class="d-flex justify-content-between align-items-center">
                        <div class="btn-group">
                            <a href="/product/detail.do?productId=${product.productId}" class="btn btn-sm btn-outline-secondary">상세보기</a>
                        </div>
                        <small class="text-muted">${product.productPrice}원</small>
                    </div>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<c:if test="${totalPages > 1}">
    <nav class="mt-3">
        <ul class="pagination justify-content-center">
            <li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">
                <a class="page-link" href="/index.do?page=${currentPage - 1}">이전</a>
            </li>
            <c:forEach var="i" begin="1" end="${totalPages}">
                <li class="page-item ${i == currentPage ? 'active' : ''}">
                    <a class="page-link" href="/index.do?page=${i}">${i}</a>
                </li>
            </c:forEach>
            <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
                <a class="page-link" href="/index.do?page=${currentPage + 1}">다음</a>
            </li>
        </ul>
    </nav>
</c:if>