module.exports = {
    lintOnSave: false,
    devServer: {
        port: 8088,
        open: true,
        proxy: {
            '/api': {
                target: 'http://192.168.1.100:8090/SSM',
                ws: true,
                secure: false,
                changeOrigin: true,
                pathRewrite: {
                    '^/api': ''
                }
            }
        }
    }
}
