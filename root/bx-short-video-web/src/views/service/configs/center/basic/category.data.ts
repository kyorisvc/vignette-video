import { FormSchema } from '/@/components/Table';

//----------------- 支付配置 ---------------------
export const formSchemaWechatPay: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '应用平台',
    field: 'platformType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: 'APP', value: '1' },
        { label: '小程序', value: '2' },
        { label: '公众号', value: '3' },
        { label: 'H5', value: '4' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: '商户号名称',
    field: 'merchantName',
    required: true,
    component: 'Input',
  },
  {
    label: '商户号',
    field: 'merchantId',
    required: true,
    component: 'Input',
  },
  {
    label: '商户证书',
    field: 'merchantCard',
    required: true,
    component: 'Input',
  },
  {
    label: '商户Key证书',
    field: 'merchantKeyCard',
    required: true,
    component: 'Input',
  },
];
export const formSchemaFakePay: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '支付开关',
    field: 'state',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
  },
  {
    label: 'AppKey',
    field: 'appSecret',
    required: true,
    component: 'Input',
  },
  {
    label: 'OfferId',
    field: 'offerId',
    required: true,
    component: 'Input',
  },
];

//----------------- 平台配置 ---------------------
//微信
export const formSchemaWechat: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
  },
  {
    label: '小程序名称',
    field: 'programName',
    required: true,
    component: 'Input',
  },
  {
    label: '版本号',
    field: '',
    required: true,
    component: 'Input',
  },
  {
    label: '首页主题',
    field: '',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [{ label: '默认', value: '1' }],
    },
    defaultValue: '1',
  },
  {
    label: '品牌标志',
    field: 'brandLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'brandLogo',
  },
  {
    label: '默认头像',
    field: 'themeLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'themeLogo',
  },
  {
    label: '头像背景',
    field: 'avatarLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'avatarLogo',
  },
  {
    label: '运营图标',
    field: 'operateLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'operationLogo',
  },
];

//快手
export const formSchemaKs: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
  },
  {
    label: '小程序名称',
    field: 'programName',
    required: true,
    component: 'Input',
  },
  {
    label: '版本号',
    field: '',
    required: true,
    component: 'Input',
  },
  {
    label: '首页主题',
    field: '',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [{ label: '默认', value: '1' }],
    },
    defaultValue: '1',
  },
  {
    label: '品牌标志',
    field: 'brandLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'brandLogo',
  },
  {
    label: '默认头像',
    field: 'themeLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'themeLogo',
  },
  {
    label: '头像背景',
    field: 'avatarLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'avatarLogo',
  },
  {
    label: '运营图标',
    field: 'operateLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'operationLogo',
  },
  {
    label: '运营标题',
    field: 'operateName',
    required: true,
    component: 'Input',
  },
];

