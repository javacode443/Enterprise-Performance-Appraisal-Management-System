const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '考核项目管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'考核项目',
							url:'/index/kaohexiangmuList'
						},
					]
				},
				{
					name: '成绩公告管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'成绩公告',
							url:'/index/chengjigonggaoList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: "企业绩效考核管理系统安全设计与实现"
        } 
    }
}
export default config
