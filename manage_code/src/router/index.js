	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import yuangong from '@/views/yuangong/list'
	import kaoheziping from '@/views/kaoheziping/list'
	import yuangonghuping from '@/views/yuangonghuping/list'
	import lingdaopingfen from '@/views/lingdaopingfen/list'
	import users from '@/views/users/list'
	import kaohejieguo from '@/views/kaohejieguo/list'
	import xiaozupingfen from '@/views/xiaozupingfen/list'
	import kaoheleibie from '@/views/kaoheleibie/list'
	import kaohehuping from '@/views/kaohehuping/list'
	import zuzhang from '@/views/zuzhang/list'
	import qiyemingcheng from '@/views/qiyemingcheng/list'
	import shenqingfuping from '@/views/shenqingfuping/list'
	import danweilingdao from '@/views/danweilingdao/list'
	import kaohexiangmu from '@/views/kaohexiangmu/list'
	import config from '@/views/config/list'
	import chengjigonggao from '@/views/chengjigonggao/list'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/yuangong',
			name: '员工',
			component: yuangong
		}
		,{
			path: '/kaoheziping',
			name: '考核自评',
			component: kaoheziping
		}
		,{
			path: '/yuangonghuping',
			name: '员工互评',
			component: yuangonghuping
		}
		,{
			path: '/lingdaopingfen',
			name: '领导评分',
			component: lingdaopingfen
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/kaohejieguo',
			name: '考核结果',
			component: kaohejieguo
		}
		,{
			path: '/xiaozupingfen',
			name: '小组评分',
			component: xiaozupingfen
		}
		,{
			path: '/kaoheleibie',
			name: '考核类别',
			component: kaoheleibie
		}
		,{
			path: '/kaohehuping',
			name: '考核互评',
			component: kaohehuping
		}
		,{
			path: '/zuzhang',
			name: '组长',
			component: zuzhang
		}
		,{
			path: '/qiyemingcheng',
			name: '企业名称',
			component: qiyemingcheng
		}
		,{
			path: '/shenqingfuping',
			name: '申请复评',
			component: shenqingfuping
		}
		,{
			path: '/danweilingdao',
			name: '单位领导',
			component: danweilingdao
		}
		,{
			path: '/kaohexiangmu',
			name: '考核项目',
			component: kaohexiangmu
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/chengjigonggao',
			name: '成绩公告',
			component: chengjigonggao
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
