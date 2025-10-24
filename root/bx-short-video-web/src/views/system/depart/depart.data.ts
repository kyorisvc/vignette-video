import { BasicFixedWidthForm } from '../../demo/document/form';
import { FormSchema } from '/@/components/Form';

// 部门基础表单
export function useBasicFormSchema() {
  const basicFormSchema: FormSchema[] = [
    {
      field: 'departName',
      label: '机构名称',
      component: 'Input',
      componentProps: {
        placeholder: '请输入机构/部门名称',
      },
      rules: [{ required: true, message: '机构名称不能为空' }],
    },
    {
      field: 'nickname',
      label: '机构简称',
      component: 'Input',
      componentProps: {
        placeholder: '请输入机构简称',
      },
    },
    {
      field: 'parentId',
      label: '上级部门',
      component: 'TreeSelect',
      componentProps: {
        treeData: [],
        placeholder: '无',
        dropdownStyle: { maxHeight: '200px', overflow: 'auto' },
      },
    },
    {
      field: 'orgCode',
      label: '机构编码',
      component: 'Input',
      componentProps: {
        placeholder: '请输入机构编码',
      },
    },
    {
      field: 'orgCategory',
      label: '机构类型',
      component: 'RadioButtonGroup',
      componentProps: { options: [] },
    },
    {
      field: 'departOrder',
      label: '排序',
      component: 'InputNumber',
      componentProps: {},
    },
    {
      field: 'contact',
      label: '联系人',
      component: 'Input',
      componentProps: {
        placeholder: '请输入联系人',
      },
    },
    {
      field: 'mobile',
      label: '电话',
      component: 'Input',
      componentProps: {
        placeholder: '请输入电话',
      },
    },
    {
      field: 'status',
      label: '启用状态',
      component: 'RadioGroup',
      componentProps: {
        options: [
          { label: '启用', value: '1' },
          { label: '关闭', value: '0' },
        ],
      },
      defaultValue: '1',
    },
    {
      label: '授权起止日期',
      field: 'dateRangeSelect',
      component: 'RangeDate',
      componentProps: {
        //日期格式化
        format: 'YYYY/MM/DD',
        //范围文本描述用集合
        placeholder: ['请选择开始日期', '请选择结束日期'],
      },
    },
    {
      field: 'logo',
      label: '机构标志',
      component: 'JImageUpload',
    },
    {
      field: 'license',
      label: '机构执照',
      component: 'JImageUpload',
    },
    /* {
      field: 'fax',
      label: '传真',
      component: 'Input',
      componentProps: {
        placeholder: '请输入传真',
      },
    },
    {
      field: 'address',
      label: '地址',
      component: 'Input',
      componentProps: {
        placeholder: '请输入地址',
      },
    }, 
    {
      field: 'memo',
      label: '备注',
      component: 'InputTextArea',
      componentProps: {
        placeholder: '请输入备注',
      },
    },*/
  ];
  return { basicFormSchema };
}

// 机构类型选项
export const orgCategoryOptions = {
  // 一级部门
  root: [{ value: '1', label: '公司' }],
  // 子级部门
  child: [
    // { value: '2', label: '部门' },
    // { value: '3', label: '岗位' },
    { value: '4', label: '运营商' },
    { value: '5', label: '代理商' },
    { value: '6', label: '制作商' },
  ],
};
