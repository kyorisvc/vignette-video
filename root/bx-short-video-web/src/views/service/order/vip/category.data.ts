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
    width: 200,
  },
  {
    title: '会员昵称',
    dataIndex: 'memberName',
  },
  {
    title: '充值会员金额',
    dataIndex: 'unrealMoney',
  },
  {
    title: '套餐时长',
    dataIndex: 'packageDuration',
    customRender: ({ record }) => {
      return record.packageDuration + record.packageType_dictText
    }
  },
  {
    title: '支付方式',
    dataIndex: 'payMethod',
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
