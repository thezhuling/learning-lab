/**
 * @program: SSM
 *
 * @description:
 *
 * @author: Zhuling
 *
 * @create: 2019-12-06 18:42
 */

/**
 从后台获取数据
 @method sendAxiosRequest
 @param {String} url 接口地址
 @param {JSON} data 给后台传的参数
 @param {Function} callBack 回调函数  回调参数为数据
 *
 @return {undefined} 无
 */
import {Message} from 'element-ui';
import {Notification} from 'element-ui';
import {Loading} from 'element-ui';
import axios from 'axios'


function sendAxiosRequest(options) {
    // 校验参数是否为对象
    if (!isObject(options)) {
        getMessage({
            msg: 'The use of sendAxiosRequest function needs to pass into the options object',
            messageType: 'warning'
        })
        console.warn('The use of {sendAxiosRequest} function needs to pass into the options object');
        return axios;
    }

    let url, data, headers, method, success, error, loading;
    url = options.url;
    data = options.data;
    method = options.method;
    headers = options.headers;
    success = options.success,
        error = options.error,
        loading = options.loading;

    let axios_object;
    // 校验请求提交方式
    if (method.toLocaleUpperCase() === 'GET') {
        axios_object = axios.get(url, {params: data}, {headers: headers})
    } else if (method.toLocaleUpperCase() === 'POST') {
        axios_object = axios.post(url, data, {headers: headers});
    } else {
        getMessage({msg: 'Your request method is not support!', messageType: 'warning'})
        console.warn("Your request method is: " + options.method + "as not support!")
        return axios;
    }

    axios_object.then(response => {
        let dataCode = response.data.code != undefined ? parseInt(response.data.code) : parseInt(response.data.infoCode);  //状态码
        let dataMsg = response.data.msg != undefined ? response.data.msg : response.data.info;  //状态码

        if (isNaN(dataCode)) dataCode = parseInt(response.data.BusinessStatus);

        if (dataCode == 1001)
            logout();
        else
            success && success(response, dataCode, dataMsg)

    }).catch(err => {
        loading && loading.close();
        error && error(err);
        console.error(err);
    });

    return axios_object;

}

/**
 * 判断对象是否对象
 * @param {object} object 对象
 * @return {boolean} 是/否
 */
function isObject(obj) {
    return getParamType(obj).toLowerCase() === "object";
};

/**
 * 获取对象类型
 * @private
 * @param {object} object 对象
 * @return {string} 类型
 * 可判断类型：Boolean Number String Function Array Date RegExp Object
 */
function getParamType(obj) {
    return obj == null ? String(obj) :
        Object.prototype.toString.call(obj).replace(/\[object\s+(\w+)\]/i, "$1") || "object";
};

/**
 * 返回至登录页面
 */
function logout() {
    top.location.href = '/login'
}


function getMessage(obj) {
    Message({
        showClose: true,
        message: obj.msg,
        type: obj.messageType,
        center: true,
        duration: 1500,
        offset: 10
    });
}

function getNotify(obj) {
    Notification({
        title: obj.title,
        message: obj.msg,
        type: obj.type,
        duration: 2000
    });
}

// 检查手机号
function isTel(rule, value, callback) {
    var tel = /^[1][0-9][0-9]{9}$/;

    if (value == '') {
        return callback(new Error('请输入手机号'));
    } else if (!tel.test(value) || !tel.test(value)) {
        return callback(new Error('请输入正确的手机号'));
    } else {
        callback()
    }
}

// 检查密码
function isLoginPassWord(rule, value, callback){
    if( value == '' ){
        return callback(new Error('密码不能为空'));
    } else if( value.length < 6 ){
        return callback(new Error('密码不能小于6位'));
    } else {
        callback()
    }
}

export default {
    sendAxiosRequest,
    getMessage,
    getNotify,
    isTel,
    isLoginPassWord
}
