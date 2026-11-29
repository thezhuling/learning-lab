package com.zhuling.domain;

import java.io.Serializable;

/**
 * @program: custom_interface
 * @description: 轮播图实例
 * @author: Zhuling
 * @create: 2019-07-19 20:25
 */
public class CarouselMap implements Serializable {
    public String map_id;
    public String map_img;
    public String map_url;

    public String getMap_id() {
        return map_id;
    }

    public void setMap_id(String map_id) {
        this.map_id = map_id;
    }

    public String getMap_img() {
        return map_img;
    }

    public void setMap_img(String map_img) {
        this.map_img = map_img;
    }

    public String getMap_url() {
        return map_url;
    }

    public void setMap_url(String map_url) {
        this.map_url = map_url;
    }

    @Override
    public String toString() {
        return "CarouselMap{" +
                "map_id='" + map_id + '\'' +
                ", map_img='" + map_img + '\'' +
                ", map_url='" + map_url + '\'' +
                '}';
    }
}
