<%--
  Created by IntelliJ IDEA.
  User: Juling
  Date: 2019/11/20
  Time: 21:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>$Title$</title>
    <script src="lib/jquery/jquery-3.3.1.js"></script>
</head>
<body>
<form action="${pageContext.request.contextPath}/user/parameterInt.do" method="get">
    用户ID：<input type="text" name="user_id">
    <input type="submit" value="提交">
</form>

<form action="${pageContext.request.contextPath}/user/parameterString.do" method="get">
    用户名：<input type="text" name="username">
    <input type="submit" value="提交">
</form>

<form action="${pageContext.request.contextPath}/user/parameterArray.do" method="get">
    篮球：<input type="checkbox" name="ids" value="1">
    足球：<input type="checkbox" name="ids" value="2">
    乒乓球：<input type="checkbox" name="ids" value="3">
    排球：<input type="checkbox" name="ids" value="4">
    <input type="submit" value="提交">
</form>

<form action="${pageContext.request.contextPath}/user/parameterUser.do" method="post">
    user_id：<input type="text" name="user_id"/>
    username：<input type="text" name="username"/>
    password：<input type="password" name="password">
    sex：<input type="radio" name="sex" value="男">男
    <input type="radio" name="sex" value="女"/>女
    address：<input type="text" name="address"/>
    telephone：<input type="text" name="telephone"/>
    register_date：<input type="date" name="register_date"/>
    <input type="submit" value="提交">
</form>


<form action="${pageContext.request.contextPath}/user/parameterUserCustom.do" method="post">
    user_id：<input type="text" name="user.user_id"/>
    username：<input type="text" name="user.username"/>
    password：<input type="password" name="user.password">
    sex：<input type="radio" name="user.sex" value="男">男
    <input type="radio" name="user.sex" value="女"/>女
    address：<input type="text" name="user.address"/>
    telephone：<input type="text" name="user.telephone"/>
    register_date：<input type="date" name="user.register_date"/>

    user_id：<input type="text" name="list[0].user_id"/>
    username：<input type="text" name="list[0].username"/>
    password：<input type="password" name="list[0].password">


    爱好：<input type="text" name="map[hobby]"/>
    职业：<input type="text" name="map[profession]"/>
    婚姻情况：<input type="text" name="map[married]/">

    <input type="submit" value="提交">

    <a href="${pageContext.request.contextPath}/user/userList.do">获取list页面回显数据</a>

    <a href="${pageContext.request.contextPath}/user/forward.do">请求转发list页面</a>


    <input type="button" id="sendAjax" value="发送Ajax请求获取JOSN数据"/>
    <input type="button" id="listAllUser" value="发送Ajax请求获取ListUser"/>
    <input type="button" id="sendUser" value="发送AjaxJSON数据到后台"/>
    <script>

        $('#sendAjax').on("click", function () {
            $.ajax({
                url: '${pageContext.request.contextPath}/user/queryUser.do',
                type: "GET",
                success: function (data) {
                    console.log(data)
                }
            });
        });

        $('#listAllUser').on("click", function () {
            $.ajax({
                url: '${pageContext.request.contextPath}/user/listAllUser.do',
                type: "GET",
                success: function (data) {
                    console.log(data)
                }
            });
        });

        $('#sendUser').on("click", function () {
            var user = {
                user_id: 1,
                username: "张三",
                password: "1234",
                sex: "男",
                address: "北京市朝阳区",
                telephone: "13800000000",
                register_date: "2019-01-02"
            }

            $.ajax({
                url: '${pageContext.request.contextPath}/user/addUser.do',
                data: JSON.stringify(user),
                contentType: "application/json;charset=utf-8",
                type: "POST",
                success: function (data) {
                    console.log(data)
                }
            });
        });

    </script>
</form>
</body>
</html>
