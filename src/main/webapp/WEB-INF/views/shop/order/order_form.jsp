<%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="pageTitle" value="주문서 작성"/>
<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<style>
  .order-page {
    max-width: 1100px;
    margin: 40px auto;
    padding: 0 20px 80px;
  }
  .order-page > h2 {
    font-size: 22px;
    font-weight: 700;
    margin-bottom: 28px;
    color: #212529;
  }

  .order-grid {
    display: grid;
    grid-template-columns: 1fr 320px;
    gap: 24px;
    align-items: start;
  }

  .order-left { min-width: 0; }

  .order-right {
    position: sticky;
    top: 24px;
  }

  .o-section {
    background: #fff;
    border: 1px solid #e9ecef;
    border-radius: 10px;
    padding: 22px 24px;
    margin-bottom: 16px;
  }
  .o-section-title {
    font-size: 14px;
    font-weight: 700;
    color: #495057;
    text-transform: uppercase;
    letter-spacing: 0.6px;
    margin-bottom: 16px;
    padding-bottom: 12px;
    border-bottom: 1px solid #f1f3f5;
    display: flex;
    align-items: center;
    gap: 8px;
  }

  .order-item {
    display: flex;
    align-items: center;
    gap: 16px;
    padding: 14px 0;
    border-bottom: 1px solid #f8f9fa;
  }
  .order-item:last-child { border-bottom: none; padding-bottom: 0; }
  .order-item:first-of-type { padding-top: 0; }
  .order-item img {
    width: 72px;
    height: 72px;
    object-fit: cover;
    border-radius: 8px;
    border: 1px solid #e9ecef;
    flex-shrink: 0;
  }
  .order-item-info { flex: 1; min-width: 0; }
  .order-item-name {
    font-size: 14px;
    font-weight: 600;
    color: #212529;
    margin-bottom: 4px;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }
  .order-item-meta { font-size: 12px; color: #868e96; }
  .order-item-price {
    font-size: 14px;
    font-weight: 700;
    color: #212529;
    white-space: nowrap;
    flex-shrink: 0;
  }

  .addr-item {
    display: flex;
    align-items: flex-start;
    gap: 12px;
    padding: 14px 16px;
    border: 1.5px solid #e9ecef;
    border-radius: 8px;
    margin-bottom: 8px;
    cursor: pointer;
    transition: border-color 0.15s, background 0.15s;
  }
  .addr-item:last-of-type { margin-bottom: 10px; }
  .addr-item:hover { border-color: #74b9ff; background: #f8fbff; }
  .addr-item.selected { border-color: #0d6efd; background: #f0f5ff; }
  .addr-item input[type="radio"] {
    margin-top: 2px;
    accent-color: #0d6efd;
    width: 16px; height: 16px;
    flex-shrink: 0;
  }
  .addr-item label {
    cursor: pointer;
    font-size: 14px;
    color: #343a40;
    margin: 0;
    line-height: 1.5;
  }
  .addr-badge {
    display: inline-block;
    font-size: 11px;
    background: #0d6efd;
    color: #fff;
    padding: 1px 7px;
    border-radius: 10px;
    margin-left: 6px;
    vertical-align: middle;
    font-weight: 600;
  }
  .addr-empty { font-size: 14px; color: #868e96; padding: 4px 0 10px; }
  .addr-link {
    font-size: 13px;
    color: #0d6efd;
    text-decoration: none;
    display: inline-flex;
    align-items: center;
    gap: 4px;
  }
  .addr-link:hover { text-decoration: underline; }

  .pay-card {
    background: #fff;
    border: 1px solid #e9ecef;
    border-radius: 10px;
    padding: 22px 24px;
  }
  .pay-card-title {
    font-size: 15px;
    font-weight: 700;
    color: #212529;
    margin-bottom: 18px;
    padding-bottom: 12px;
    border-bottom: 1px solid #f1f3f5;
  }
  .pay-row {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-size: 14px;
    color: #495057;
    padding: 7px 0;
  }
  .pay-row .val { font-weight: 600; color: #212529; }
  .pay-row.discount .val { color: #e03131; }
  .pay-row.reward .val { color: #2f9e44; }

  .pay-divider {
    border: none;
    border-top: 1px solid #e9ecef;
    margin: 10px 0;
  }

  .pay-total {
    display: flex;
    justify-content: space-between;
    align-items: baseline;
    padding: 12px 0 4px;
  }
  .pay-total .label { font-size: 15px; font-weight: 700; color: #212529; }
  .pay-total .amount {
    font-size: 22px;
    font-weight: 700;
    color: #0d6efd;
  }

  .insufficient-box {
    background: #fff5f5;
    border: 1px solid #ffc9c9;
    border-radius: 8px;
    padding: 12px 14px;
    font-size: 13px;
    color: #c0392b;
    line-height: 1.5;
    margin-bottom: 14px;
  }

  .point-status {
    background: #f8f9fa;
    border-radius: 8px;
    padding: 12px 14px;
    margin-bottom: 16px;
    font-size: 13px;
    color: #495057;
  }
  .point-status .point-val {
    font-size: 15px;
    font-weight: 700;
    color: ${canOrder ? '#2f9e44' : '#e03131'};
  }

  .btn-pay {
    display: block;
    width: 100%;
    padding: 14px;
    font-size: 15px;
    font-weight: 700;
    background: #0d6efd;
    color: #fff;
    border: none;
    border-radius: 8px;
    cursor: pointer;
    transition: background 0.15s;
    margin-top: 16px;
    letter-spacing: 0.2px;
  }
  .btn-pay:hover:not(:disabled) { background: #0b5ed7; }
  .btn-pay:disabled {
    background: #adb5bd;
    cursor: not-allowed;
  }

  .back-link {
    display: inline-flex;
    align-items: center;
    gap: 4px;
    font-size: 13px;
    color: #868e96;
    text-decoration: none;
    margin-bottom: 18px;
  }
  .back-link:hover { color: #343a40; }

  @media (max-width: 720px) {
    .order-grid { grid-template-columns: 1fr; }
    .order-right { position: static; }
  }
</style>

<div class="order-page">
  <a href="/cart/list.do" class="back-link">← 장바구니로 돌아가기</a>
  <h2>주문서 작성</h2>

  <form action="/order/pay.do" method="post" id="orderForm">
    <input type="hidden" name="usedPoint" value="${totalPrice}">

    <div class="order-grid">

      <div class="order-left">

        <div class="o-section">
          <div class="o-section-title">🛍 주문 상품</div>
          <c:forEach var="item" items="${cart}">
            <div class="order-item">
              <img src="${item.productImage}" alt="${item.productName}">
              <div class="order-item-info">
                <div class="order-item-name">${item.productName}</div>
                <div class="order-item-meta">
                  <fmt:formatNumber value="${item.productPrice}" pattern="#,###"/>원
                  × ${item.quantity}개
                </div>
              </div>
              <div class="order-item-price">
                <fmt:formatNumber value="${item.productPrice * item.quantity}" pattern="#,###"/>원
              </div>
            </div>
          </c:forEach>
        </div>

        <div class="o-section">
          <div class="o-section-title">📦 배송지</div>
          <c:choose>
            <c:when test="${not empty addresses}">
              <c:forEach var="addr" items="${addresses}" varStatus="st">
                <div class="addr-item ${st.first ? 'selected' : ''}"
                     onclick="selectAddr(this, 'addr_${addr.addressId}')">
                  <input type="radio" name="addressId"
                         id="addr_${addr.addressId}" value="${addr.addressId}"
                    ${st.first ? 'checked' : ''}>
                  <label for="addr_${addr.addressId}">
                      ${addr.address}
                    <c:if test="${st.first}">
                      <span class="addr-badge">기본</span>
                    </c:if>
                  </label>
                </div>
              </c:forEach>
            </c:when>
            <c:otherwise>
              <p class="addr-empty">등록된 배송지가 없습니다.</p>
            </c:otherwise>
          </c:choose>
          <a href="/mypage/address/register.do" class="addr-link" target="_blank">
            ＋ 새 배송지 등록
          </a>
        </div>

      </div>

      <div class="order-right">
        <div class="pay-card">
          <div class="pay-card-title">결제 정보</div>

          <div class="point-status">
            보유 포인트&nbsp;
            <span class="point-val">
                            <fmt:formatNumber value="${userPoint}" pattern="#,###"/> P
                        </span>
          </div>

          <c:if test="${not canOrder}">
            <div class="insufficient-box">
              ⚠️ 포인트가 <strong><fmt:formatNumber value="${totalPrice - userPoint}" pattern="#,###"/> P</strong> 부족합니다.
            </div>
          </c:if>

          <div class="pay-row">
            <span>상품 금액</span>
            <span class="val">
                            <fmt:formatNumber value="${totalPrice}" pattern="#,###"/>원
                        </span>
          </div>
          <div class="pay-row discount">
            <span>포인트 사용</span>
            <span class="val">
                            −<fmt:formatNumber value="${totalPrice}" pattern="#,###"/> P
                        </span>
          </div>
          <div class="pay-row reward">
            <span>적립 예정 (10%)</span>
            <span class="val">
                            ＋<fmt:formatNumber value="${totalPrice / 10}" pattern="#,###"/> P
                        </span>
          </div>

          <hr class="pay-divider">

          <div class="pay-total">
            <span class="label">최종 결제</span>
            <span class="amount">
                            <fmt:formatNumber value="${totalPrice}" pattern="#,###"/> P
                        </span>
          </div>

          <button type="submit" class="btn-pay" ${not canOrder ? 'disabled' : ''}>
            <c:choose>
              <c:when test="${canOrder}">주문하기</c:when>
              <c:otherwise>포인트 부족</c:otherwise>
            </c:choose>
          </button>
        </div>
      </div>

    </div>
  </form>
</div>

<script>
  function selectAddr(el, radioId) {
    document.querySelectorAll('.addr-item').forEach(function (item) {
      item.classList.remove('selected');
    });
    el.classList.add('selected');
    document.getElementById(radioId).checked = true;
  }

  document.getElementById('orderForm').addEventListener('submit', function (e) {
    if (${not canOrder}) {
      e.preventDefault();
      alert('보유 포인트가 부족하여 주문할 수 없습니다.');
    }
  });
</script>

<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>
