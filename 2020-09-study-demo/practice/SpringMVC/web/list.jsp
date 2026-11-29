<%--
  Created by IntelliJ IDEA.
  User: Juling
  Date: 2019/11/20
  Time: 21:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
    <title>$Title$</title>
</head>
<body>
<table border="1" style="color: blue">
    <tr>
        <td>ID</td>
        <td>姓名</td>
        <td>密码</td>
        <td>性别</td>
        <td>地址</td>
    </tr>

    <c:forEach items="${list }" var="user">
        <tr>
            <td>${user.user_id }</td>
            <td>${user.username }</td>
            <td>${user.password }</td>
            <td>${user.sex }</td>
            <td>${user.address }</td>
            <td>
                <a href="${pageContext.request.contextPath }/rest/user/updateUserById/${user.user_id}">修改</a>
            </td>
        </tr>
    </c:forEach>

</body>
</html>
