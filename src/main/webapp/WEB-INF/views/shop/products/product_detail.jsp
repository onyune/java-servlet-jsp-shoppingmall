<%--
  Created by IntelliJ IDEA.
  User: chosun-nhn16
  Date: 26. 3. 11.
  Time: 오후 5:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container mt-5 mb-5">
    <div class="row">
        <div class="col-md-6 text-center">
            <img src="${empty product.productImage ? '/resources/no-image.png' : product.productImage}"
                 class="img-fluid rounded shadow-sm"
                 alt="${product.productName}"
                 style="max-height: 500px; object-fit: cover;">
        </div>

        <div class="col-md-6">
            <h2 class="display-5 fw-bold mb-3">${product.productName}</h2>
            <hr>

            <div class="mb-4">
                <p class="fs-3 text-danger fw-bold mb-1">${product.productPrice}원</p>
                <p class="text-muted">남은 수량: ${product.productStock}개</p>
            </div>

            <div class="d-grid gap-2 mt-5">
                <form action="/cart/add.do" method="post" class="d-flex w-100">
                    <input type="hidden" name="productId" value="${product.productId}">

                    <input type="number" name="quantity" value="1" min="1" max="${product.productStock}"
                           class="form-control me-2"
                           style="width: 80px;" title="수량">
                    <button type="submit" class="btn btn-dark btn-lg flex-grow-1">
                        🛒 장바구니 담기
                    </button>
                </form>


                <div class="d-flex justify-content-between mt-2">
                    <a href="${pageContext.request.contextPath}/index.do"
                       class="btn btn-outline-secondary btn-lg w-100 me-1">
                        목록으로
                    </a>
                    <c:if test="${sessionScope.user.userAuth == 'ROLE_ADMIN'}">
                    <a href="/admin/product/update.do?productId=${product.productId}"
                       class="btn btn-warning btn-lg w-100 mx-1">
                        ✏️ 수정하기
                    </a>

                    <form action="/admin/product/delete.do" method="post" class="w-100 ms-1"
                          onsubmit="return confirm('정말 삭제하시겠어요 ?');">
                        <input type="hidden" name="productId" value="${product.productId}">
                        <button type="submit" class="btn btn-danger btn-lg w-100">
                            🗑️ 삭제하기
                        </button>
                    </form>

                    </c:if>



                </div>
            </div>
        </div>
    </div>
</div>

<script>
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('error') === 'duplicate_cart') {
        alert('🛒 이미 장바구니에 담긴 상품입니다!\n장바구니에서 수량을 변경해 주세요.');
    }
</script>
