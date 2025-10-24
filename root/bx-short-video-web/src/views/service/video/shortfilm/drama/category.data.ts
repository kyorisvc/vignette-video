import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { options } from "./category.api";
import { render } from '/@/utils/common/renderUtils';

export const columns: BasicColumn[] = [
  {
    title: '剧目海报',
    dataIndex: 'dramaPoster',
    width: 100,
    align: 'left',
    slots: { customRender: "img" }
  },
  {
    title: '剧目名称',
    width: 250,
    dataIndex: 'dramaName',
  },
  {
    title: '剧目id',
    dataIndex: 'dramaId',
  },
  {
    title: '制作方名称',
    dataIndex: 'producerName',
  },
  {
    title: '总集数',
    dataIndex: 'totalEpisodes',
  },
  {
    title: '剧目资质',
    dataIndex: 'qualificationsCategory',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '发行许可', value: '1', color: 'blue' },
          { label: '制作成本', value: '2', color: 'blue' },
        ],
        true
      );
    },
  },
  {
    title: '短剧状态',
    dataIndex: 'dramaStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '已下架', value: '0', color: 'orange' },
          { label: '已上架', value: '1', color: 'green' },
        ],
        true
      );
    },
  },
  {
    title: '审核状态',
    dataIndex: 'auditingStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '未审核', value: '0', color: 'orange' },
          { label: '审核中', value: '1', color: 'blue' },
          { label: '已审核', value: '2', color: 'green' },
          { label: '审核失败', value: '3', color: 'red' },
          { label: '审核异常', value: '4', color: 'red' },
        ],
        true
      );
    },
  },
  {
    title: '审核反馈',
    dataIndex: 'errorMsg',
  },
  {
    title: '播放量',
    dataIndex: '',
    children: [
      {
        title: '真实播放',
        dataIndex: 'playSecond',
      },
      {
        title: '虚拟播放',
        dataIndex: 'playUnreal',
      },
    ]
  },
  {
    title: '点赞量',
    dataIndex: '',
    children: [
      {
        title: '真实点赞',
        dataIndex: 'likeSecond',
      },
      {
        title: '虚拟点赞',
        dataIndex: 'likeUnreal',
      },
    ]
  },
  {
    title: '转发量',
    dataIndex: '',
    children: [
      {
        title: '真实转发',
        dataIndex: 'transmitSecond',
      },
      {
        title: '虚拟转发',
        dataIndex: '',
      },
    ]
  },
  {
    title: '创建时间',
    dataIndex: 'createTime',
    width: 250,
  },
  {
    title: '创建人',
    dataIndex: 'createBy',
  },
  {
    title: '修改时间',
    dataIndex: 'updateTime',
    width: 250,
  },
  {
    title: '修改人',
    dataIndex: 'updateBy',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '剧目名称',
    field: 'dramaName',
    component: 'Input',
    colProps: { span: 6 },
  },
];

export const formSchema: FormSchema[] = [
  {
    label: '基础剧目',
    field: 'baseFilmId',
    required: true,
    component: 'ApiSelect',
    componentProps: {
      api: options,
      resultField: 'list',
      labelField: 'baseVideoName',
      valueField: 'id',
    },
  },
];
