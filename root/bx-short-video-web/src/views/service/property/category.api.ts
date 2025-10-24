import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/allocat/property/list',
  save = '/allocat/property/save',
  edit = '/allocat/property/edit',
  upload = '/allocat/property/upload',
  deleteById = '/allocat/property/delete',
  deleteBatch = '/allocat/property/deleteBatch',
  detailById = '/allocat/property/queryById',
  changeStatusById = '/allocat/property/changeStatus/',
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
 * 上传
 * @param params
 */
export const upload = (id) => defHttp.post({ url: Api.upload + `?id=${id}` });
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
/**
* 修改会员状态
* @param params
*/
export const changeStatusById = (id) => defHttp.post({ url: Api.changeStatusById + id });
