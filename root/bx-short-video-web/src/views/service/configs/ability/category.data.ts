import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '功能名称',
    dataIndex: 'functionName',
    width: 350,
    align: 'left',
  },
  {
    title: '功能图标',
    dataIndex: 'functionLogo',
  },
  {
    title: '跳转链接',
    dataIndex: 'functionUrl',
  },
  {
    title: '功能状态',
    dataIndex: 'functionStatus',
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
    label: '功能名称',
    field: 'functionName',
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
    label: '功能名称',
    field: 'functionName',
    required: true,
    component: 'Input',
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
    label: '跳转链接',
    field: 'functionUrl',
    required: true,
    component: 'Input',
  },
  {
    label: '功能状态',
    field: 'functionStatus',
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
  {
    label: '功能图标',
    field: 'functionLogo',
    required: true,
    slot: "funcationLogo",
    component: 'JImageUpload'
  },
];
