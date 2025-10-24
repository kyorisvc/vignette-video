import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/member/filmDramaMember/list',
  save = '/member/filmDramaMember/add',
  edit = '/member/filmDramaMember/edit',
  deleteById = '/member/filmDramaMember/delete',
  deleteBatch = '/member/filmDramaMember/deleteBatch',
  detailById = '/member/filmDramaMember/queryById',
  changeStatusById = '/member/filmDramaMember/changeStatus/',
  orderPayRechargeList = '/order/orderPayRecharge/orderPayRechargeList',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const orderPayRechargeList = (params) => defHttp.get({ url: Api.orderPayRechargeList, params });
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
* 修改会员状态
* @param params
*/
export const changeStatusById = (id) => defHttp.post({ url: Api.changeStatusById + id });
