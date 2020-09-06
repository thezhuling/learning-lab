package com.zhuling.account.controller;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.account.service.AccountService;
import com.zhuling.system.requestlog.annotation.RequestLog;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-17 08:17
 */
@Controller("accountController")
@RequestMapping("account")
public class AccountController {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);
    @Resource
    private AccountService accountService;

    @RequestMapping("getAccountList")
    @RequestLog(module = "accountController", methods = "getAccountList")
    @ResponseBody
    public JSONObject getAccountList(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            List<JSONObject> accountList = accountService.getAccountList(param);
            if (accountList.size() > 0) {
                response.put("data", accountList);
                response.put("count", accountList.get(0).getIntValue("count"));
                response.put("code", 1);
                response.put("msg", "success");
            } else {
                response.put("code", 1);
                response.put("msg", "暂无数据");
            }
        } catch (Exception e) {
            response.put("code", 0);
            response.put("msg", "系统异常");
            logger.error(e);
        }
        return response;
    }

    @RequestMapping("restLoginState")
    @RequestLog(module = "accountController", methods = "restLoginState")
    @ResponseBody
    public JSONObject restLoginState(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            if (accountService.restLoginState(param) > 0) {
                response.put("code", 1);
                response.put("msg", "success");
            } else {
                response.put("code", 0);
                response.put("msg", "failure");
            }
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }

    @RequestMapping("setAccountDefault")
    @RequestLog(methods = "setAccountDefault", module = "accountController")
    @ResponseBody
    public JSONObject setAccountDefault(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            accountService.setAccountDefault(param);
            response.put("code", 1);
            response.put("msg", "success");
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }

    @RequestMapping("removeAccount")
    @RequestLog(methods = "removeAccount", module = "accountController")
    @ResponseBody
    public JSONObject removeAccount(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            accountService.removeAccount(param);
            response.put("code", 1);
            response.put("msg", "success");
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }

}
