const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/cl9415398/front/index.html'
        }
    },
    getProjectName(){
        return {
            projectName: "企业绩效考核管理系统安全设计与实现"
        } 
    }
}
export default config
