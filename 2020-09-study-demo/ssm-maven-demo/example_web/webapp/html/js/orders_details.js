/**
 * @program: Example
 *
 * @description:
 *
 * @author: Zhuling
 *
 * @create: 2020-07-16 05:31
 */

new Vue({
    el: "#app",
    data: {
        orderDetails:{},
        travelers:[]
    },
    methods: {
        getOrderDetails(order_id) {
            sendAxiosRequest({
                url: '/rest/orders/getOrdersDetails',
                data: {
                    order_id: order_id
                },
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                success: (response, code, msg) => {
                    if (code == 1) {
                        // 加载数据
                        this.orderDetails = response.data.data;
                        this.travelers = this.orderDetails.travelers;
                    } else {
                        console.error(msg)
                    }
                }
            })
        }
    },
    created() {
        let order_id = getURLParam().split("=")[1];
        this.getOrderDetails(order_id);
    }
})