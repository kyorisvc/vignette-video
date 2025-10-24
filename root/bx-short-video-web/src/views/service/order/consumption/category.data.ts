import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '订单编号',
    dataIndex: 'orderSn',
    width: 350,
    align: 'left',
  },
  {
    title: '会员ID',
    dataIndex: 'memberId',
  },
  {
    title: '会员昵称',
    dataIndex: 'memberName',
  },
  {
    title: '消费',
    dataIndex: 'payMoney',
  },
  {
    title: '剧目名称',
    dataIndex: 'dramaName',
    customRender: ({ record }) => {
      const name = record.dramaSeries.split("-")
      return name ? name[0] : ""
    },
  },
  {
    title: '剧集',
    dataIndex: 'dramaSeries',
    width:250
  },
  {
    title: '消费类型',
    dataIndex: 'payType',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '单集', value: '1', color: 'blue' },
          { label: '广告解锁', value: '2', color: 'blue' },
          { label: 'VIP会员', value: '3', color: 'blue' },
        ],
        true
      );
    },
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
  },
  {
    title: '生成时间',
    dataIndex: 'generateTime',
  },
  {
    title: '支付时间',
    dataIndex: 'payTime',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '订单编号',
    field: 'orderSn',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    label: '会员昵称',
    field: 'memberName',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    label: '剧目名称',
    field: 'dramaName',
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
