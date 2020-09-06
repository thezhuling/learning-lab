package com.zhuling.example.utils;

import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;

import java.io.IOException;
import java.lang.reflect.Type;

public class BasicTools {

    private static final ToStringSerializer toStringSerializer_instance = new ToStringSerializer();

    /**
     * @Author Juling
     * @Date 2020/8/5 00:07
     * @Title 生成序列化的转换类 ToStringSerializer 解决JSONObject long类型精度丢失问题
     * @method
     * @Param
     * @return
     **/
    static class ToStringSerializer implements ObjectSerializer {
        @Override
        public void write(JSONSerializer jsonSerializer, Object o, Object o1, Type type, int i) throws IOException {
            SerializeWriter out = jsonSerializer.out;

            if (o == null) {
                out.writeNull();
                return;
            }

            String strVal = o.toString();
            out.writeString(strVal);
        }
    }

    public static ToStringSerializer getInstance() {
        return toStringSerializer_instance;
    }
}
