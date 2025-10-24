import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { render } from '/@/utils/common/renderUtils';



export const columns: BasicColumn[] = [
  {
    title: '会员ID',
    dataIndex: 'memberId',
    width: 150
  },
  {
    title: '会员昵称',
    dataIndex: 'memberName',
    width: 150
  },
  {
    title: '提现状态',
    dataIndex: 'withdrawState',
    width: 150,
    customRender: ({ text }) => {
      return render.renderDictNative(
        text,
        [
          { label: '待审核', value: '1', color: 'orange' },
          { label: '提现成功', value: '2', color: 'green' },
        ],
        true
      );
    },
  },
  {
    title: '提现金额',
    dataIndex: 'withdrawAmount',
    width: 150
  },
  {
    title: '提现时间',
    dataIndex: 'withdrawTime',
    width: 150
  },
  {
    title: '提现设置',
    children: [
      {
        title: '真实姓名',
        dataIndex: 'realName',
        width: 150
      },
      {
        title: '联系电话',
        dataIndex: 'phone',
        width: 150
      },
      {
        title: '微信收款码',
        dataIndex: 'paymentCode',
        width: 150,
        slots: { customRender: "paymentCode" }
      },
    ]
  },
  {
    title: '操作记录',
    children: [
      {
        title: '操作人员',
        dataIndex: 'updateBy',
        width: 150
      },
      {
        title: '操作时间',
        dataIndex: 'updateTime',
        width: 150
      },
      {
        title: '提现备注',
        dataIndex: 'remarks',
        width: 150
      },
      {
        title: '提现附件',
        dataIndex: 'withdrawAnnex',
        width: 150,
        slots: { customRender: "withdrawAnnex" }
      },
    ]
  },
];

export const searchFormSchema: FormSchema[] = [
  {
    label: '关键词搜索',
    field: 'searchValue',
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
    label: '真实姓名',
    field: 'realName',
    required: true,
    component: 'Input',
    componentProps: {
      readonly: true
    }
  },
  {
    label: '联系电话',
    field: 'phone',
    required: true,
    component: 'Input',
    componentProps: {
      readonly: true
    }
  },
  {
    label: '提现金额',
    field: 'withdrawAmount',
    required: true,
    component: 'Input',
    componentProps: {
      readonly: true
    }
  },
  {
    label: '提现备注',
    field: 'remarks',
    component: 'Input',
  },
  {
    label: '微信付款码',
    field: 'paymentCode',
    required: true,
    component: 'JUpload',
    componentProps: {
      disabled: true,
      fileType: "image",
      data: { custom: "1" }
    },
    slot: "paymentCode"
  },
  {
    label: '附件',
    field: 'withdrawAnnex',
    component: 'JUpload',
    componentProps: {
      fileType: "image",
      data: { custom: "1" }
    },
    slot: "withdrawAnnex"
  },

];
