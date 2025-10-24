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
    title: '商品排序',
    dataIndex: 'sort',
    align: 'center',
  },
  {
    title: '商品标题',
    dataIndex: 'goodsName',
    align: 'center',
  },
  {
    title: '库存数量',
    dataIndex: 'goodsQuantity',
    align: 'center',
  },
  {
    title: '兑换上限',
    dataIndex: 'exchangeCeiling',
    align: 'center',
  },
  {
    title: '币值数量',
    dataIndex: 'currencyQuantity',
    align: 'center',
  },
  {
    title: '商品状态',
    dataIndex: 'goodsState',
    align: 'center',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '商品标题',
    field: 'memberId',
    component: 'Input',
    colProps: { span: 6 },
  },
];

//编辑表单
export const editFormSchemas: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '商品标题',
    field: 'goodsName',
    component: 'Input',
    required: true,
  },
  {
    label: '币值数量',
    field: 'currencyQuantity',
    component: 'Input',
    required: true,
  },
  {
    label: '兑换上限',
    field: 'exchangeCeiling',
    component: 'InputNumber',
    required: true,
  },
  {
    label: '库存数量',
    field: 'goodsQuantity',
    component: 'InputNumber',
    required: true,
  },
  {
    label: '商品排序',
    field: 'sort',
    component: 'InputNumber',
    required: true,
  },
  {
    label: '商品图片',
    field: 'goodsIcon',
    component: 'JUpload',
    slot: 'goodsImg',
    componentProps: {
      data: { custom: '1' },
    },
    required: true,
  },
  {
    label: '商品状态',
    field: 'goodsState',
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
