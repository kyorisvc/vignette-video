import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';

export const replaceColumns: BasicColumn[] = [
  {
    title: '文件名',
    dataIndex: 'name',
    width: 200,
  },
  {
    title: '文件ID',
    dataIndex: 'mediaId',
  },
  {
    title: '结束上传时间',
    dataIndex: 'createTime',
  },
  {
    title: '大小',
    dataIndex: 'size',
    customRender: ({ text }) => {
      return Math.round(text / 1000 / 1000 * 100) / 100 + "MB"
    }
  },
]

export const waitColumns: BasicColumn[] = [
  {
    title: '文件名',
    dataIndex: 'name',
    width: 200,
  },
  {
    title: '上传时间',
    dataIndex: 'createTime',
  },
  {
    title: '大小',
    dataIndex: 'size',
    customRender: ({ text }) => {
      return Math.round(text / 1000 / 1000 * 100) / 100 + "MB"
    }
  },
  {
    title: '状态',
    dataIndex: 'dramaStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '已下架', value: '0', color: 'orange' },
          { label: '已上架', value: '1', color: 'green' },
          { label: '待处理', value: '2', color: 'skyblue' },
          { label: '被替换', value: '3', color: 'brown' },
        ],
        true
      );
    },
  },
]

export const columns: BasicColumn[] = [
  {
    title: '剧目海报',
    dataIndex: 'cover',
    slots: { customRender: "img" },
    width: 100,
  },
  /* {
    title: '制作方名称',
    dataIndex: 'producerName',
  }, */
  {
    title: '总集数',
    dataIndex: 'totalEpisodes',
  },
  {
    title: '视频链接',
    dataIndex: 'videoUrl',
  },
  {
    title: '状态',
    dataIndex: 'dramaStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '已下架', value: '0', color: 'orange' },
          { label: '已上架', value: '1', color: 'green' },
          { label: '待处理', value: '2', color: 'skyblue' },
          { label: '被替换', value: '3', color: 'brown' },
        ],
        true
      );
    },
  },
  {
    title: '剧集名称',
    dataIndex: 'name',
    width: 200,
  },
  {
    title: '剧集编号',
    editRow: true,
    dataIndex: 'dramaSeries',
  },
  {
    title: '价格',
    dataIndex: 'price',
    editRow: true
  },
  {
    title: '虚拟播放',
    dataIndex: 'playUnreal',
    editRow: true
  },
  {
    title: '虚拟收藏',
    dataIndex: 'collectUnreal',
    editRow: true
  },
  {
    title: '虚拟点赞',
    dataIndex: 'likeUnreal',
    editRow: true
  },
  {
    title: '虚拟转发',
    dataIndex: 'transmitUnreal',
    editRow: true
  },
  {
    title: '媒资ID',
    dataIndex: 'mediaId',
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
    title: '驳回原因',
    dataIndex: 'errorMsg',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '剧集名称',
    field: 'name',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    label: '上架状态',
    field: 'dramaStatus',
    component: 'Select',
    componentProps: {
      options: [
        { label: '上架', value: "1" },
        { label: '下架', value: "0" },
        { label: '待处理', value: "2" },
        { label: '被替换', value: '3' },
      ],
    },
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
    label: '视频名称',
    field: 'videoName',
    required: true,
    component: 'Input',
  },
  {
    label: '视频时长',
    field: 'videoTime',
    required: true,
    component: 'Input',
  },
  {
    label: '发布者',
    field: 'videoPublisher',
    required: true,
    component: 'Input',
  },
  {
    label: '视频类型',
    field: 'videoType',
    required: true,
    component: 'Input',
  },
];
