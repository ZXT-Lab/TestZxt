import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import news from '@/views/modules/news/list'
	import orderevaluation from '@/views/modules/orderevaluation/list'
	import cancelorder from '@/views/modules/cancelorder/list'
	import students from '@/views/modules/students/list'
	import menu from '@/views/modules/menu/list'
	import vehiclemodels from '@/views/modules/vehiclemodels/list'
	import systemintro from '@/views/modules/systemintro/list'
	import groupbuyinginformation from '@/views/modules/groupbuyinginformation/list'
	import completedorder from '@/views/modules/completedorder/list'
	import vehicleinformation from '@/views/modules/vehicleinformation/list'
	import drivers from '@/views/modules/drivers/list'
	import config from '@/views/modules/config/list'
	import vehiclegroupbuying from '@/views/modules/vehiclegroupbuying/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/news',
		name: '公告资讯',
		component: news
	}
	,{
		path: '/orderevaluation',
		name: '订单评价',
		component: orderevaluation
	}
	,{
		path: '/cancelorder',
		name: '取消订单',
		component: cancelorder
	}
	,{
		path: '/students',
		name: '学生',
		component: students
	}
	,{
		path: '/menu',
		name: '菜单列表',
		component: menu
	}
	,{
		path: '/vehiclemodels',
		name: '车型',
		component: vehiclemodels
	}
	,{
		path: '/systemintro',
		name: '系统简介',
		component: systemintro
	}
	,{
		path: '/groupbuyinginformation',
		name: '拼单信息',
		component: groupbuyinginformation
	}
	,{
		path: '/completedorder',
		name: '完成订单',
		component: completedorder
	}
	,{
		path: '/vehicleinformation',
		name: '车辆信息',
		component: vehicleinformation
	}
	,{
		path: '/drivers',
		name: '司机',
		component: drivers
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/vehiclegroupbuying',
		name: '车辆拼团',
		component: vehiclegroupbuying
	}
	,{
		path: '/newstype',
		name: '公告资讯分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
