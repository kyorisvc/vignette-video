import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '道具名称',
    dataIndex: 'packageName',
  },
  {
    title: '道具标识',
    dataIndex: 'propMark',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '虚拟支付', value: '1', color: 'orange' },
          { label: '微信支付', value: '2', color: 'green' },
        ],
        true
      );
    },
  },
  {
    title: '道具金额',
    dataIndex: 'packageMoney',
  },
  {
    title: '道具原价',
    dataIndex: 'packagePrice',
  },
  {
    title: '道具时长',
    dataIndex: 'packageDuration',
  },
  {
    title: '道具模式',
    dataIndex: 'packageType',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '天', value: '0', color: 'blue' },
          { label: '周', value: '1', color: 'blue' },
          { label: '月', value: '2', color: 'blue' },
          { label: '年', value: '3', color: 'blue' },
        ],
        true
      );
    },
  },
  {
    title: '道具描述',
    dataIndex: 'packageDescribe',
    width: 350,
  },
  {
    title: '道具状态',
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
  {
    title: '排序',
    dataIndex: 'sort',
  },
  {
    title: '道具图片',
    dataIndex: 'itemUrl',
    width: 100,
    slots: { customRender: "itemUrl" }
  },
  {
    title: '充值图标',
    dataIndex: 'packageUrl',
    width: 100,
    slots: { customRender: "packageUrl" }
  },
  {
    title: '上传状态',
    dataIndex: 'uploadStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '上传中', value: '0', color: 'green' },
          { label: '已存在', value: '1', color: 'orange' },
          { label: '上传成功', value: '2', color: 'blue' },
          { label: '上传失败', value: '3', color: 'red' },
          { label: '未上传', value: '4', color: 'red' },
        ],
        true
      );
    },
  },
  {
    title: '上传失败原因',
    dataIndex: 'uploadErrmsg',
  },
  {
    title: '发布状态',
    dataIndex: 'publishStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '上传中', value: '0', color: 'green' },
          { label: '已存在', value: '1', color: 'orange' },
          { label: '发布成功', value: '2', color: 'blue' },
          { label: '发布失败', value: '3', color: 'red' },
          { label: '未发布', value: '3', color: 'black' },
        ],
        true
      );
    },
  },
  {
    title: '发布失败原因',
    dataIndex: 'publishErrmsg',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '道具名称',
    field: 'packageName',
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
    label: '道具名称',
    field: 'packageName',
    required: true,
    component: 'Input',
  },
  {
    label: '道具标识',
    field: 'propMark',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '虚拟支付', value: 1 },
        { label: '微信支付', value: 2 },
      ],
    },
    defaultValue: 1,
  },
  {
    label: '道具模式',
    field: 'packageType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '天', value: '1' },
        { label: '周', value: '2' },
        { label: '月', value: '3' },
        { label: '年', value: '4' },
      ],
    },
    defaultValue: "1"
  },
  {
    label: '道具时长',
    field: 'packageDuration',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0
    },
    defaultValue: 0
  },
  {
    label: '道具原价(元)',
    field: 'packagePrice',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0
    },
    defaultValue: 0
  },
  {
    label: '道具金额(元)',
    field: 'packageMoney',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0
    },
    defaultValue: 0
  },
  {
    label: '道具描述',
    field: 'packageDescribe',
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
    label: '道具状态',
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
  {
    label: '道具图片',
    field: 'itemUrl',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: "image",
      data: { custom: "1" }
    },
    slot: "itemUrl"
  },
  {
    label: '充值图标',
    field: 'packageUrl',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: "image",
      data: { custom: "1" }
    },
    slot: "packageUrl"
  },
];
