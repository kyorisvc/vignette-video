import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/signin/signinWelfare/list',
  save = '/signin/signinWelfare/add',
  edit = '/signin/signinWelfare/edit',
  deleteById = '/signin/signinWelfare/delete',
  deleteBatch = '/signin/signinWelfare/deleteBatch',
  detailById = '/signin/signinWelfare/queryById',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  const url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};
/**
 * 根据ID删除
 * @param params
 */
export const deleteById = (id) => defHttp.delete({ url: Api.deleteById + `?id=${id}` });
/**
 * 批量删除
 * @param params
 */
export const deleteBatch = (ids) => defHttp.delete({ url: Api.deleteBatch + `?ids=${ids}` });
/**
 * 批量删除
 * @param params
 */
export const detail = (id) => defHttp.get({ url: Api.detailById + `?id=${id}` });
