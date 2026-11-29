module.exports = {
  lintOnSave: false,
  devServer: {
    port: 8088,
    open: true,
    proxy: {
      '/api': {
        target: 'http://127.0.0.1:8080/example',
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
