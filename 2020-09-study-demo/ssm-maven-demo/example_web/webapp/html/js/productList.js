/**
 * @program: Example
 *
 * @description:
 *
 * @author: Zhuling
 *
 * @create: 2020-07-13 19:17
 */

new Vue({
    el: '#app',
    data: {
        list: [],
        page_size: 3,
        total_count: 0,
        current_page: 1,
        total_page: 0,
        page_size_arr: [1, 2, 3, 4, 5, 6]
    },
    methods: {
        getProductList() {
            sendAxiosRequest({
                url: '/rest/product/getProductList',
                data: {
                    current_page: this.current_page,
                    page_size: this.page_size
                },
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                success: (response, code, msg) => {
                    if (code == 1) {
                        this.list = response.data.data;
                        this.total_count = response.data.total_count;
                        this.total_page = response.data.total_page;
                    } else {
                        console.error(msg)
                    }
                }
            })
        },

        // 首页
        index_page() {
            this.current_page = 1;
            this.getProductList();
        },
        // 上一页
        previous_page() {
            if (this.current_page > 1) {
                this.current_page -= 1;
                this.getProductList();
            }
        },

        next_page() {  // 下一页
            if (this.current_page < this.total_page) {
                this.current_page += 1;
                this.getProductList();
            }
        },

        last_page() { // 尾页
            this.current_page = this.total_page;
            this.getOrdersList();
        },
        // 第几页
        find_page(count) {
            this.current_page = count;
            this.getProductList();
        },
        // 选择每页条数
        change_page_sizes() {
            let total = parseInt(this.total_count / this.page_size);
            if (this.total_count % this.page_size != 0) total += 1;
            if (this.current_page >= total) {
                this.current_page = total;
            }
            this.getOrdersList();
        }

    },
    created() {
        this.getProductList();
    }
})
