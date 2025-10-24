import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';




export const columns: BasicColumn[] = [
  {
    title: 'ID',
    dataIndex: 'id',
    align: 'left',
    width: 150
  },
  {
    title: '结算状态',
    dataIndex: 'settleAccountsState',
    width: 150,
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '未结算', value: '2', color: 'orange' },
          { label: '已结算', value: '1', color: 'green' },
        ],
        true
      );
    },
  },
  {
    title: '操作人员',
    dataIndex: 'updateBy',
    width: 150
  },
  {
    title: '结算时间',
    dataIndex: 'updateTime',
    width: 150
  },
  {
    title: '所属上级推广',
    children: [
      {
        title: '会员ID',
        dataIndex: 'memberId',
        width: 150
      },
      {
        title: '会员昵称',
        dataIndex: 'memberName',
        width: 150
      },
      {
        title: '推广比例',
        dataIndex: 'taskRatio',
        width: 150
      },
      {
        title: '分成金额',
        dataIndex: 'divideAmount',
        width: 150
      },
    ]
  },
  {
    title: '获客信息',
    children: [
      {
        title: '会员ID',
        dataIndex: 'bindMemberId',
        width: 150
      },
      {
        title: '推广剧目',
        dataIndex: 'dramaName',
        width: 150
      },
      {
        title: '推广分类',
        dataIndex: 'divideType',
        width: 150
      },
      {
        title: '会员昵称',
        dataIndex: 'bindMemberName',
        width: 150
      },
      {
        title: '充值金额',
        dataIndex: 'unrealMoney',
        width: 150
      },
      {
        title: '充值类型',
        dataIndex: 'payMethod',
        width: 150
      },
      {
        title: '充值单号',
        dataIndex: 'orderSn',
        width: 150
      },
    ]
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '关键词搜索',
    field: 'searchValue',
    component: 'Input',
  },
  {
    label: '结算状态',
    field: 'settleAccountsState',
    component: 'JSelectInput',
    componentProps: {
      options: [
        { label: '未结算', value: '2' },
        { label: '已结算', value: '1' },
      ],
    },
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
