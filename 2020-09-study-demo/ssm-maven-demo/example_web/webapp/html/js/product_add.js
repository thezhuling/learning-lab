/**
 * @program: Example
 *
 * @description:
 *
 * @author: Zhuling
 *
 * @create: 2020-07-14 23:36
 */
new Vue({
    el: '#app',
    data: {
        product_name: '',
        departure_time: '',
        departure_city_name: '',
        product_price: '',
        product_status: '0',
        product_desc: ''
    },
    methods: {
        add_product() {
            sendAxiosRequest({
                url: '/rest/product/addProduct',
                data: {
                    product_name:this.product_name,
                    departure_time:this.departure_time,
                    departure_city_name:this.departure_city_name,
                    product_price:this.product_price,
                    product_status:this.product_status,
                    product_desc:this.product_desc
                },
                headers: {'Content-Type': 'application/json'},
                method: 'POST',
                success: (response, code, msg) => {
                    if (code == 1) {
                        // 加载数据
                        location.href="productList.html"
                    } else {
                        console.error(msg)
                    }
                }
            })
        }
    }
})