//抖音
export const formSchemaDy: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
  },
  {
    label: '小程序名称',
    field: 'programName',
    required: true,
    component: 'Input',
  },
  {
    label: '版本号',
    field: '',
    required: true,
    component: 'Input',
  },
  {
    label: '首页主题',
    field: '',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [{ label: '默认', value: '1' }],
    },
    defaultValue: '1',
  },
  {
    label: '品牌标志',
    field: 'brandLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'brandLogo',
  },
  {
    label: '默认头像',
    field: 'themeLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'themeLogo',
  },
  {
    label: '头像背景',
    field: 'avatarLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'avatarLogo',
  },
  {
    label: '运营图标',
    field: 'operateLogo',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'operationLogo',
  },
];
//----------------- 基础配置 ---------------------
export const formSchemaSys: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
  },
  {
    label: '站点名称',
    field: 'siteName',
    required: true,
    component: 'Input',
  },
  {
    label: '版本编号',
    field: 'version',
    required: true,
    component: 'Input',
  },
  {
    label: '品牌标志',
    field: 'brandLogo',
    required: true,
    component: 'JUpload',
    slot: 'brandLogo',
    componentProps: {
      data: { custom: '1' },
    },
  },
];
export const formSchemaMember: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
  },
  {
    label: '会员开关',
    field: 'sysMemberState',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: '引导描述',
    field: 'remarks',
    required: true,
    component: 'Input',
  },
  {
    label: '会员背景',
    field: 'backgRound',
    required: true,
    component: 'JUpload',
    slot: 'backgRound',
    componentProps: {
      data: { custom: '1' },
    },
  },
  {
    label: '会员图标',
    field: 'backgLogo',
    required: true,
    component: 'JUpload',
    slot: 'backgLogo',
    componentProps: {
      data: { custom: '1' },
    },
  },
];
export const formSchemaStatic: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '存储类型',
    field: 'storageType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [{ label: '阿里云', value: '1' }],
    },
    defaultValue: '1',
  },
  {
    label: '存储开关',
    field: 'state',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: 'CDN地址',
    field: 'cdnUrl',
    required: true,
    component: 'Input',
  },
  {
    label: 'AccessKey ID',
    field: 'accessKeyId',
    required: true,
    component: 'Input',
  },
  {
    label: 'AccessKey Secret',
    field: 'accessKeySecret',
    required: true,
    component: 'Input',
  },
  {
    label: 'BucketName',
    field: 'bucketName',
    required: true,
    component: 'Input',
  },
  {
    label: 'Endpoint',
    field: 'endpoint',
    required: true,
    component: 'Input',
  },
  {
    label: '最大可传',
    field: 'passMax',
    required: true,
    component: 'InputNumber',
    helpMessage: '请填入允许用户上传的最大值(单位M)',
    componentProps: {
      min: 0,
      addonAfter: 'M',
    },
    defaultValue: 0,
  },
  {
    label: '同步删除',
    field: 'togetherDel',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: 'API接口使用云存储',
    field: 'applyState',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: '免登录上传',
    field: 'passType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: 'API', value: '1' },
        { label: '前台', value: '2' },
        { label: '后台', value: '3' },
      ],
    },
    defaultValue: '1',
  },
];
export const formSchemaRecharge: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
  },
  {
    label: '充值开关',
    field: 'rechargeState',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: '币值名称',
    field: 'currencyName',
    required: true,
    component: 'Input',
  },
  {
    label: '比例设置',
    field: 'proportSetUp',
    required: true,
    helpMessage: '填写100代表用户充值1元的实际消费等于100币，比例1:100',
    component: 'InputNumber',
    componentProps: {
      min: 1,
    },
    defaultValue: 1,
  },
  {
    label: '期限设置',
    field: 'termSetUp',
    required: true,
    helpMessage: '填写5代表用户充值赠送的虚拟币属于期限币，超过5天后自动到期并扣除',
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
];

//-------------------签到配置-----------------
export const formSchemaSign: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
  },
  {
    label: '签到开关',
    field: 'signInSwitch',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: '兑换商城',
    field: 'exchangeMall',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
  {
    label: '币值名称',
    field: 'currencyName',
    required: true,
    component: 'Input',
  },
  {
    label: '签到名称',
    field: 'signInName',
    required: true,
    component: 'Input',
  },
  {
    label: '签到图标',
    field: 'signInIcon',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'all',
      data: { custom: '1' },
    },
    slot: 'checkInIcon',
  },
  {
    label: '签到背景',
    field: 'signInBackground',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'checkInBackground',
  },
  {
    label: '任务名称',
    field: 'taskName',
    required: true,
    component: 'Input',
  },
  {
    label: '任务图标',
    field: 'taskIcon',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'all',
      data: { custom: '1' },
    },
    slot: 'missionIcon',
  },
  {
    label: '币值图标',
    field: 'currencyIcon',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'all',
      data: { custom: '1' },
    },
    slot: 'currencyValueIcon',
  },
  {
    label: '未领图标',
    field: 'receiveNoIcon',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'all',
      data: { custom: '1' },
    },
    slot: 'unclaimedIcon',
  },
  {
    label: '已领图标',
    field: 'receiveYesIcon',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'all',
      data: { custom: '1' },
    },
    slot: 'receivedIcon',
  },
  {
    label: '兑换比例',
    field: 'exchangeRatio',
    required: true,
    component: 'Input',
  },
];
