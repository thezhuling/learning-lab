/**
 * @program: Example
 *
 * @description:
 *
 * @author: Zhuling
 *
 * @create: 2020-06-24 22:54
 */
function sendAxiosRequest(options) {
    // 校验参数是否为对象
    if (!isObject(options)) {
        console.warn('The use of {sendAxiosRequest} function needs to pass into the options object');
        return axios;
    }

    let url, data, headers, method, success, error, loading;
    url = options.url;
    data = options.data;
    method = options.method;
    headers = options.headers;
    success = options.success,
        error = options.error

    let axios_object;
    // 校验请求提交方式
    axios.defaults.baseURL = 'http://localhost:8080/example'
    // axios.defaults.headers.common['Authorization'] = "token";
    // axios.defaults.headers.common['Authorization'] = "token";
    if (method.toLocaleUpperCase() === 'GET') {
        axios_object = axios.get(url, {params: data}, {headers: headers})
    } else if (method.toLocaleUpperCase() === 'POST') {
        axios_object = axios.post(url, data, {headers: headers});
    } else {
        console.warn("Your request method is: " + options.method + "as not support!")
        return axios;
    }

    axios_object.then(response => {
        let dataCode = response.data.code != undefined ? parseInt(response.data.code) : parseInt(response.data.infoCode);  //状态码
        let dataMsg = response.data.msg != undefined ? response.data.msg : response.data.info;  //状态码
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

function getURLParam() {
    let url = window.location.href;             //获取当前url
    let dz_url = url.split('#')[0];                //获取#/之前的字符串
    let cs = dz_url.split('?')[1];                //获取?之后的参数字符串
    let cs_arr = cs.split('&');                    //参数字符串分割为数组
    for (let i = 0; i < cs_arr.length; i++) {         //遍历数组，拿到json对象
        cs[cs_arr[i].split('=')[0]] = cs_arr[i].split('=')[1];
    }
    return cs;                                 //这样就拿到了参数中的数据
}
