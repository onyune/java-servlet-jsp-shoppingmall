<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<c:set var="pageTitle" value="카테고리 수정"/>
<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<jsp:include page="/WEB-INF/views/layout/admin_header.jsp"/>

<div class="container my-5">


<div class="container mt-4 mb-5">
  <div class="row justify-content-center">
    <div class="col-lg-6 col-md-8">
      <div class="card shadow-sm border-0">
        <div class="card-header bg-dark text-white py-3">
          <h5 class="mb-0 fw-bold text-center">카테고리 수정</h5>
        </div>

        <div class="card-body p-4 p-md-5 bg-white">
          <form action="${pageContext.request.contextPath}/admin/category/modify.do" method="post">

            <input type="hidden" name="categoryId" value="${category.categoryId}">

            <div class="mb-4">
              <label for="categoryName" class="form-label fw-bold">
                카테고리명 <span class="text-danger">*</span>
              </label>
              <input type="text"
                     class="form-control form-control-lg bg-light"
                     id="categoryName"
                     name="categoryName"
                     value="${category.categoryName}"
                     placeholder="수정할 카테고리 이름을 입력하세요"
                     required
                     autofocus>
            </div>

            <div class="d-flex justify-content-end gap-2 mt-5">
              <a href="${pageContext.request.contextPath}/admin/category/list.do"
                 class="btn btn-outline-secondary btn-lg px-4">목록으로</a>
              <button type="submit"
                      class="btn btn-warning btn-lg px-4 fw-bold">카테고리 수정</button>
            </div>

          </form>
        </div>
      </div>

    </div>
  </div>
</div>
</div>

<script>
  <c:if test="${not empty errorMessage}">
  alert('${errorMessage}');
  </c:if>
</script>
<jsp:include page="/WEB-INF/views/layout/admin_footer.jsp"/>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>

