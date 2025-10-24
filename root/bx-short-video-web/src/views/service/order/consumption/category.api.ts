import { defHttp } from '/@/utils/http/axios';

enum Api {
  // list = '/order/orderPayRecharge/list',
  list = '/order/orderPayRecharge/orderPayRechargeList',
  save = '/order/orderPayRecharge/add',
  edit = '/order/orderPayRecharge/edit',
  deleteById = '/order/orderPayRecharge/delete',
  deleteBatch = '/order/orderPayRecharge/deleteBatch',
  detailById = '/order/orderPayRecharge/queryById',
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


