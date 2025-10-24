import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { dramaOptions } from './category.api';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '轮播标题',
    dataIndex: 'title',
    align: 'center',
  },
  {
    title: '轮播标识',
    dataIndex: 'identifier',
    align: 'center',
    customRender: ({ text }) => {
      return render.renderDictNative(text, [{ label: '首页轮播', value: '0', color: 'green' }], true);
    },
  },
  {
    title: '关联剧目',
    dataIndex: 'dramaId',
    width: 350,
    align: 'center',
  },
  {
    title: '轮播状态',
    dataIndex: 'status',
    width: 200,
    align: 'center',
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
    align: 'center',
  },
  {
    title: '创建人员',
    dataIndex: 'createBy',
    align: 'center',
  },
  {
    title: '创建时间',
    dataIndex: 'createTime',
    width: 200,
    align: 'center',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '轮播标题',
    field: 'title',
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
    label: '轮播标识',
    field: 'identifier',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '剧目轮播', value: '0' },
        // { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '0',
  },
  {
    label: '轮播位置',
    field: 'position',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '首页轮播', value: '0' },
        // { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '0',
  },
  {
    label: '轮播标题',
    field: 'title',
    required: true,
    component: 'Input',
  },
  {
    label: '关联剧目',
    field: 'dramaId',
    required: true,
    component: 'ApiSelect',
    componentProps: {
      api: dramaOptions,
      resultField: 'list',
      labelField: 'dramaName',
      valueField: 'dramaId',
    },
  },
  {
    label: '设置排序',
    field: 'sort',
    required: true,
    component: 'Input',
  },
  {
    label: '轮播图片',
    field: 'url',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'carousel',
  },
  {
    label: '轮播状态',
    field: 'status',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
  },
];

export const detailSchema: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '轮播标识',
    field: 'identifier',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '剧目轮播', value: '0' },
        // { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '0',
    dynamicDisabled: ({ values }) => {
      return values.identifier != undefined;
    },
  },
  {
    label: '轮播位置',
    field: 'position',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '首页轮播', value: '0' },
        // { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '0',
    dynamicDisabled: ({ values }) => {
      return values.position != undefined;
    },
  },
  {
    label: '轮播标题',
    field: 'title',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.title != undefined;
    },
  },
  {
    label: '关联剧目',
    field: 'dramaId',
    required: true,
    component: 'ApiSelect',
    componentProps: {
      api: dramaOptions,
      resultField: 'list',
      labelField: 'dramaName',
      valueField: 'dramaId',
    },
    dynamicDisabled: ({ values }) => {
      return values.dramaId != undefined;
    },
  },
  {
    label: '设置排序',
    field: 'sort',
    required: true,
    component: 'Input',
    dynamicDisabled: ({ values }) => {
      return values.sort != undefined;
    },
  },
  {
    label: '轮播图片',
    field: 'url',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: 'image',
      data: { custom: '1' },
    },
    slot: 'carousel',
    dynamicDisabled: ({ values }) => {
      return values.url != undefined;
    },
  },
  {
    label: '轮播状态',
    field: 'status',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '禁用', value: '0' },
      ],
    },
    defaultValue: '1',
    dynamicDisabled: ({ values }) => {
      return values.status != undefined;
    },
  },
];
