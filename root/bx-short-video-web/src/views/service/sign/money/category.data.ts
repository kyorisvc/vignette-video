import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
// import { render } from '/@/utils/common/renderUtils';

// export const orderDetailColumns: BasicColumn[] = [
//   {
//     title: '会员ID',
//     dataIndex: 'memberId',
//     align: 'left',
//   },
//   {
//     title: '会员昵称',
//     dataIndex: 'memberName',
//     align: 'left',
//   },
//   {
//     title: '订单编号',
//     dataIndex: 'orderSn',
//     width: 350,
//     align: 'left',
//   },
//   {
//     title: '订单创建时间',
//     dataIndex: 'generateTime',
//     width: 200,
//     align: 'left',
//   },
//   {
//     title: '支付金额',
//     dataIndex: 'payMoney',
//     align: 'left',
//   },
//   {
//     title: '支付方式',
//     dataIndex: 'payMethod',
//     align: 'left',
//   },
//   {
//     title: '支付状态',
//     dataIndex: 'payStatus',
//     customRender: ({ text }) => {
//       return render.renderDictNative(
//         text,
//         [
//           { label: '已支付', value: '1', color: 'green' },
//           { label: '未支付', value: '2', color: 'orange' },
//         ],
//         true
//       );
//     },
//     align: 'left',
//   },
//   {
//     title: '支付时间',
//     dataIndex: 'payTime',
//     width: 200,
//     align: 'left',
//   },
//
//   {
//     title: '消费剧目',
//     dataIndex: 'dramaName',
//     align: 'left',
//   },
//   {
//     title: '消费剧集',
//     dataIndex: 'dramaSeries',
//     align: 'left',
//   },
// ];

export const columns: BasicColumn[] = [
  {
    title: '会员名称',
    dataIndex: 'memberName',
    align: 'center',
  },
  {
    title: '兑换时间',
    dataIndex: 'exchangeTime',
    align: 'center',
  },
  {
    title: '兑换币值',
    dataIndex: 'currencyQuantity',
    align: 'center',
  },
  {
    title: '兑换虚拟币',
    dataIndex: 'virtualQuantity',
    align: 'center',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '会员名称',
    field: 'memberName',
    component: 'Input',
    colProps: { span: 6 },
  },
];

//编辑表单
export const editFormSchemas: FormSchema[] = [
  {
    label: '任务标题',
    field: 'username',
    component: 'Input',
    required: true,
  },
  {
    label: '任务描述',
    field: 'password',
    component: 'Input',
    required: true,
  },
  {
    label: '每次币值',
    field: 'username',
    component: 'InputNumber',
    required: true,
  },
  {
    label: '任务上限',
    field: 'password',
    component: 'InputNumber',
    required: true,
  },
  {
    label: '任务排序',
    field: 'username',
    component: 'InputNumber',
    required: true,
  },
  {
    label: '任务键值',
    field: 'password',
    component: 'Input',
    required: true,
  },
  {
    label: '任务状态',
    field: 'username',
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
    required: true,
  },
];
