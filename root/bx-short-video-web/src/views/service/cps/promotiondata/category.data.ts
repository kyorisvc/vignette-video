import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';


export const columns: BasicColumn[] = [
  {
    title: '会员ID',
    dataIndex: 'memberId',
    width: 120
  },
  {
    title: '会员昵称',
    dataIndex: 'memberName',
    width: 120
  },
  {
    title: '推广状态',
    dataIndex: 'state',
    width: 120,
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '禁用', value: '2', color: 'orange' },
          { label: '启用', value: '1', color: 'green' },
        ],
        true
      );
    },
  },
  {
    title: '财务数据',
    children: [
      {
        title: '可提现金额',
        dataIndex: 'canWithdrawAmount',
        width: 120
      },
      {
        title: '待结算金额',
        dataIndex: 'staySettlementAmount',
        width: 120
      },
    ]
  },
  {
    title: '推广数据',
    children: [
      {
        title: '今日分成金额',
        dataIndex: 'todayDivideAmount',
        width: 120
      },
      {
        title: '累积分成金额',
        dataIndex: 'accrueDivideAmount',
        width: 120
      },
      {
        title: '今日交易额',
        dataIndex: 'todayTradeAmount',
        width: 120
      },
      {
        title: '累积交易额',
        dataIndex: 'accrueTradeAmount',
        width: 120
      },
      {
        title: '今日推广人数',
        dataIndex: 'todayPublicizeNumber',
        width: 120
      },
      {
        title: '一级用户数',
        dataIndex: 'oneLevelNumber',
        width: 120
      },
      {
        title: '二级用户数',
        dataIndex: 'twoLevelNumber',
        width: 120
      },
      {
        title: '累积推广人数',
        dataIndex: 'accruePublicizeNumber',
        width: 120
      },
    ]
  },
  {
    title: '提现设置',
    children: [
      {
        title: '真实姓名',
        dataIndex: 'realName',
        width: 120
      },
      {
        title: '联系电话',
        dataIndex: 'phone',
        width: 120
      },
      {
        title: '微信收款码',
        dataIndex: 'paymentCode',
        width: 120,
        slots: { customRender: "paymentCode" }
      },
    ]
  },

];

export const searchFormSchema: FormSchema[] = [
  {
    label: '关键词搜索',
    field: 'searchValue',
    component: 'Input',
    colProps: { span: 6 },
  },
];

export const formSchema: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '道具标识',
    field: 'propertyFlag',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '虚拟支付', value: '1' },
        { label: '微信支付', value: '2' },
      ],
    },
    defaultValue: "1",
  },
  {
    label: '道具名称',
    field: 'propertyName',
    required: true,
    component: 'Input',
  },
  {
    label: '道具模式',
    field: 'propertyType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '天', value: '1' },
        { label: '周', value: '2' },
        { label: '月', value: '3' },
        { label: '年', value: '4' },
      ],
    },
    defaultValue: "1",
  },
  {
    label: '道具时长',
    field: 'propertyTimes',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
  {
    label: '道具原价',
    field: 'propertyOriginPrice',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
  {
    label: '道具金额',
    field: 'propertyPrice',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
  {
    label: '道具备注',
    field: 'propertyComment',
    required: true,
    component: 'Input',
  },
  {
    label: '排序',
    field: 'sort',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 1,
    },
    defaultValue: 1,
  },
  {
    label: '道具状态',
    field: 'status',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '停用', value: '0' },
      ],
    },
    defaultValue: "1",
  },
  {
    label: '道具图片',
    field: 'image',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: "image",
      data: { custom: "1" }
    },
    slot: "image"
  },

];
