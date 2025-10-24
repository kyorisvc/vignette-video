import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/film/filmDrama/empower/pages',
  save = '/film/filmDrama/empower/save',
  edit = '/film/filmDrama/empower/edit',
  cancel = '/film/filmDrama/empower/cancel',
  delete = '/film/filmDrama/empower/delete',
  options = '/film/filmDrama/empower/options',
  test = '/film/filmDrama/empower/test',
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
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};
