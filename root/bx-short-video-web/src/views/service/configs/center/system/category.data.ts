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
    label: '归属部门',
    field: 'departId',
    required: true,
    component: 'JSelectDept',
    slot: 'departId',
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
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '商户号名称',
    field: 'merchantName',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '商户号',
    field: 'merchantId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '商户证书',
    field: 'merchantCard',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '商户Key证书',
    field: 'merchantKeyCard',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
];
// 推广配置
export const formSchemaPromotion: FormSchema[] = [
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
    label: '推广开关',
    field: 'promotionStatus',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '一级比例',
    field: 'firstRatio',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
      addonAfter: '%',
    },
    helpMessage: '请填入整数，例如：30%',
    defaultValue: 0,
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '二级比例',
    field: 'secondRatio',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
      addonAfter: '%',
    },
    helpMessage: '请填入整数，例如：30%',
    defaultValue: 0,
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '绑定期限',
    field: 'promotionBindType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '无限制', value: '1' },
        { label: '设置日期', value: '2' },
      ],
    },
    defaultValue: '1',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: ' ',
    field: 'promotionBindDays',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
      addonAfter: '天',
    },
    defaultValue: 1,
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
    ifShow: ({ values }) => {
      return values.promotionBindType == '2';
    },
  },
];
// 虚拟支付配置
export const formSchemaFakePay: FormSchema[] = [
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
    label: '支付开关',
    field: 'virtualPayStatus',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: "1" },
        { label: '禁用', value: "0" },
      ],
    },
    defaultValue: "1",
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '支付环境',
    field: 'env',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '测试', value: 1 },
        { label: '正式', value: 0 },
      ],
    },
    defaultValue: 1,
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '沙箱AppKey',
    field: 'appKeySandbox',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '现网AppKey',
    field: 'appKeyFormal',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'OfferId',
    field: 'offerId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '原始ID',
    field: 'appProtoId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '温馨提示',
    field: 'tips',
    required: false,
    component: 'Input',
    componentProps: {
      disabled: true,
    },
    render: () => {
      return '微短剧类目小程序需要配置虚拟支付，开通方式详见：https://developers.weixin.qq.com/miniprogram/dev/platform-capabilities/industry/virtual-payment.html#_1-2-%E5%BC%80%E9%80%9A%E5%85%A5%E5%8F%A3 ，开通后需要配置消息推送，在小程序后台开发管理-开发设置-消息推送设置，消息推送和微信公众号的服务器配置方法一样，服务器地址填写程序后台-剧场配置-平台配置-微信公众号里的服务器地址，令牌和加密秘钥自行设置，可以随便输入，只要按照提示的位数够就可以。 程序后台的令牌和加密秘钥需要和小程序后台消息推送里设置的一样。消息加密方式为明文模式，数据格式为JSON';
    },
  },
];

//抖音配置
export const formSchemaDyPay: FormSchema[] = [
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
    label: '支付开关',
    field: 'payStatus',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: 1 },
        { label: '禁用', value: 0 },
      ],
    },
    defaultValue: 1,
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppSecret',
    field: 'appSecret',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '平台公钥',
    field: 'platformPublicKey',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '应用公钥',
    field: 'applyPublicKey',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '应用私钥',
    field: 'applyKey',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '公钥版本',
    field: 'publicKeyVersion',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '支付回调URL',
    field: 'notifyUrl',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '温馨提示',
    field: 'tips',
    required: false,
    component: 'Input',
    componentProps: {
      disabled: true,
    },
    render: () => {
      return '微短剧类目小程序需要配置虚拟支付，开通方式详见：https://developers.weixin.qq.com/miniprogram/dev/platform-capabilities/industry/virtual-payment.html#_1-2-%E5%BC%80%E9%80%9A%E5%85%A5%E5%8F%A3 ，开通后需要配置消息推送，在小程序后台开发管理-开发设置-消息推送设置，消息推送和微信公众号的服务器配置方法一样，服务器地址填写程序后台-剧场配置-平台配置-微信公众号里的服务器地址，令牌和加密秘钥自行设置，可以随便输入，只要按照提示的位数够就可以。 程序后台的令牌和加密秘钥需要和小程序后台消息推送里设置的一样。消息加密方式为明文模式，数据格式为JSON';
    },
  },
];

//快手支付
export const formSchemaKsPay: FormSchema[] = [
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
    label: '支付开关',
    field: 'payStatus',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: 1 },
        { label: '禁用', value: 0 },
      ],
    },
    defaultValue: 1,
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppSecret',
    field: 'appSecret',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '支付回调URL',
    field: 'notifyUrl',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
];

//----------------- 平台配置 ---------------------
//微信小程序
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
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppSecret',
    field: 'appSecret',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '配置域名',
    field: 'domainUrl',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '版本号',
    field: 'version',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
];

//公众号
export const formSchemaGzh: FormSchema[] = [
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
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppSecret',
    field: 'appSecret',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
];

//抖音小程序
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
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppSecret',
    field: 'appSecret',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
];

//快手小程序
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
    label: 'AppID',
    field: 'appId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AppSecret',
    field: 'appSecret',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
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
    componentProps: {
      fileType: 'image',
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
    label: '会员开关',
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
    label: '引导描述',
    field: 'remarks',
    required: true,
    component: 'Input',
  },
  {
    label: '会员背景',
    field: 'backgRound',
    required: true,
    component: 'JImageUpload',
  },
  {
    label: '会员图标',
    field: 'backgLogo',
    required: true,
    component: 'JImageUpload',
  },
];
// 云存储配置
export const formSchemaStatic: FormSchema[] = [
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
    label: '存储类型',
    field: 'storageType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [{ label: '阿里云', value: '1' }],
    },
    defaultValue: '1',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: '存储开关',
    field: 'storageStatus',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'CDN地址',
    field: 'cdnUrl',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AccessKey ID',
    field: 'accessKeyId',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'AccessKey Secret',
    field: 'accessKeySecret',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'BucketName',
    field: 'bucketName',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
  },
  {
    label: 'Endpoint',
    field: 'endpoint',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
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
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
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
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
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
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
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
    dynamicDisabled: ({ values }) => {
      return values.departId == undefined;
    },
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
    label: '充值开关',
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
    label: '币值名称',
    field: 'currencyName',
    required: true,
    component: 'Input',
  },
  {
    label: '比例设置',
    field: 'proportSetUp',
    required: true,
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
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
];
