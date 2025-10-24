import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '分类名称',
    dataIndex: 'classifyName',
    align: 'left',
  },
  {
    title: '分类描述',
    width: 350,
    dataIndex: 'classifyDescribe',
  },
  {
    title: '分类状态',
    dataIndex: 'classifyStatus',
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
  {
    title: '排序',
    dataIndex: 'sort',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '分类名称',
    field: 'classifyName',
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
    label: '分类名称',
    field: 'classifyName',
    required: true,
    component: 'Input',
  },
  {
    label: '分类描述',
    field: 'classifyDescribe',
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
    label: '分类状态',
    field: 'classifyStatus',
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
