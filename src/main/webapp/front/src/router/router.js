import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import studentsList from '../pages/students/list'
import studentsDetail from '../pages/students/detail'
import studentsAdd from '../pages/students/add'
import driversList from '../pages/drivers/list'
import driversDetail from '../pages/drivers/detail'
import driversAdd from '../pages/drivers/add'
import vehiclemodelsList from '../pages/vehiclemodels/list'
import vehiclemodelsDetail from '../pages/vehiclemodels/detail'
import vehiclemodelsAdd from '../pages/vehiclemodels/add'
import vehicleinformationList from '../pages/vehicleinformation/list'
import vehicleinformationDetail from '../pages/vehicleinformation/detail'
import vehicleinformationAdd from '../pages/vehicleinformation/add'
import vehiclegroupbuyingList from '../pages/vehiclegroupbuying/list'
import vehiclegroupbuyingDetail from '../pages/vehiclegroupbuying/detail'
import vehiclegroupbuyingAdd from '../pages/vehiclegroupbuying/add'
import groupbuyinginformationList from '../pages/groupbuyinginformation/list'
import groupbuyinginformationDetail from '../pages/groupbuyinginformation/detail'
import groupbuyinginformationAdd from '../pages/groupbuyinginformation/add'
import cancelorderList from '../pages/cancelorder/list'
import cancelorderDetail from '../pages/cancelorder/detail'
import cancelorderAdd from '../pages/cancelorder/add'
import completedorderList from '../pages/completedorder/list'
import completedorderDetail from '../pages/completedorder/detail'
import completedorderAdd from '../pages/completedorder/add'
import orderevaluationList from '../pages/orderevaluation/list'
import orderevaluationDetail from '../pages/orderevaluation/detail'
import orderevaluationAdd from '../pages/orderevaluation/add'
import chatmessageList from '../pages/chatmessage/list'
import chatmessageDetail from '../pages/chatmessage/detail'
import chatmessageAdd from '../pages/chatmessage/add'
import friendList from '../pages/friend/list'
import friendDetail from '../pages/friend/detail'
import friendAdd from '../pages/friend/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import systemintroList from '../pages/systemintro/list'
import systemintroDetail from '../pages/systemintro/detail'
import systemintroAdd from '../pages/systemintro/add'
import menuList from '../pages/menu/list'
import menuDetail from '../pages/menu/detail'
import menuAdd from '../pages/menu/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'students',
					component: studentsList
				},
				{
					path: 'studentsDetail',
					component: studentsDetail
				},
				{
					path: 'studentsAdd',
					component: studentsAdd
				},
				{
					path: 'drivers',
					component: driversList
				},
				{
					path: 'driversDetail',
					component: driversDetail
				},
				{
					path: 'driversAdd',
					component: driversAdd
				},
				{
					path: 'vehiclemodels',
					component: vehiclemodelsList
				},
				{
					path: 'vehiclemodelsDetail',
					component: vehiclemodelsDetail
				},
				{
					path: 'vehiclemodelsAdd',
					component: vehiclemodelsAdd
				},
				{
					path: 'vehicleinformation',
					component: vehicleinformationList
				},
				{
					path: 'vehicleinformationDetail',
					component: vehicleinformationDetail
				},
				{
					path: 'vehicleinformationAdd',
					component: vehicleinformationAdd
				},
				{
					path: 'vehiclegroupbuying',
					component: vehiclegroupbuyingList
				},
				{
					path: 'vehiclegroupbuyingDetail',
					component: vehiclegroupbuyingDetail
				},
				{
					path: 'vehiclegroupbuyingAdd',
					component: vehiclegroupbuyingAdd
				},
				{
					path: 'groupbuyinginformation',
					component: groupbuyinginformationList
				},
				{
					path: 'groupbuyinginformationDetail',
					component: groupbuyinginformationDetail
				},
				{
					path: 'groupbuyinginformationAdd',
					component: groupbuyinginformationAdd
				},
				{
					path: 'cancelorder',
					component: cancelorderList
				},
				{
					path: 'cancelorderDetail',
					component: cancelorderDetail
				},
				{
					path: 'cancelorderAdd',
					component: cancelorderAdd
				},
				{
					path: 'completedorder',
					component: completedorderList
				},
				{
					path: 'completedorderDetail',
					component: completedorderDetail
				},
				{
					path: 'completedorderAdd',
					component: completedorderAdd
				},
				{
					path: 'orderevaluation',
					component: orderevaluationList
				},
				{
					path: 'orderevaluationDetail',
					component: orderevaluationDetail
				},
				{
					path: 'orderevaluationAdd',
					component: orderevaluationAdd
				},
				{
					path: 'chatmessage',
					component: chatmessageList
				},
				{
					path: 'chatmessageDetail',
					component: chatmessageDetail
				},
				{
					path: 'chatmessageAdd',
					component: chatmessageAdd
				},
				{
					path: 'friend',
					component: friendList
				},
				{
					path: 'friendDetail',
					component: friendDetail
				},
				{
					path: 'friendAdd',
					component: friendAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'systemintro',
					component: systemintroList
				},
				{
					path: 'systemintroDetail',
					component: systemintroDetail
				},
				{
					path: 'systemintroAdd',
					component: systemintroAdd
				},
				{
					path: 'menu',
					component: menuList
				},
				{
					path: 'menuDetail',
					component: menuDetail
				},
				{
					path: 'menuAdd',
					component: menuAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
