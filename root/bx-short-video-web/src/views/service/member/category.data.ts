import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';


export const orderDetailColumns: BasicColumn[] = [
  {
    title: '会员ID',
    dataIndex: 'memberId',
    align: 'left',
  },
  {
    title: '会员昵称',
    dataIndex: 'memberName',
    align: 'left',
  },
  {
    title: '订单编号',
    dataIndex: 'orderSn',
    width: 350,
    align: 'left',
  },
  {
    title: '订单创建时间',
    dataIndex: 'generateTime',
    width: 200,
    align: 'left',
  },
  {
    title: '支付金额',
    dataIndex: 'payMoney',
    align: 'left',
  },
  {
    title: '支付方式',
    dataIndex: 'payMethod',
    align: 'left',
  },
  {
    title: '支付状态',
    dataIndex: 'payStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '已支付', value: '1', color: 'green' },
          { label: '未支付', value: '2', color: 'orange' },
        ],
        true
      );
    },
    align: 'left',
  },
  {
    title: '支付时间',
    dataIndex: 'payTime',
    width: 200,
    align: 'left',
  },

  {
    title: '消费剧目',
    dataIndex: 'dramaName',
    align: 'left',
  },
  {
    title: '消费剧集',
    dataIndex: 'dramaSeries',
    align: 'left',
  },

]

export const columns: BasicColumn[] = [
  {
    title: '会员ID',
    dataIndex: 'memberId',
    align: 'left',
  },
  {
    title: '会员昵称',
    dataIndex: 'memberName',
    width: 350,
  },
  {
    title: '账户余额',
    dataIndex: '',
    children: [
      {
        title: '总计',
        dataIndex: 'totalBalance',
      },
      {
        title: '充值',
        dataIndex: 'unrealBalance',
      },
      {
        title: '赠送',
        dataIndex: 'giftsBalance',
      },
    ]
  },
  {
    title: '累积充值金额(元)',
    dataIndex: 'accumulatedRecharge',
  },
  {
    title: '累积消费（币）',
    dataIndex: 'accumulatedConsumption',
  },
  {
    title: '累积充值（币）',
    dataIndex: 'accumulatedUnreal',
  },
  {
    title: '累积赠送（币）',
    dataIndex: 'accumulatedGifts',
  },
  {
    title: '注册时间',
    dataIndex: 'registerTime',
    width: 200,
  },
  {
    title: '会员状态',
    dataIndex: 'memberStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '停用', value: '0', color: 'orange' },
          { label: '正常', value: '1', color: 'green' },
        ],
        true
      );
    },
  },

];

export const searchFormSchema: FormSchema[] = [
  {
    label: '会员ID',
    field: 'memberId',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    label: '会员昵称',
    field: 'memberName',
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
    label: '视频名称',
    field: 'videoName',
    required: true,
    component: 'Input',
  },
  {
    label: '视频时长',
    field: 'videoTime',
    required: true,
    component: 'Input',
  },
  {
    label: '发布者',
    field: 'videoPublisher',
    required: true,
    component: 'Input',
  },
  {
    label: '视频类型',
    field: 'videoType',
    required: true,
    component: 'Input',
  },
];
