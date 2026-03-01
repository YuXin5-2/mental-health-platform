import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import ExamPaper from '../pages/exam/examPaper'
import Exam from '../pages/exam/exam'
import ExamList from '../pages/exam/examList'
import ExamRecord from '../pages/exam/examRecord'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import xueshengList from '../pages/xuesheng/list'
import xueshengDetail from '../pages/xuesheng/detail'
import xueshengAdd from '../pages/xuesheng/add'
import xinlilaoshiList from '../pages/xinlilaoshi/list'
import xinlilaoshiDetail from '../pages/xinlilaoshi/detail'
import xinlilaoshiAdd from '../pages/xinlilaoshi/add'
import yuyuexinxiList from '../pages/yuyuexinxi/list'
import yuyuexinxiDetail from '../pages/yuyuexinxi/detail'
import yuyuexinxiAdd from '../pages/yuyuexinxi/add'
import huodongfenleiList from '../pages/huodongfenlei/list'
import huodongfenleiDetail from '../pages/huodongfenlei/detail'
import huodongfenleiAdd from '../pages/huodongfenlei/add'
import huodongxinxiList from '../pages/huodongxinxi/list'
import huodongxinxiDetail from '../pages/huodongxinxi/detail'
import huodongxinxiAdd from '../pages/huodongxinxi/add'
import canyuhuodongList from '../pages/canyuhuodong/list'
import canyuhuodongDetail from '../pages/canyuhuodong/detail'
import canyuhuodongAdd from '../pages/canyuhuodong/add'
import huodongfankuiList from '../pages/huodongfankui/list'
import huodongfankuiDetail from '../pages/huodongfankui/detail'
import huodongfankuiAdd from '../pages/huodongfankui/add'
import xinliceshiList from '../pages/xinliceshi/list'
import xinliceshiDetail from '../pages/xinliceshi/detail'
import xinliceshiAdd from '../pages/xinliceshi/add'
import canjiaceshiList from '../pages/canjiaceshi/list'
import canjiaceshiDetail from '../pages/canjiaceshi/detail'
import canjiaceshiAdd from '../pages/canjiaceshi/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'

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
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'examPaper',
					component: ExamPaper
				},
				{
					path: 'examList',
					component:ExamList
				},
				{
					path: 'examRecord/:type',
					component:ExamRecord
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
					path: 'xuesheng',
					component: xueshengList
				},
				{
					path: 'xueshengDetail',
					component: xueshengDetail
				},
				{
					path: 'xueshengAdd',
					component: xueshengAdd
				},
				{
					path: 'xinlilaoshi',
					component: xinlilaoshiList
				},
				{
					path: 'xinlilaoshiDetail',
					component: xinlilaoshiDetail
				},
				{
					path: 'xinlilaoshiAdd',
					component: xinlilaoshiAdd
				},
				{
					path: 'yuyuexinxi',
					component: yuyuexinxiList
				},
				{
					path: 'yuyuexinxiDetail',
					component: yuyuexinxiDetail
				},
				{
					path: 'yuyuexinxiAdd',
					component: yuyuexinxiAdd
				},
				{
					path: 'huodongfenlei',
					component: huodongfenleiList
				},
				{
					path: 'huodongfenleiDetail',
					component: huodongfenleiDetail
				},
				{
					path: 'huodongfenleiAdd',
					component: huodongfenleiAdd
				},
				{
					path: 'huodongxinxi',
					component: huodongxinxiList
				},
				{
					path: 'huodongxinxiDetail',
					component: huodongxinxiDetail
				},
				{
					path: 'huodongxinxiAdd',
					component: huodongxinxiAdd
				},
				{
					path: 'canyuhuodong',
					component: canyuhuodongList
				},
				{
					path: 'canyuhuodongDetail',
					component: canyuhuodongDetail
				},
				{
					path: 'canyuhuodongAdd',
					component: canyuhuodongAdd
				},
				{
					path: 'huodongfankui',
					component: huodongfankuiList
				},
				{
					path: 'huodongfankuiDetail',
					component: huodongfankuiDetail
				},
				{
					path: 'huodongfankuiAdd',
					component: huodongfankuiAdd
				},
				{
					path: 'xinliceshi',
					component: xinliceshiList
				},
				{
					path: 'xinliceshiDetail',
					component: xinliceshiDetail
				},
				{
					path: 'xinliceshiAdd',
					component: xinliceshiAdd
				},
				{
					path: 'canjiaceshi',
					component: canjiaceshiList
				},
				{
					path: 'canjiaceshiDetail',
					component: canjiaceshiDetail
				},
				{
					path: 'canjiaceshiAdd',
					component: canjiaceshiAdd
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
					path: 'aboutus',
					component: aboutusList
				},
				{
					path: 'aboutusDetail',
					component: aboutusDetail
				},
				{
					path: 'aboutusAdd',
					component: aboutusAdd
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
		{
			path: '/exam',
			component: Exam
		}
	]
})
