<%--
  Created by IntelliJ IDEA.
  User: chosun-nhn16
  Date: 26. 3. 12.
  Time: 오후 5:42
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<c:set var="pageTitle" value="주소 관리"/>

<jsp:include page="/WEB-INF/views/layout/header.jsp"/>

    <div style="text-align: center; margin-top: 100px;">
        <h1 style="color: #28a745;">🎉 주문이 성공적으로 완료되었습니다! 🎉</h1>
        <br>
        <p style="font-size: 18px;">고객님의 소중한 주문이 정상적으로 접수되었습니다.</p>
        <p style="font-size: 16px; color: gray;">(결제하신 상품은 신속하게 배송해 드리겠습니다.)</p>
        <br><br>
        <a href="/index.do" style="padding: 15px 30px; background-color: #007bff; color: white; text-decoration: none; font-size: 18px; font-weight: bold; border-radius: 5px;">
            🏠 쇼핑몰 홈으로 돌아가기
        </a>
    </div>


<jsp:include page="/WEB-INF/views/layout/footer.jsp"/>