import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/film/filmDrama/list',
  save = '/film/filmDrama/add',
  edit = '/film/filmDrama/edit',
  deleteById = '/film/filmDrama/delete',
  deleteBatch = '/film/filmDrama/deleteBatch',
  detailById = '/film/filmDrama/queryById',
  classifyOptions = '/film/filmDlassify/queryList',
  synchronous = '/film/filmDrama/synchronous',
  mediaDramaArraign = '/film/filmDrama/mediaDramaArraign',
  mediaDramaArraignAgain = '/film/filmDrama/mediaDramaArraignAgain',
  options = '/film/drama/options',
  dramaBind = '/film/filmDrama/bind',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const classifyOptions = () => defHttp.get({ url: Api.classifyOptions });
export const options = (data) => defHttp.get({ url: Api.options, data });
export const dramaBind = (data) => defHttp.post({ url: Api.dramaBind, data });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};
export const saveOrUpdateDrama = (params, isUpdate) => {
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
export const detail = (id) => defHttp.get({ url: Api.detailById + `?id=${id}` });
/**
* 同步
* @param params
*/
export const synchronous = () => defHttp.post({ url: Api.synchronous });
/**
* 提审
* @param id
*/
export const mediaDramaArraign = (id) => defHttp.post({ url: Api.mediaDramaArraign, data: { id } });
/**
* 再审
* @param id
*/
export const mediaDramaArraignAgain = (id) => defHttp.post({ url: Api.mediaDramaArraignAgain, data: { id } });

