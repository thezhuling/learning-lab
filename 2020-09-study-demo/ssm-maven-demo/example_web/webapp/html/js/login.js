new Vue({
    el: '#app',
    data: {
        user_name: '',
        password: ''
    },
    methods: {
        login() {
            sendAxiosRequest({
                url: '/login',
                data: {
                    user_name: this.user_name,
                    password: this.password
                },
                method: 'POST',
                success: (response, code, msg) => {
                    if (code == 1) {
                        // location.href = "index.html"
                        console.log(response.data.token)
                        localStorage.setItem('token', response.data.token);
                        location.href = "index.html"
                    } else {
                        console.error(msg)
                    }
                }
            })
        }
    },
    created() {
    }
})
