import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';


export const orderDetailColumns: BasicColumn[] = [
  {
    title: '会员ID',
    dataIndex: 'memberId',
    align: 'left',
  },
  {
    title: '会员昵称',
    dataIndex: 'memberName',
    align: 'left',
  },
  {
    title: '订单编号',
    dataIndex: 'orderSn',
    width: 350,
    align: 'left',
  },
  {
    title: '订单创建时间',
    dataIndex: 'generateTime',
    width: 200,
    align: 'left',
  },
  {
    title: '支付金额',
    dataIndex: 'payMoney',
    align: 'left',
  },
  {
    title: '支付方式',
    dataIndex: 'payMethod',
    align: 'left',
  },
  {
    title: '支付状态',
    dataIndex: 'payStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '已支付', value: '1', color: 'green' },
          { label: '未支付', value: '2', color: 'orange' },
        ],
        true
      );
    },
    align: 'left',
  },
  {
    title: '支付时间',
    dataIndex: 'payTime',
    width: 200,
    align: 'left',
  },

  {
    title: '消费剧目',
    dataIndex: 'dramaName',
    align: 'left',
  },
  {
    title: '消费剧集',
    dataIndex: 'dramaSeries',
    align: 'left',
  },

]

export const columns: BasicColumn[] = [
  {
    title: '道具ID',
    dataIndex: 'id',
    align: 'left',
  },
  {
    title: '道具名称',
    dataIndex: 'propertyName',
  },
  {
    title: '道具模式',
    dataIndex: 'propertyType',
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
    title: '道具时长',
    dataIndex: 'propertyTimes',
  },
  {
    title: '道具原价',
    dataIndex: 'propertyOriginPrice',
  },
  {
    title: '道具金额',
    dataIndex: 'propertyPrice',
  },
  {
    title: '道具备注',
    dataIndex: 'propertyComment',
  },
  {
    title: '道具状态',
    dataIndex: 'status',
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
    title: '道具图片',
    dataIndex: 'image',
    width: 100,
    slots: { customRender: "img" }
  },
  {
    title: '排序',
    dataIndex: 'sort',
  },
  {
    title: '上传状态',
    dataIndex: 'uploadStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '未上传', value: '0', color: 'orange' },
          { label: '上传中', value: '1', color: 'green' },
          { label: '上传成功', value: '2', color: 'blue' },
          { label: '上传失败', value: '3', color: 'red' },
        ],
        true
      );
    },
  },
  {
    title: '上传失败原因',
    dataIndex: 'uploadErrMsg',
  },
  {
    title: '发布状态',
    dataIndex: 'publishStatus',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '未发布', value: '0', color: 'orange' },
          { label: '发布中', value: '1', color: 'green' },
          { label: '发布成功', value: '2', color: 'blue' },
          { label: '发布失败', value: '3', color: 'red' },
        ],
        true
      );
    },
  },
  {
    title: '发布失败原因',
    dataIndex: 'publishErrMsg',
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '道具名称',
    field: 'propertyName',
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
    label: '道具标识',
    field: 'propertyFlag',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '虚拟支付', value: '1' },
        { label: '微信支付', value: '2' },
      ],
    },
    defaultValue: "1",
  },
  {
    label: '道具名称',
    field: 'propertyName',
    required: true,
    component: 'Input',
  },
  {
    label: '道具模式',
    field: 'propertyType',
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
    defaultValue: "1",
  },
  {
    label: '道具时长',
    field: 'propertyTimes',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
  {
    label: '道具原价',
    field: 'propertyOriginPrice',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
  {
    label: '道具金额',
    field: 'propertyPrice',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 0,
    },
    defaultValue: 0,
  },
  {
    label: '道具备注',
    field: 'propertyComment',
    required: true,
    component: 'Input',
  },
  {
    label: '排序',
    field: 'sort',
    required: true,
    component: 'InputNumber',
    componentProps: {
      min: 1,
    },
    defaultValue: 1,
  },
  {
    label: '道具状态',
    field: 'status',
    required: true,
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '启用', value: '1' },
        { label: '停用', value: '0' },
      ],
    },
    defaultValue: "1",
  },
  {
    label: '道具图片',
    field: 'image',
    required: true,
    component: 'JUpload',
    componentProps: {
      fileType: "image",
      data: { custom: "1" }
    },
    slot: "image"
  },

];
