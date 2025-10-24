import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/publicize/publicizeRecord/list',
  save = '/publicize/publicizeRecord/save',
  edit = '/publicize/publicizeRecord/edit',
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

