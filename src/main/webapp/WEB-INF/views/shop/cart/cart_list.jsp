<%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="pageTitle" value="장바구니"/>
<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<style>
    .cart-page {
        max-width: 960px;
        margin: 40px auto;
        padding: 0 20px 80px;
    }
    .cart-page h2 {
        font-size: 22px;
        font-weight: 700;
        margin-bottom: 6px;
        color: #212529;
    }
    .cart-count {
        font-size: 13px;
        color: #868e96;
        margin-bottom: 28px;
    }

    .cart-item {
        display: flex;
        align-items: center;
        gap: 20px;
        padding: 20px 0;
        border-bottom: 1px solid #f1f3f5;
    }
    .cart-item:first-child { border-top: 2px solid #212529; }
    .cart-item img {
        width: 90px;
        height: 90px;
        object-fit: cover;
        border-radius: 8px;
        border: 1px solid #e9ecef;
        flex-shrink: 0;
    }
    .cart-item-info { flex: 1; min-width: 0; }
    .cart-item-name {
        font-size: 15px;
        font-weight: 600;
        color: #212529;
        margin-bottom: 6px;
        white-space: nowrap;
        overflow: hidden;
        text-overflow: ellipsis;
    }
    .cart-item-price {
        font-size: 13px;
        color: #868e96;
    }

    .qty-control {
        display: flex;
        align-items: center;
        gap: 0;
        border: 1px solid #dee2e6;
        border-radius: 6px;
        overflow: hidden;
        flex-shrink: 0;
    }
    .qty-btn {
        width: 34px;
        height: 34px;
        background: #f8f9fa;
        border: none;
        font-size: 16px;
        cursor: pointer;
        color: #495057;
        display: flex;
        align-items: center;
        justify-content: center;
        transition: background 0.12s;
        flex-shrink: 0;
    }
    .qty-btn:hover { background: #e9ecef; }
    .qty-btn:disabled { color: #ced4da; cursor: default; background: #f8f9fa; }
    .qty-num {
        width: 40px;
        height: 34px;
        text-align: center;
        border: none;
        border-left: 1px solid #dee2e6;
        border-right: 1px solid #dee2e6;
        font-size: 14px;
        font-weight: 600;
        color: #212529;
        background: #fff;
        -moz-appearance: textfield;
    }
    .qty-num::-webkit-outer-spin-button,
    .qty-num::-webkit-inner-spin-button { -webkit-appearance: none; }

    .cart-item-subtotal {
        font-size: 15px;
        font-weight: 700;
        color: #212529;
        min-width: 90px;
        text-align: right;
        flex-shrink: 0;
    }

    .btn-delete {
        width: 30px;
        height: 30px;
        background: none;
        border: none;
        cursor: pointer;
        color: #adb5bd;
        font-size: 18px;
        display: flex;
        align-items: center;
        justify-content: center;
        border-radius: 50%;
        transition: color 0.12s, background 0.12s;
        flex-shrink: 0;
    }
    .btn-delete:hover { color: #e03131; background: #fff5f5; }

    .cart-empty {
        text-align: center;
        padding: 80px 0;
        color: #868e96;
    }
    .cart-empty .empty-icon { font-size: 52px; margin-bottom: 16px; }
    .cart-empty p { font-size: 16px; margin-bottom: 24px; }


    .cart-summary {
        margin-top: 30px;
        display: flex;
        justify-content: flex-end;
        align-items: center;
        gap: 24px;
        padding: 20px 0;
        border-top: 2px solid #212529;
    }
    .summary-total {
        font-size: 18px;
        font-weight: 700;
        color: #212529;
    }
    .summary-total span {
        color: #0d6efd;
        font-size: 22px;
    }
    .btn-order {
        padding: 13px 36px;
        font-size: 15px;
        font-weight: 700;
        background-color: #0d6efd;
        color: white;
        border-radius: 8px;
        text-decoration: none;
        transition: background 0.15s;
        white-space: nowrap;
    }
    .btn-order:hover { background-color: #0b5ed7; color: white; }

    #error-toast {
        position: fixed;
        top: -100px;
        left: 50%;
        transform: translateX(-50%);
        background-color: #fa5252;
        color: white;
        padding: 14px 28px;
        border-radius: 8px;
        box-shadow: 0 4px 16px rgba(0,0,0,0.18);
        font-weight: 600;
        font-size: 15px;
        z-index: 9999;
        transition: top 0.45s cubic-bezier(0.68, -0.55, 0.265, 1.55);
        white-space: nowrap;
    }
    #error-toast.show { top: 40px; }


    .updating { opacity: 0.5; pointer-events: none; }
</style>

<c:if test="${not empty errorMessage}">
    <div id="error-toast">${errorMessage}</div>
    <script>
        document.addEventListener("DOMContentLoaded", function () {
            var t = document.getElementById("error-toast");
            setTimeout(function () { t.classList.add("show"); }, 100);
            setTimeout(function () { t.classList.remove("show"); }, 3000);
        });
    </script>
</c:if>

<div class="cart-page">
    <h2>🛒 장바구니</h2>

    <c:choose>
        <c:when test="${not empty sessionScope.cart}">
            <p class="cart-count">총 ${sessionScope.cart.size()}개 상품</p>

            <c:set var="totalPrice" value="0"/>
            <c:forEach var="item" items="${sessionScope.cart}">
                <c:set var="totalPrice" value="${totalPrice + (item.productPrice * item.quantity)}"/>
            </c:forEach>

            <div id="cart-items">
                <c:forEach var="item" items="${sessionScope.cart}">
                    <div class="cart-item" id="row-${item.productId}">
                        <img src="${item.productImage}" alt="${item.productName}">
                        <div class="cart-item-info">
                            <div class="cart-item-name">${item.productName}</div>
                            <div class="cart-item-price">
                                <fmt:formatNumber value="${item.productPrice}" pattern="#,###"/>원
                            </div>
                        </div>

                        <div class="qty-control">
                            <button type="button" class="qty-btn"
                                    onclick="changeQty(${item.productId}, -1)"
                                ${item.quantity <= 1 ? 'disabled' : ''}>−</button>
                            <input type="number" class="qty-num"
                                   id="qty-${item.productId}"
                                   value="${item.quantity}" min="1"
                                   onchange="setQty(${item.productId}, this.value)">
                            <button type="button" class="qty-btn"
                                    onclick="changeQty(${item.productId}, 1)">＋</button>
                        </div>

                        <div class="cart-item-subtotal" id="subtotal-${item.productId}">
                            <fmt:formatNumber value="${item.productPrice * item.quantity}" pattern="#,###"/>원
                        </div>

                        <form action="/cart/delete.do" method="post" style="margin:0;">
                            <input type="hidden" name="productId" value="${item.productId}">
                            <button type="submit" class="btn-delete" title="삭제">×</button>
                        </form>
                    </div>
                </c:forEach>
            </div>

            <div class="cart-summary">
                <div class="summary-total">
                    총 결제 금액 <span id="totalDisplay">
                        <fmt:formatNumber value="${totalPrice}" pattern="#,###"/>원
                    </span>
                </div>
                <a href="/order/form" class="btn-order">주문하기 →</a>
            </div>
        </c:when>
        <c:otherwise>
            <div class="cart-empty">
                <div class="empty-icon">🛒</div>
                <p>장바구니가 비어 있습니다.</p>
                <a href="/index.do" class="btn btn-primary px-4">쇼핑 계속하기</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<script>
    const prices = {
    <c:forEach var="item" items="${sessionScope.cart}" varStatus="st">
    ${item.productId}: ${item.productPrice}${st.last ? '' : ','}
    </c:forEach>
    };

    function fmt(n) {
        return n.toLocaleString('ko-KR') + '원';
    }

    function recalcTotal() {
        let total = 0;
        document.querySelectorAll('.qty-num').forEach(function (inp) {
            const pid = inp.id.replace('qty-', '');
            const qty = parseInt(inp.value) || 1;
            total += (prices[pid] || 0) * qty;
        });
        document.getElementById('totalDisplay').textContent = fmt(total);
    }

    function updateServer(productId, quantity) {
        const row = document.getElementById('row-' + productId);
        row.classList.add('updating');

        const fd = new FormData();
        fd.append('productId', productId);
        fd.append('quantity', quantity);

        fetch('/cart/update.do', { method: 'POST', body: fd })
            .then(function (res) {
                if (!res.ok) throw new Error('update failed');
            })
            .catch(function () {
                alert('수량 변경에 실패했습니다. 다시 시도해주세요.');
            })
            .finally(function () {
                row.classList.remove('updating');
            });
    }

    function changeQty(productId, delta) {
        const inp = document.getElementById('qty-' + productId);
        let qty = parseInt(inp.value) || 1;
        qty = Math.max(1, qty + delta);
        inp.value = qty;

        document.getElementById('subtotal-' + productId).textContent = fmt(prices[productId] * qty);

        const btns = inp.parentElement.querySelectorAll('.qty-btn');
        btns[0].disabled = qty <= 1;

        recalcTotal();
        updateServer(productId, qty);
    }

    function setQty(productId, val) {
        let qty = parseInt(val) || 1;
        if (qty < 1) qty = 1;
        document.getElementById('qty-' + productId).value = qty;
        document.getElementById('subtotal-' + productId).textContent = fmt(prices[productId] * qty);

        const btns = document.getElementById('qty-' + productId)
            .parentElement.querySelectorAll('.qty-btn');
        btns[0].disabled = qty <= 1;

        recalcTotal();
        updateServer(productId, qty);
    }
</script>


<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>
