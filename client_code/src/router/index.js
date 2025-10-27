import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import yuangongList from '@/views/pages/yuangong/list'
import yuangongDetail from '@/views/pages/yuangong/formModel'
import yuangongAdd from '@/views/pages/yuangong/formAdd'
import yuangongRegister from '@/views/pages/yuangong/register'
import yuangongCenter from '@/views/pages/yuangong/center'
import zuzhangList from '@/views/pages/zuzhang/list'
import zuzhangDetail from '@/views/pages/zuzhang/formModel'
import zuzhangAdd from '@/views/pages/zuzhang/formAdd'
import zuzhangRegister from '@/views/pages/zuzhang/register'
import zuzhangCenter from '@/views/pages/zuzhang/center'
import danweilingdaoList from '@/views/pages/danweilingdao/list'
import danweilingdaoDetail from '@/views/pages/danweilingdao/formModel'
import danweilingdaoAdd from '@/views/pages/danweilingdao/formAdd'
import danweilingdaoRegister from '@/views/pages/danweilingdao/register'
import danweilingdaoCenter from '@/views/pages/danweilingdao/center'
import qiyemingchengList from '@/views/pages/qiyemingcheng/list'
import qiyemingchengDetail from '@/views/pages/qiyemingcheng/formModel'
import qiyemingchengAdd from '@/views/pages/qiyemingcheng/formAdd'
import kaoheleibieList from '@/views/pages/kaoheleibie/list'
import kaoheleibieDetail from '@/views/pages/kaoheleibie/formModel'
import kaoheleibieAdd from '@/views/pages/kaoheleibie/formAdd'
import kaohexiangmuList from '@/views/pages/kaohexiangmu/list'
import kaohexiangmuDetail from '@/views/pages/kaohexiangmu/formModel'
import kaohexiangmuAdd from '@/views/pages/kaohexiangmu/formAdd'
import kaohezipingList from '@/views/pages/kaoheziping/list'
import kaohezipingDetail from '@/views/pages/kaoheziping/formModel'
import kaohezipingAdd from '@/views/pages/kaoheziping/formAdd'
import kaohehupingList from '@/views/pages/kaohehuping/list'
import kaohehupingDetail from '@/views/pages/kaohehuping/formModel'
import kaohehupingAdd from '@/views/pages/kaohehuping/formAdd'
import yuangonghupingList from '@/views/pages/yuangonghuping/list'
import yuangonghupingDetail from '@/views/pages/yuangonghuping/formModel'
import yuangonghupingAdd from '@/views/pages/yuangonghuping/formAdd'
import xiaozupingfenList from '@/views/pages/xiaozupingfen/list'
import xiaozupingfenDetail from '@/views/pages/xiaozupingfen/formModel'
import xiaozupingfenAdd from '@/views/pages/xiaozupingfen/formAdd'
import lingdaopingfenList from '@/views/pages/lingdaopingfen/list'
import lingdaopingfenDetail from '@/views/pages/lingdaopingfen/formModel'
import lingdaopingfenAdd from '@/views/pages/lingdaopingfen/formAdd'
import kaohejieguoList from '@/views/pages/kaohejieguo/list'
import kaohejieguoDetail from '@/views/pages/kaohejieguo/formModel'
import kaohejieguoAdd from '@/views/pages/kaohejieguo/formAdd'
import chengjigonggaoList from '@/views/pages/chengjigonggao/list'
import chengjigonggaoDetail from '@/views/pages/chengjigonggao/formModel'
import chengjigonggaoAdd from '@/views/pages/chengjigonggao/formAdd'
import shenqingfupingList from '@/views/pages/shenqingfuping/list'
import shenqingfupingDetail from '@/views/pages/shenqingfuping/formModel'
import shenqingfupingAdd from '@/views/pages/shenqingfuping/formAdd'
import menuList from '@/views/pages/menu/list'
import menuDetail from '@/views/pages/menu/formModel'
import menuAdd from '@/views/pages/menu/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'yuangongList',
			component: yuangongList
		}, {
			path: 'yuangongDetail',
			component: yuangongDetail
		}, {
			path: 'yuangongAdd',
			component: yuangongAdd
		}
		, {
			path: 'yuangongCenter',
			component: yuangongCenter
		}
		, {
			path: 'zuzhangList',
			component: zuzhangList
		}, {
			path: 'zuzhangDetail',
			component: zuzhangDetail
		}, {
			path: 'zuzhangAdd',
			component: zuzhangAdd
		}
		, {
			path: 'zuzhangCenter',
			component: zuzhangCenter
		}
		, {
			path: 'danweilingdaoList',
			component: danweilingdaoList
		}, {
			path: 'danweilingdaoDetail',
			component: danweilingdaoDetail
		}, {
			path: 'danweilingdaoAdd',
			component: danweilingdaoAdd
		}
		, {
			path: 'danweilingdaoCenter',
			component: danweilingdaoCenter
		}
		, {
			path: 'qiyemingchengList',
			component: qiyemingchengList
		}, {
			path: 'qiyemingchengDetail',
			component: qiyemingchengDetail
		}, {
			path: 'qiyemingchengAdd',
			component: qiyemingchengAdd
		}
		, {
			path: 'kaoheleibieList',
			component: kaoheleibieList
		}, {
			path: 'kaoheleibieDetail',
			component: kaoheleibieDetail
		}, {
			path: 'kaoheleibieAdd',
			component: kaoheleibieAdd
		}
		, {
			path: 'kaohexiangmuList',
			component: kaohexiangmuList
		}, {
			path: 'kaohexiangmuDetail',
			component: kaohexiangmuDetail
		}, {
			path: 'kaohexiangmuAdd',
			component: kaohexiangmuAdd
		}
		, {
			path: 'kaohezipingList',
			component: kaohezipingList
		}, {
			path: 'kaohezipingDetail',
			component: kaohezipingDetail
		}, {
			path: 'kaohezipingAdd',
			component: kaohezipingAdd
		}
		, {
			path: 'kaohehupingList',
			component: kaohehupingList
		}, {
			path: 'kaohehupingDetail',
			component: kaohehupingDetail
		}, {
			path: 'kaohehupingAdd',
			component: kaohehupingAdd
		}
		, {
			path: 'yuangonghupingList',
			component: yuangonghupingList
		}, {
			path: 'yuangonghupingDetail',
			component: yuangonghupingDetail
		}, {
			path: 'yuangonghupingAdd',
			component: yuangonghupingAdd
		}
		, {
			path: 'xiaozupingfenList',
			component: xiaozupingfenList
		}, {
			path: 'xiaozupingfenDetail',
			component: xiaozupingfenDetail
		}, {
			path: 'xiaozupingfenAdd',
			component: xiaozupingfenAdd
		}
		, {
			path: 'lingdaopingfenList',
			component: lingdaopingfenList
		}, {
			path: 'lingdaopingfenDetail',
			component: lingdaopingfenDetail
		}, {
			path: 'lingdaopingfenAdd',
			component: lingdaopingfenAdd
		}
		, {
			path: 'kaohejieguoList',
			component: kaohejieguoList
		}, {
			path: 'kaohejieguoDetail',
			component: kaohejieguoDetail
		}, {
			path: 'kaohejieguoAdd',
			component: kaohejieguoAdd
		}
		, {
			path: 'chengjigonggaoList',
			component: chengjigonggaoList
		}, {
			path: 'chengjigonggaoDetail',
			component: chengjigonggaoDetail
		}, {
			path: 'chengjigonggaoAdd',
			component: chengjigonggaoAdd
		}
		, {
			path: 'shenqingfupingList',
			component: shenqingfupingList
		}, {
			path: 'shenqingfupingDetail',
			component: shenqingfupingDetail
		}, {
			path: 'shenqingfupingAdd',
			component: shenqingfupingAdd
		}
		, {
			path: 'menuList',
			component: menuList
		}, {
			path: 'menuDetail',
			component: menuDetail
		}, {
			path: 'menuAdd',
			component: menuAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yuangongRegister',
		component: yuangongRegister
	}
	,{
		path: '/zuzhangRegister',
		component: zuzhangRegister
	}
	,{
		path: '/danweilingdaoRegister',
		component: danweilingdaoRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
