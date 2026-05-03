export default {
	baseUrl: 'http://localhost:8080/ssm8e3xx834/',
	name: '/ssm8e3xx834',
	indexNav: [
// frontMenu com.jlwl.entity.Menu@7c0e99b
		{
			name: '车辆拼团',
			url: '/index/vehiclegroupbuying',
		},
		{
			name: '公告资讯',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '公告资讯',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
