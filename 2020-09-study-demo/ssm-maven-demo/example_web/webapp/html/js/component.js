/**
 * @program: Example
 *
 * @description:
 *
 * @author: Zhuling
 *
 * @create: 2020-06-24 11:25
 */

// Header
Vue.component('header-component', {
    template: ' <header class="main-header"> ' +
        ' <a href="all-admin-index.html" class="logo"> ' +
        ' <span class="logo-mini"><b>数据</b></span> ' +
        ' <span class="logo-lg"><b>数据</b>后台管理</span> ' +
        ' </a> ' +
        ' <nav class="navbar navbar-static-top"> ' +
        ' <a href="#" class="sidebar-toggle" data-toggle="offcanvas" role="button"> ' +
        ' <span class="sr-only">Toggle navigation</span> ' +
        ' </a> ' +
        ' <div class="navbar-custom-menu"> ' +
        ' <ul class="nav navbar-nav"> ' +
        ' <li class="dropdown user user-menu"> ' +
        ' <a href="#" class="dropdown-toggle" data-toggle="dropdown"> ' +
        ' <img src="../img/user2-160x160.jpg" class="user-image" alt="User Image"> ' +
        ' <span class="hidden-xs">xxx</span> ' +
        ' </a> ' +
        ' <ul class="dropdown-menu"> ' +
        ' <li class="user-header"> ' +
        ' <img src="../img/user2-160x160.jpg" class="img-circle" alt="User Image"> ' +
        ' </li> ' +
        ' <li class="user-footer"> ' +
        ' <div class="pull-left"> ' +
        ' <a href="#" class="btn btn-default btn-flat">修改密码</a> ' +
        ' </div> ' +
        ' <div class="pull-right">' +
        ' <a href="${pageContext.request.contextPath}/logout.do" class="btn btn-default btn-flat">注销</a> ' +
        ' </div> ' +
        ' </li> ' +
        ' </ul> ' +
        ' </li> ' +
        ' </ul> ' +
        ' </div> ' +
        ' </nav> ' +
        ' </header> ',
    props: {},
    data: function () {
        return {}
    },
    created: function () {
    }
})


// Aside
Vue.component('aside-component', {
    template: '<div> <aside class="main-sidebar"> ' +
        ' <section class="sidebar"> ' +
        ' <div class="user-panel"> ' +
        ' <div class="pull-left image"> ' +
        ' <img src="../img/user2-160x160.jpg"' +
        ' class="img-circle" alt="User Image"> ' +
        ' </div> ' +
        ' <div class="pull-left info"> ' +
        ' <p>xxx</p> ' +
        ' <a href="#"><i class="fa fa-circle text-success"></i> 在线</a> ' +
        ' </div> ' +
        ' </div> ' +
        ' <ul class="sidebar-menu"> ' +
        ' <li class="header">菜单</li> ' +
        ' <li id="admin-index"><a href="../pages/index.html">' +
        ' <i class="fa fa-dashboard"></i> <span>首页</span></a></li> ' +
        ' <li class="treeview"><a href="#"> <i class="fa fa-cogs"></i> ' +
        ' <span>系统管理</span> <span class="pull-right-container"> <i class="fa fa-angle-left pull-right"></i> ' +
        ' </span> ' +
        ' </a> ' +
        ' <ul class="treeview-menu"> ' +
        ' <li id="system-setting"><a href="${pageContext.request.contextPath}/user/findAll.do"><i class="fa fa-circle-o"></i> 用户管理 </a></li> ' +
        ' <li id="system-setting"><a href="${pageContext.request.contextPath}/role/findAll.do"><i class="fa fa-circle-o"></i> 角色管理 </a></li> ' +
        ' <li id="system-setting"><a href="${pageContext.request.contextPath}/permission/findAll.do"><i class="fa fa-circle-o"></i> 资源权限管理 </a></li> ' +
        ' <li id="system-setting"><a href="${pageContext.request.contextPath}/sysLog/findAll.do"> <i class="fa fa-circle-o"></i> 访问日志 </a></li> ' +
        ' </ul></li><li class="treeview"><a href="#"> <i class="fa fa-cube"></i> ' +
        ' <span>基础数据</span> <span class="pull-right-container"><i class="fa fa-angle-left pull-right"></i></span></a> ' +
        ' <ul class="treeview-menu"> ' +
        ' <li id="system-setting"><a href="productList.html"> <i class="fa fa-circle-o"></i> 产品管理 </a></li><li id="system-setting">' +
        '<a href="ordersList.html"> <i class="fa fa-circle-o"></i> 订单管理 </a></li> ' +
        ' </ul></li> ' +
        '</ul> ' +
        '</section> ' +
        '</aside> </div>',
    props: {},
    data: function () {
        return {
            list:[]
        }
    },
    methods: {

    },
    created: function () {
    }
})
