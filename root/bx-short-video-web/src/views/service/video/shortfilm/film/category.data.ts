import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { classifyOptions } from './category.api';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '海报',
    dataIndex: 'baseVideoPoster',
    width: 100,
    slots: { customRender: "img" }
  },
  {
    title: '剧目名称',
    dataIndex: 'baseVideoName',
  },
  {
    title: '上映年份',
    dataIndex: 'year',
  },
  {
    title: '总集数',
    dataIndex: 'total',
  },
  {
    title: '制作商',
    dataIndex: 'productionOrganisation',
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
    title: '修改人员',
    dataIndex: 'updateBy',
  },
  {
    title: '修改时间',
    dataIndex: 'updateTime',
  },
];

export const seriesColumns: BasicColumn[] = [
  {
    title: '海报',
    dataIndex: 'poster',
    width: 100,
    slots: { customRender: "img" }
  },
  {
    title: '文件名',
    dataIndex: 'videoName',
    width: 250,
    edit: true,
  },
  {
    title: '剧集序号',
    dataIndex: 'dramaSeries',
    width: 100,
    edit: true,
  },
  {
    title: '大小',
    dataIndex: 'size',
    width: 100,
    customRender: ({ record }) => {
      let result = "";
      if (record.size < 1024000) {
        result = Math.round(record.size / 1000 * 100) / 100 + "KB"
      } else {
        result = Math.round(record.size / 1000 / 1000 * 100) / 100 + "MB"
      }
      return result
    },
  },
  {
    title: '链接',
    dataIndex: 'link',
    width: 150,
  },
  {
    title: '创建人',
    dataIndex: 'createBy',
    width: 100,
  },
  {
    title: '创建事件',
    dataIndex: 'createTime',
    width: 100,
  },
  {
    title: '修改人',
    dataIndex: 'updateBy',
    width: 100,
  },
  {
    title: '修改事件',
    dataIndex: 'updateTime',
    width: 100,
  },
]

export const dramaColumns: BasicColumn[] = [
  {
    title: '剧目名称',
    dataIndex: 'dramaName',
    width: 300,
    align: 'left',
  },
  {
    title: '总集数',
    dataIndex: 'totalEpisodes',
    align: 'left',
  },
  {
    title: '已同步',
    dataIndex: 'syncCount',
    align: 'left',
  },
  {
    title: '未同步',
    dataIndex: 'unSyncCount',
    align: 'left',
  },
  {
    title: '创建时间',
    dataIndex: 'createTime',
    align: 'left',
  },
]

export const choiceColumns: BasicColumn[] = [
  {
    title: '剧目名称',
    dataIndex: 'dramaName',
    width: 250,
    align: 'left',
  },
  {
    title: '上传时间',
    dataIndex: 'createTime',
    align: 'left',
  },
]

export const upfileColumns: BasicColumn[] = [
  {
    title: '文件名',
    dataIndex: 'name',
    width: 300,
    align: 'left',
  },
  {
    title: '大小',
    dataIndex: 'size',
    customRender: ({ record }) => {
      let result = "";
      if (record.size < 1024000) {
        result = Math.round(record.size / 1000 * 100) / 100 + "KB"
      } else {
        result = Math.round(record.size / 1000 / 1000 * 100) / 100 + "MB"
      }
      return result
    },
  },
  {
    title: '上传状态',
    dataIndex: 'progress',
    slots: { customRender: 'progress' },
  },
  {
    title: '上传时间',
    dataIndex: 'createTime',
  },
];

export const seriesSearchFormSchema: FormSchema[] = [
  {
    label: '剧集名称',
    field: 'videoName',
    component: 'Input',
    colProps: { span: 6 },
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '剧目名称',
    field: 'baseVideoName',
    component: 'Input',
    colProps: { span: 6 },
  },
  /* {
    label: '剧目名称',
    field: 'dramaName',
    colProps: { span: 6 },
    component: 'ApiSelect',
    componentProps: {
      api: dramaOptions,
      resultField: 'list',
      labelField: 'baseVideoName',
      valueField: 'baseVideoName',
    }
  }, */
];

export const dramaFormSchema: FormSchema[] = [
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false,
  },
  {
    label: '剧目名称',
    field: 'baseVideoName',
    required: true,
    component: 'Input',
  },
  {
    label: '推荐语',
    field: 'recommendation',
    required: true,
    component: 'Input',
    componentProps: {
      maxlength: 12,
      showCount: true
    }
  },
  {
    label: '剧目简介',
    field: 'desp',
    required: true,
    component: 'InputTextArea',
    componentProps: {
      maxlength: 200,
      rows: 5,
      showCount: true
    }
  },
  {
    label: '上映年份',
    field: 'year',
    required: true,
    component: 'InputNumber',
  },
  {
    label: '剧目海报',
    field: 'baseVideoPoster',
    required: true,
    component: 'JUpload',
    slot: "baseVideoPoster",
    componentProps: {
      data: { custom: '1' }
    }
  },
  {
    field: 'localTags',
    label: '剧目标签',
    required: true,
    component: 'ApiSelect',
    componentProps: {
      api: classifyOptions,
      resultField: 'list',
      labelField: 'classifyName',
      valueField: 'classifyName',
    },
  },
  {
    label: '导演',
    field: 'director',
    required: true,
    component: 'Input',
    componentProps: {
      placeholder: "多个导演请用逗号分割"
    }
  },
  {
    label: '制作商',
    field: 'productionOrganisation',
    required: true,
    component: 'Input',
  },
  {
    label: '主要演员',
    field: 'actorInfo',
    required: true,
    slot: "actorInfo",
    component: 'Input',
  },
];

export const formSchema: FormSchema[] = [
  {
    label: '',
    field: 'baseFilmId',
    component: 'Input',
    show: false,
  },
  {
    label: '剧目名称',
    field: 'baseVideoName',
    required: true,
    component: 'Input',
    componentProps: {
      disabled: true,
    }
  },
  {
    label: '选择文件',
    field: 'videos',
    required: true,
    slot: "videos",
    component: 'JUpload',
    componentProps: {
      data: { custom: '1' }
    }
  },
];
