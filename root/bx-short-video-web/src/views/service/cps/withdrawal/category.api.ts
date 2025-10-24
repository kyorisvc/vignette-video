import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/publicize/publicizeWithdraw/list',
  save = '/publicize/publicizeWithdraw/save',
  edit = '/publicize/publicizeWithdraw/edit',
  settlement = '/publicize/publicizeWithdraw/settlement',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const settlement = (data) => defHttp.post({ url: Api.settlement, data });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};
