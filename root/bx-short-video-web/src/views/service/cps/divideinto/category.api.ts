import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/publicize/publicizeDivide/list',
  save = '/publicize/publicizeDivide/save',
  edit = '/publicize/publicizeDivide/edit',
  settlement = '/publicize/publicizeDivide/settlement',
  settlementAll = '/publicize/publicizeDivide/settlementAll',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
/**
 * 结算
 * @param params
 */
export const settlement = (data) => defHttp.post({ url: Api.settlement, data });
export const settlementAll = () => defHttp.post({ url: Api.settlementAll});
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};

