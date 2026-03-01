const base = {
    get() {
        return {
            url : "http://localhost:8080/xiaoyuanxinqingzhiyu/",
            name: "xiaoyuanxinqingzhiyu",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/xiaoyuanxinqingzhiyu/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于SpringBoot的校园心理健康服务平台"
        } 
    }
}
export default base
