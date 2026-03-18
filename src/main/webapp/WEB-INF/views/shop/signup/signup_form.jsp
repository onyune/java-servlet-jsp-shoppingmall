<%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="pageTitle" value="회원가입"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

<div class="row justify-content-center mt-5">
  <div class="col-md-6 col-lg-5">
    <div class="card shadow-sm">
      <div class="card-body p-5">
        <h3 class="mb-4 text-center">회원가입</h3>
        <c:if test="${not empty errorMessage}">
          <div class="alert alert-danger" role="alert">${errorMessage}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/signupAction.do" method="post">
          <div class="mb-3">
            <label for="user_id" class="form-label">아이디</label>
            <input type="text" class="form-control" id="user_id" name="user_id"
                   placeholder="아이디를 입력하세요" required>
          </div>
          <div class="mb-3">
            <label for="user_name" class="form-label">이름</label>
            <input type="text" class="form-control" id="user_name" name="user_name"
                   placeholder="이름을 입력하세요" required>
          </div>
          <div class="mb-3">
            <label for="user_password" class="form-label">비밀번호</label>
            <input type="password" class="form-control" id="user_password" name="user_password"
                   placeholder="비밀번호를 입력하세요" required>
          </div>
          <div class="mb-4">
            <label for="user_birth" class="form-label">생년월일</label>
            <input type="text" class="form-control" id="user_birth" name="user_birth"
                   placeholder="예: 19840503" maxlength="8" required>
            <div class="form-text">YYYYMMDD 형식의 8자리 숫자로 입력해 주세요.</div>
          </div>
          <div class="d-grid gap-2">
            <button type="submit" class="btn btn-primary btn-lg">가입하기</button>
            <a href="${pageContext.request.contextPath}/index.do" class="btn btn-outline-secondary">취소</a>
          </div>
        </form>
      </div>
    </div>
  </div>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>
