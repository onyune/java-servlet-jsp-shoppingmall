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

<form class="d-flex gap-2 mb-4" action="/index.do" method="get">
    <input type="text" class="form-control" name="keyword"
           value="${keyword}" placeholder="상품명 검색">
    <button type="submit" class="btn btn-primary">검색</button>
</form>

<c:if test="${empty keyword}">
    <div class="mb-3 d-flex flex-wrap gap-2">
        <a href="/index.do" class="btn btn-sm ${empty selectedCategoryId ? 'btn-dark' : 'btn-outline-dark'}">전체</a>
        <c:forEach var="category" items="${categoryList}">
            <a href="/index.do?categoryId=${category.categoryId}"
               class="btn btn-sm ${selectedCategoryId == category.categoryId ? 'btn-dark' : 'btn-outline-dark'}">
                    ${category.categoryName}
            </a>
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
                <a class="page-link"
                   href="/index.do?page=${currentPage - 1}&keyword=${keyword}&categoryId=${selectedCategoryId}">이전</a>
            </li>
            <c:forEach var="i" begin="1" end="${totalPages}">
                <li class="page-item ${i == currentPage ? 'active' : ''}">
                    <a class="page-link"
                       href="/index.do?page=${i}&keyword=${keyword}&categoryId=${selectedCategoryId}">${i}</a>
                </li>
            </c:forEach>
            <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
                <a class="page-link"
                   href="/index.do?page=${currentPage + 1}&keyword=${keyword}&categoryId=${selectedCategoryId}">다음</a>
            </li>
        </ul>
    </nav>
</c:if>