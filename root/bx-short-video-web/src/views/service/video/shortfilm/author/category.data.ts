import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';
import { options } from "./category.api";




export const columns: BasicColumn[] = [
  {
    title: '授权剧目ID',
    dataIndex: 'dramaId',
    align: 'left',
  },
  {
    title: '被授权方小程序ID',
    dataIndex: 'appId',
    align: 'left',
  },
  {
    title: '被授权方小程序名称',
    dataIndex: 'appName',
    align: 'left',
  },
  {
    title: '被授权公司名称',
    dataIndex: 'company',
    align: 'left',
  },
  {
    title: '授权开始时间',
    dataIndex: 'startDate',
    align: 'left',
  },
  {
    title: '授权结束时间',
    dataIndex: 'endDate',
    align: 'left',
  },
  {
    title: '授权结果',
    dataIndex: 'status',
    align: 'left',
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '取消授权', value: '0', color: 'orange' },
          { label: '已授权', value: '1', color: 'green' },
          { label: '授权异常', value: '2', color: 'red' },
        ],
        true
      );
    },
  },
  {
    title: '失败原因',
    dataIndex: 'errmsg',
    align: 'left',
  },

];

export const searchFormSchema: FormSchema[] = [
  {
    label: '会员ID',
    field: 'memberId',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    label: '会员昵称',
    field: 'memberName',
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
    label: '授权剧目',
    field: 'dramaId',
    required: true,
    component: 'ApiSelect',
    componentProps: {
      api: options,
      resultField: 'list',
      labelField: 'dramaName',
      valueField: 'dramaId',
    },
  },
  {
    label: '被授权小程序ID',
    field: 'appId',
    required: true,
    component: 'Input',
  },
  {
    label: '被授权方小程序名称',
    field: 'appName',
    required: true,
    component: 'Input',
  },
  {
    label: '被授权公司名称',
    field: 'company',
    required: true,
    component: 'Input',
  },
  {
    label: '联系电话',
    field: 'phone',
    required: true,
    component: 'Input',
  },
  {
    label: '授权时间',
    field: 'dateRange',
    required: true,
    component: 'RangeDate',
  },
];
