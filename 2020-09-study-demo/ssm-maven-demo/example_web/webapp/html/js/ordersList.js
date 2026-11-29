/**
 * @program: Example
 *
 * @description:
 *
 * @author: Zhuling
 *
 * @create: 2020-07-15 04:07
 */

new Vue({
    el: '#app',
    data: {
        list: [],
        total_count: 0,
        total_pages: 0,
        page_size: 3,
        current_page: 1,
        page_size_arr: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
    },
    methods: {
        getOrdersList() {
            sendAxiosRequest({
                url: '/rest/orders/getOrdersList',
                data: {
                    page_size: this.page_size,
                    current_page: this.current_page
                },
                method: 'POST',
                success: (response, code, msg) => {
                    if (code == 1) {
                        this.list = response.data.data;
                        this.total_count = response.data.total_count; // 总记录数
                        this.total_pages = response.data.total_pages; // 总页数
                    } else {
                        console.error(msg)
                    }
                }
            })
        },
        getOrderDetails(order_id) {
            location.href = "orders_details.html?order_id=" + order_id + "#/"
        },
        change_page_size() {
            let total = parseInt(this.total_count / this.page_size);
            if (this.total_count % this.page_size != 0) total += 1;
            if (this.current_page >= total) {
                this.current_page = total;
            }
            this.getOrdersList();
        },
        index_page() {
            this.current_page = 1;
            this.getOrdersList();
        },
        previous_page() {
            if (this.current_page > 1) {
                this.current_page -= 1;
                this.getOrdersList();
            }
        },
        the_page(count) {
            this.current_page = count;
            this.getOrdersList();
        },
        next_page() {
            if (this.current_page < this.total_pages) {
                this.current_page += 1;
                this.getOrdersList();
            }
        },

        last_page() {
            this.current_page = this.total_pages;
            this.getOrdersList();
        }
    },
    created() {
        this.getOrdersList();
    }
})