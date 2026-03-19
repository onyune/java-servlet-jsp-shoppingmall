<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="pageTitle" value="NHN 아카데미 쇼핑몰"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<div class="container my-5">

<style>
    /* 🌟 대표님의 오리지널 애니메이션 감성 그대로 유지! */
    #recent-products-section .card {
        transition: all 0.3s ease-in-out;
        box-shadow: 0 2px 5px rgba(0, 0, 0, 0.05);
    }

    #recent-products-section .card:hover {
        transform: translateY(-10px);
        box-shadow: 0 15px 30px rgba(0,0,0,0.1);
        border-color: #0d6efd;
    }
</style>

<c:if test="${not empty recentProducts}">
    <div id="recent-products-section">
        <h5 class="mt-4 mb-3 fw-bold fs-6"> 최근 본 상품</h5>
        <div class="row row-cols-3 row-cols-md-5 row-cols-lg-6 g-3">
            <c:forEach var="product" items="${recentProducts}">
                <div class="col">
                    <a href="/product/detail.do?productId=${product.productId}" class="text-decoration-none text-dark">
                        <div class="card h-100 shadow-sm border-0 bg-light">
                            <img src="${pageContext.request.contextPath}${not empty product.productImage ? product.productImage : '/resources/no-image.png'}"
                                 onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/resources/no-image.png';"
                                 class="card-img-top rounded-top"
                                 style="height: 120px; object-fit: contain; padding: 5px;"
                                 alt="${product.productName}">
                            <div class="card-body p-2 text-center">
                                <h6 class="card-title text-truncate mb-1" style="font-size: 0.8rem;">
                                        ${product.productName}
                                </h6>
                                <p class="card-text fw-bold text-primary mb-0" style="font-size: 0.9rem;">
                                        ${product.productPrice}원
                                </p>
                            </div>
                        </div>
                    </a>
                </div>
            </c:forEach>
        </div>
    </div>
</c:if>

<form class="d-flex gap-2 mb-4 mt-4" action="/index.do" method="get">
    <input type="text" class="form-control" name="keyword"
           value="${keyword}" placeholder="상품명 검색">
    <button type="submit" class="btn btn-primary">검색</button>
</form>

<c:if test="${empty keyword}">
    <div class="mb-4 d-flex flex-wrap gap-2">
        <a href="/index.do" class="btn btn-sm ${empty selectedCategoryId ? 'btn-dark' : 'btn-outline-dark'}">전체</a>
        <c:forEach var="category" items="${categoryList}">
            <a href="/index.do?categoryId=${category.categoryId}"
               class="btn btn-sm ${selectedCategoryId == category.categoryId ? 'btn-dark' : 'btn-outline-dark'}">
                    ${category.categoryName}
            </a>
        </c:forEach>
    </div>
</c:if>

<div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 g-4">
    <c:forEach var="product" items="${productList}">
        <div class="col">
            <div class="card h-100 product-card shadow-sm position-relative">

                <span class="position-absolute top-0 start-0 badge rounded-pill bg-danger m-2" style="z-index: 1; font-size: 0.7rem;">
                    NEW
                </span>

                <div style="background-color: #fcfcfc; overflow: hidden; border-radius: 6px 6px 0 0;">
                    <img src="${pageContext.request.contextPath}${not empty product.productImage ? product.productImage : '/resources/no-image.png'}"
                         onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/resources/no-image.png';"
                         class="card-img-top"
                         style="height: 140px; object-fit: contain; padding: 10px;"
                         alt="${product.productName}">
                </div>

                <div class="card-body d-flex flex-column p-3">
                    <p class="text-muted mb-1" style="font-size: 0.7rem;">NHN Academy Shop</p>

                    <h6 class="card-title text-truncate fw-bold mb-2" style="font-size: 0.95rem;">
                            ${product.productName}
                    </h6>

                    <div class="mt-auto d-flex justify-content-between align-items-center">
                        <span class="fw-bold text-dark" style="font-size: 1.1rem;">${product.productPrice}원</span>
                        <i class="bi bi-cart-plus text-primary" style="font-size: 1.2rem;"></i>
                    </div>

                    <div class="mt-3">
                        <a href="/product/detail.do?productId=${product.productId}"
                           class="btn btn-sm btn-primary w-100 rounded-pill">상세보기</a>
                    </div>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<c:if test="${totalPages > 1}">
    <nav class="mt-4">
        <ul class="pagination justify-content-center pagination-sm">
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
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>