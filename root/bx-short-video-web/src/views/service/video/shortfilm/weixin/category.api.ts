import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/film/filmDramaSeries/list',
  save = '/film/filmDramaSeries/save',
  edit = '/film/filmDramaSeries/edit',
  cancel = '/film/filmDramaSeries/cancel',
  delete = '/film/filmDramaSeries/delete',
  options = '/film/filmDramaSeries/options',
  test = '/film/filmDramaSeries/test',
  dramaOptions = '/film/video/options',
  dramaSyncList = '/film/filmDramaSeries/v3/synchronousList',
  synchronousStatistics = '/film/filmDramaSeries/v3/synchronousStatistics',
  v3synchronous = '/film/filmDramaSeries/v3/synchronous',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const cancel = (id) => defHttp.post({ url: Api.cancel + `?id=${id}` });
export const deleteById = (id) => defHttp.delete({ url: Api.delete + `/${id}` });
export const options = (data) => defHttp.get({ url: Api.options, data });
export const test = () => defHttp.get({ url: Api.test });
export const v3synchronous = (data) => defHttp.post({ url: Api.v3synchronous, data });
export const dramaOptions = () => defHttp.get({ url: Api.dramaOptions });
export const dramaSyncList = (params) => defHttp.get({ url: Api.dramaSyncList, params });
export const synchronousStatistics = (params) => defHttp.get({ url: Api.synchronousStatistics, params });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};
