import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/allocat/allocatRechargePackage/list',
  save = '/allocat/allocatRechargePackage/add',
  edit = '/allocat/allocatRechargePackage/edit',
  deleteById = '/allocat/allocatRechargePackage/delete',
  deleteBatch = '/allocat/allocatRechargePackage/deleteBatch',
  detailById = '/allocat/allocatRechargePackage/queryById',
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
  let url = isUpdate ? Api.edit : Api.save;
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
export const detail = (id) => defHttp.delete({ url: Api.detailById + `?id=${id}` });

