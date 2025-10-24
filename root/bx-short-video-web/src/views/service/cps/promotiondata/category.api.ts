import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/publicizeData/publicizeData/list',
  save = '/publicizeData/publicizeData/save',
  edit = '/publicizeData/publicizeData/edit',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const edit = (data) => defHttp.post({ url: Api.edit, data });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};
