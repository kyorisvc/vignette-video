import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '协议名称',
    dataIndex: 'protocolName',
    width: 350,
    align: 'left',
  },
  {
    title: '跳转链接',
    dataIndex: 'protocolUrl',
  },
  {
    title: '协议状态',
    dataIndex: 'protocolStatus',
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
    label: '协议名称',
    field: 'protocolName',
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
    label: '协议名称',
    field: 'protocolName',
    required: true,
    component: 'Input',
  },
  {
    label: '跳转链接',
    field: 'protocolUrl',
    required: false,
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
    label: '协议状态',
    field: 'protocolStatus',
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
    label: '协议编辑',
    field: 'protocolDescribe',
    required: true,
    component: 'JEditor',
  },
];
