import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';
import { dramaOptions } from './category.api';

export const columns: BasicColumn[] = [
  {
    title: '剧目海报',
    dataIndex: 'dramaPoster',
    slots: { customRender: 'dramaPoster' },
  },
  {
    title: '剧目名称',
    dataIndex: 'dramaName',
  },
  {
    title: '剧目ID',
    dataIndex: 'dramaId',
  },
  {
    title: '归属平台',
    dataIndex: 'owningPlatform',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '微信', value: '1', color: 'green' },
          { label: '快手', value: '2', color: 'green' },
          { label: '抖音', value: '3', color: 'green' },
          { label: 'H5/APP', value: '4', color: 'green' },
        ],
        true
      );
    },
  },
  {
    title: '一级分佣比例(%)',
    dataIndex: 'oneLevelRatio',
  },
  {
    title: '二级分佣比例(%)',
    dataIndex: 'twoLevelRatio',
  },
  {
    title: '分佣总金额',
    dataIndex: 'divideAmount',
    customRender: ({ text }) => (text ? text : '0'),
  },
  {
    title: '推广总人数',
    dataIndex: 'publicizeNumber',
    customRender: ({ text }) => (text ? text : '0'),
  },
  {
    title: '消费人数',
    dataIndex: 'consumeNumber',
    customRender: ({ text }) => (text ? text : '0'),
  },
  {
    title: '消费金额',
    dataIndex: 'unrealMoney',
    customRender: ({ text }) => (text ? text : '0'),
  },
  {
    title: '创建人员',
    dataIndex: 'createBy',
  },
  {
    title: '创建时间',
    dataIndex: 'createTime',
  },
  {
    title: '备注',
    dataIndex: 'remarks',
  },
  {
    title: '附件',
    dataIndex: 'propertyName',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '剧目名称搜索',
    field: 'dramaName',
    component: 'Input',
  },
];

export const promotionFormSchema: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '推广说明',
    field: 'publicizeIllustrate',
    required: true,
    component: 'JEditor',
    componentProps: {
      height: '600px',
    },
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
    label: '所属平台',
    field: 'owningPlatform',
    required: true,
    component: 'RadioGroup',
    componentProps: ({ formModel }) => {
      return {
        options: [
          { label: '微信', value: 1 },
          { label: '快手', value: 2 },
          { label: '抖音', value: 3 },
          { label: 'H5/APP', value: 4 },
        ],
        onChange: () => {
          formModel.dramaId = undefined
        }
      }
    },
    defaultValue: 1,
  },
  {
    label: '选择剧目',
    field: 'dramaId',
    component: 'ApiSelect',
    required: true,
    componentProps: ({ formModel }) => {
      return {
        api: dramaOptions,
        resultField: 'list',
        labelField: "dramaName",
        valueField: "dramaId",
        params: { platform: formModel.owningPlatform }
      }
    },
  },
  {
    label: '一级分佣',
    field: 'oneLevelRatio',
    component: 'InputNumber',
    required: true,
    componentProps: {
      min: 0,
      placeholder: '设置一级分佣比例',
    },
  },
  {
    label: '二级分佣',
    field: 'twoLevelRatio',
    component: 'InputNumber',
    required: true,
    componentProps: {
      min: 0,
      placeholder: '设置二级分佣比例(设置为0代表二级不分佣)',
    },
  },
  {
    label: '网盘链接',
    field: 'linkUrl',
    required: true,
    component: 'Input',
  },
  {
    label: '分销状态',
    field: 'state',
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
