import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '充值名称',
    dataIndex: 'packageName',
    align: 'left',
    width: 100,
  },
  {
    title: '充值图标',
    dataIndex: 'packageUrl',
    align: 'left',
    width: 120,
    slots: { customRender: "packageUrl" }
  },
  {
    title: '充值金额',
    dataIndex: 'packageMoney',
  },
  {
    title: '赠送币',
    dataIndex: 'giftCoins',
  },
  {
    title: '实际到账',
    dataIndex: 'actualReceipt',
  },
  {
    title: '充值描述',
    dataIndex: 'packageDescribe',
    width: 350,
  },
  {
    title: '设置排序',
    dataIndex: 'sort',
  },
  {
    title: '充值状态',
    dataIndex: 'packageStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '停用', value: '0', color: 'orange' },
          { label: '启用', value: '1', color: 'green' },
        ],
        true
      );
    },
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '充值名称',
    field: 'packageName',
    component: 'JInput',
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
    label: '充值名称',
    field: 'packageName',
    required: true,
    component: 'Input',
  },
  {
    label: '充值金额',
    field: 'packageMoney',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0
    },
    defaultValue: 0
  },
  {
    label: '赠送币',
    field: 'giftCoins',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0
    },
    defaultValue: 0
  },
  {
    label: '充值描述',
    field: 'packageDescribe',
    required: false,
    component: 'InputTextArea',
  },
  {
    label: '设置排序',
    field: 'sort',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 1
    },
    defaultValue: 1
  },
  {
    label: '充值图标',
    field: 'packageUrl',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'packageUrl',
  },
  {
    label: '充值状态',
    field: 'packageStatus',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '关闭', value: '0' },
      ],
    },
    defaultValue: "1"
  },
];
