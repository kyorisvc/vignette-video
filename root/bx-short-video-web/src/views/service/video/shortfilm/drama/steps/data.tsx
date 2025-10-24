import { FormSchema } from '/@/components/Form';
import { classifyOptions } from '../category.api'
import { readonly } from 'vue';

export const step1Schemas: FormSchema[] = [
  {
    field: 'id',
    component: 'Input',
    label: '',
    required: false,
    ifShow: false
  },
  {
    field: 'dramaName',
    component: 'Input',
    label: '剧目名称',
    required: true,
  },
  {
    label: '短剧介绍',
    field: 'dramaDescribe',
    required: true,
    component: 'InputTextArea',
  },
  {
    field: 'dramaId',
    label: '剧目ID',
    required: false,
    helpMessage: "提审后由微信生成，不可编辑",
    component: 'Input',
    componentProps: {
      disabled: true
    }
  },
  {
    field: 'recommendationLanguage',
    component: 'Input',
    label: '推荐语',
    required: true,
  },
  {
    label: '总集数',
    field: 'totalEpisodes',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 1,
      readonly: true
    },
    defaultValue: 1
  },
  {
    label: '剧目海报',
    field: 'dramaPoster',
    required: true,
    slot: "dramaPoster",
    component: 'JUpload',
    componentProps: {
      data: { custom: "1" }
    },
  },
  {
    label: '推广海报',
    field: 'promotionPoster',
    required: true,
    slot: "promotionPoster",
    component: 'JUpload',
    componentProps: {
      data: { custom: "1" }
    }
  },
  {
    label: '主要演员',
    field: 'actorInfo',
    required: true,
    slot: "actorInfo",
    component: 'Input',
  },
  {
    field: 'producerName',
    component: 'Input',
    label: '制作方名称',
    required: true,
  },
  {
    field: 'qualificationsCategory',
    label: '剧目资质',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '已有《网络剧片发行许可证》', value: '1' },
        { label: '没有《网络剧片发行许可证》', value: '2' },
      ],
    },
    defaultValue: "1"
  },
  // {
  //   field: 'recordNumber',
  //   label: ' ',
  //   required: false,
  //   component: 'Input',
  //   componentProps: {
  //     placeholder: "请填写剧目备案编号，如：V350099992301401"
  //   },
  //   ifShow: ({ values }) => {
  //     return values.qualificationsCategory === '1'
  //   }
  // },
  {
    field: 'issuanceLicense',
    label: '发行许可证号',
    required: false,
    component: 'Input',
    componentProps: {
      placeholder: "请填写网络剧片发行许可证号。如：(沪)网剧审字(2024)001号"
    },
    ifShow: ({ values }) => {
      return values.qualificationsCategory === '1'
    }
  },
  {
    label: '剧目资质证明文件图片',
    field: 'issuanceLicensePhoto',
    required: false,
    slot: "issuanceLicensePhoto",
    component: 'JUpload',
    componentProps: {
      data: { custom: "1" }
    },
    ifShow: ({ values }) => {
      return values.qualificationsCategory === '1'
    }
  },
  {
    field: 'costOfProduction',
    label: '剧目制作成本(万元)',
    required: false,
    component: 'InputNumber',
    componentProps: {
      min: 0,
      placeholder: "请填写剧目制作成本"
    },
    ifShow: ({ values }) => {
      return values.qualificationsCategory === '2'
    }
  },
  {
    label: '成本配置比例情况报告',
    field: 'costCommitmentLetter',
    required: false,
    slot: "costCommitmentLetter",
    component: 'JUpload',
    componentProps: {
      data: { custom: "1" }
    },
    ifShow: ({ values }) => {
      return values.qualificationsCategory === '2'
    }
  },
  {
    label: '授权材料',
    field: 'licenseMaterial',
    required: true,
    slot: "licenseMaterial",
    component: 'JUpload',
    componentProps: {
      data: { custom: "1" }
    }
  },
];

export const step2Schemas: FormSchema[] = [
  {
    label: '短剧模式',
    field: 'dramaMode',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '免费模式', value: '1' },
        { label: '付费模式', value: '2' },
      ],
    },
    defaultValue: "1"
  },
  {
    label: '所属频道',
    field: 'dramaChannel',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '男生', value: '1' },
        { label: '女生', value: '2' },
      ],
    },
    defaultValue: "1"
  },
  {
    label: '短剧标志',
    field: 'dramaSign',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '推荐', value: '1' },
        { label: '精选', value: '2' },
      ],
    },
    defaultValue: "1"
  },
  {
    label: '解锁模式',
    field: 'unlockMode',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '看广告解锁', value: '1' },
        { label: '付费解锁', value: '2' },
      ],
    },
    defaultValue: "1",
    ifShow: ({ values }) => {
      return values['dramaMode'] === '2'
    }
  },
  {
    label: '免费起始剧集',
    field: 'dramaFreeStart',
    required: false,
    component: 'InputNumber',
    componentProps: {
      min: 0,
      max: 1
    },
    ifShow: ({ values }) => {
      return values['dramaMode'] === '2'
    },
  },
  {
    label: '免费结束剧集',
    field: 'dramaFreeEnd',
    required: false,
    component: 'InputNumber',
    componentProps: {
      min: 1
    },
    ifShow: ({ values }) => {
      return values['dramaMode'] === '2'
    },
  },
  {
    label: '解锁剧集',
    field: 'unlockNumber',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '1集', value: 1 },
        { label: '2集', value: 2 },
        { label: '3集', value: 3 },
        { label: '自定义', value: 4 },
      ],
    },
    ifShow: ({ values }) => {
      return values['dramaMode'] === '2'
    }
  },
  {
    field: 'dramaClassify',
    label: '短剧分类',
    required: true,
    component: 'ApiSelect',
    componentProps: {
      api: classifyOptions,
      resultField: 'list',
      labelField: 'classifyName',
      valueField: 'id',
    },
  },
  {
    field: 'regionClassify',
    label: '地区分类',
    required: false,
    component: 'JAreaSelect',
    componentProps: {
      level: 1
    }
  },
  {
    field: 'dramaYear',
    label: '所属年份',
    required: false,
    component: 'InputNumber',
    componentProps: {
      min: 0
    }
  },
  {
    field: 'onlineTime',
    label: '上线时间',
    required: false,
    component: 'DatePicker',
    componentProps: {
      format: "YYYY-MM-DD"
    }
  },
  {
    label: '授权时间',
    field: 'dramaAuthType',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '选择授权时间', value: '1' },
        { label: '长期', value: '2' },
      ],
    },
    defaultValue: "1"
  },
  {
    label: ' ',
    field: 'dateRangeSelect',
    component: 'RangeDate',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',
      //范围文本描述用集合
      placeholder: ['请选择开始日期', '请选择结束日期'],
    },
    ifShow: ({ values }) => {
      return values.dramaAuthType === '1'
    }
  },
];


export const step3Schemas: FormSchema[] = [
  {
    label: '短剧状态',
    field: 'dramaStatus',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '上架', value: '1' },
        { label: '下架', value: '0' },
      ],
    },
    defaultValue: "1"
  },
]