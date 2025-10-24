import { defHttp } from '/@/utils/http/axios';


enum Api {
  list = '/vip/pipPackage/list',
  save = '/vip/pipPackage/add',
  edit = '/vip/pipPackage/edit',
  deleteById = '/vip/pipPackage/delete',
  deleteBatch = '/vip/pipPackage/deleteBatch',
  detailById = '/vip/pipPackage/queryById',
  upload = '/vip/pipPackage/startUploadGoods',
  queryUpload = '/vip/pipPackage/getQueryUploadGoods',
  publish = '/vip/pipPackage/getStartPublishGoods',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const queryUpload = () => defHttp.get({ url: Api.queryUpload});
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
 * 上传道具
 * @param params
 */
export const upload = (id) => defHttp.post({ url: Api.upload + "?ids=" + id });
/**
 * 发布道具
 * @param params
 */
export const publish = (id) => defHttp.post({ url: Api.publish + "?ids=" + id });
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
