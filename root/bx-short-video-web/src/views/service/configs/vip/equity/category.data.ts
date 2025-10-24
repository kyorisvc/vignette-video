import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '权益名称',
    dataIndex: 'equityName',
    width: 350,
    align: 'left',
  },
  {
    title: '权益描述',
    dataIndex: 'equityDescribe',
  },
  {
    title: '权益状态',
    dataIndex: 'equityStatus',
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
  {
    title: '排序',
    dataIndex: 'sort',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '权益名称',
    field: 'equityName',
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
    label: '权益名称',
    field: 'equityName',
    required: true,
    component: 'Input',
  },
  {
    label: '权益描述',
    field: 'equityDescribe',
    required: true,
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
    label: '权益图标',
    field: 'equityIcon',
    required: true,
    component: 'JImageUpload',
  },
  {
    label: '权益状态',
    field: 'equityStatus',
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
