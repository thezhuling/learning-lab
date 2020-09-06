package com.zhuling.test;

import java.util.*;

/**
 * @Project SSM
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/6 18:58
 **/
public class Test {
    /**
     * @Author Juling
     * @Date 2020/8/6 19:37
     * @Title 不使用Comparator接口进行排序的方法我还得再仔细想想
     *         目前我真的还没想到
     * @method main
     * @Param [args]
     * @return void
     **/
    public static void main(String[] args) {
        int arr[] = {1, 4, 2, 1, 3, 2, 1, 4};
        HashMap<Integer, Integer> sortData = getMapData(arr);
        List<Map.Entry<Integer, Integer>> list_Data = new ArrayList<Map.Entry<Integer, Integer>>(sortData.entrySet());
        Collections.sort(list_Data, new Comparator<Map.Entry<Integer, Integer>>() {
            public int compare(Map.Entry<Integer, Integer> o1, Map.Entry<Integer, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });
        System.out.println(list_Data);
    }

    public static HashMap<Integer, Integer> getMapData(int arr[]) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (map.get(arr[i]) != null) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }
        return map;
    }
}
