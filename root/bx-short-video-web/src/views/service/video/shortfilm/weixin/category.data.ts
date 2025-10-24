import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { dramaOptions } from './category.api';
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '短剧封面',
    dataIndex: 'cover',
    width: 100,
    slots: { customRender: "cover" }
  },
  {
    title: '文件名',
    dataIndex: 'name',
    width: 250,
    align: 'left',
  },
  {
    title: '视频链接',
    dataIndex: 'videoUrl',
    width: 250,
    align: 'left',
  },
  {
    title: '剧目名称',
    dataIndex: 'dramaName',
  },
  {
    title: '文件大小',
    dataIndex: 'size',
    customRender: ({ text }) => {
      return Math.round(text / 1000 / 1000 * 100) / 100 + "MB"
    }
  },
  /* {
    title: '剧集编号',
    dataIndex: 'dramaSeries',
  },
  {
    title: '同步状态',
    dataIndex: 'uploadStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '未同步', value: '0', color: 'orange' },
          { label: '同步中', value: '1', color: 'blue' },
          { label: '已同步', value: '2', color: 'green' },
          { label: '同步失败', value: '3', color: 'red' },
          { label: '同步异常', value: '4', color: 'red' },
        ],
        true
      );
    },
  }, */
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

export const dramaColumns: BasicColumn[] = [
  {
    title: '文件名',
    dataIndex: 'videoName',
    width: 300,
    align: 'left',
  },
  {
    title: '文件大小',
    dataIndex: 'size',
    customRender: ({ text }) => {
      return Math.round(text / 1000 / 1000 * 100) / 100 + "MB"
    }
  },
  {
    title: '同步状态',
    dataIndex: 'uploadStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '未同步', value: '0', color: 'orange' },
          { label: '同步中', value: '1', color: 'blue' },
          { label: '已同步', value: '2', color: 'green' },
          { label: '同步失败', value: '3', color: 'red' },
          { label: '同步异常', value: '4', color: 'red' },
        ],
        true
      );
    },
  },
  {
    title: '上传时间',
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

export const searchFormSchema: FormSchema[] = [
  {
    label: '剧目名称',
    field: 'baseVideoId',
    colProps: { span: 6 },
    component: 'ApiSelect',
    componentProps: {
      api: dramaOptions,
      resultField: 'list',
      labelField: 'baseVideoName',
      valueField: 'id',
    }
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
    label: '剧目名称',
    field: 'dramaName',
    required: true,
    component: 'Input',
    slot: "dramaName"
  },
  {
    label: '剧目海报',
    field: 'dramaPoster',
    required: true,
    component: 'JUpload',
    slot: "dramaPoster",
    componentProps: {
      data: { custom: '1' }
    }
  },
  {
    label: '视频封面',
    field: 'cover',
    required: true,
    component: 'JUpload',
    slot: "cover",
    componentProps: {
      data: { custom: '1' }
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
