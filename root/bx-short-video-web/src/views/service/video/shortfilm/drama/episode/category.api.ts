import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/film/filmDramaSeries/list',
  replace = '/film/filmDramaSeries/replace',
  aviableReplace = '/film/filmDramaSeries/availableReplace',
  waitAuditing = '/film/filmDramaSeries/waitAuditing',
  replaceAuditing = '/film/filmDramaSeries/replaceAuditing',
  save = '/film/filmDramaSeries/add',
  edit = '/film/filmDramaSeries/edit',
  deleteById = '/film/filmDramaSeries/delete',
  deleteBatch = '/film/filmDramaSeries/deleteBatch',
  detailById = '/film/filmDramaSeries/queryById',
  dramaSeries = '/film/filmDrama/queryFilmDramaSeriesByForeignKey',
  synchronous = '/film/filmDramaSeries/synchronous',
  replaceLocalInfo = '/film/filmDramaSeries/replace/series',
  replaceOptions = '/film/drama/replace/option',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const aviableReplace = (params) => defHttp.get({ url: Api.aviableReplace, params });
export const waitAuditing = (params) => defHttp.get({ url: Api.waitAuditing, params });
export const replaceAuditing = (data) => defHttp.post({ url: Api.replaceAuditing, data });
export const listByForeignKey = (params) => defHttp.get({ url: Api.dramaSeries, params });
export const synchronous = (data) => defHttp.post({ url: Api.synchronous, data });
export const replaceOptions = (params) => defHttp.get({ url: Api.replaceOptions, params });
export const replaceLocalInfo = (data) => defHttp.post({ url: Api.replaceLocalInfo, data });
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
export const detail = (id) => defHttp.get({ url: Api.detailById + `?id=${id}` });
/**
* 替换剧集
* @param params
*/
export const replace = (data) => defHttp.post({ url: Api.replace, data });

