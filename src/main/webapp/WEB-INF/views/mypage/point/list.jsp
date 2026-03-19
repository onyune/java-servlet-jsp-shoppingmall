<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="포인트 내역"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<div class="container py-4">

  <div class="d-flex justify-content-between align-items-center mb-4">
    <h4 class="fw-bold mb-0">포인트 사용 내역</h4>
    <span class="text-muted small">전체 <strong>${pointHistories.totalCount}</strong> 건</span>
  </div>

  <div style="margin-bottom: 20px; text-align: right;">
    <a href="/mypage/index.do"
       style="display: inline-block; padding: 8px 16px; font-size: 14px; color: #555; background-color: white; border: 1px solid #999; border-radius: 4px; text-decoration: none;"
       onmouseover="this.style.backgroundColor='#f0f0f0';"
       onmouseout="this.style.backgroundColor='white';">메인으로 돌아가기</a>
  </div>

  <div class="table-responsive mb-4">
    <table class="table table-bordered table-hover align-middle">
      <thead class="table-light">
      <tr>
        <th>일시</th>
        <th>구분</th>
        <th>금액</th>
        <th>내용</th>
      </tr>
      </thead>
      <tbody>
      <c:choose>
        <c:when test="${not empty pointHistories.content}">
          <c:forEach var="history" items="${pointHistories.content}">
            <tr>
              <td>${history.createdAt.toString().substring(0, 16).replace('T', ' ')}</td>
              <td>
                <c:choose>
                  <c:when test="${history.pointType.name() == 'EARN'}">
                    <span class="badge bg-primary">적립</span>
                  </c:when>
                  <c:otherwise>
                    <span class="badge bg-danger">사용</span>
                  </c:otherwise>
                </c:choose>
              </td>
              <td>
                <c:choose>
                  <c:when test="${history.pointType.name() == 'EARN'}">
                    <span class="text-primary fw-semibold">+${history.amount} P</span>
                  </c:when>
                  <c:otherwise>
                    <span class="text-danger fw-semibold">-${history.amount} P</span>
                  </c:otherwise>
                </c:choose>
              </td>
              <td>
                <c:choose>
                  <c:when test="${not empty history.comment}">
                    ${history.comment}
                  </c:when>
                  <c:otherwise>
                    <span class="text-muted">-</span>
                  </c:otherwise>
                </c:choose>
              </td>
            </tr>
          </c:forEach>
        </c:when>
        <c:otherwise>
          <tr>
            <td colspan="4" class="text-center text-muted py-4">포인트 내역이 없습니다.</td>
          </tr>
        </c:otherwise>
      </c:choose>
      </tbody>
    </table>
  </div>

  <c:set var="totalPages" value="${(pointHistories.totalCount + pageSize - 1) / pageSize}"/>
  <c:if test="${totalPages > 1}">
    <nav>
      <ul class="pagination justify-content-center">
        <li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">
          <a class="page-link" href="/mypage/point/list.do?page=${currentPage - 1}">이전</a>
        </li>
        <c:forEach var="i" begin="1" end="${totalPages}">
          <li class="page-item ${i == currentPage ? 'active' : ''}">
            <a class="page-link" href="/mypage/point/list.do?page=${i}">${i}</a>
          </li>
        </c:forEach>
        <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
          <a class="page-link" href="/mypage/point/list.do?page=${currentPage + 1}">다음</a>
        </li>
      </ul>
    </nav>
  </c:if>

</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>