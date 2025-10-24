import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/allocat/allocatCarousel/list',
  save = '/allocat/allocatCarousel/add',
  edit = '/allocat/allocatCarousel/edit',
  deleteById = '/allocat/allocatCarousel/delete',
  deleteBatch = '/allocat/allocatCarousel/deleteBatch',
  detailById = '/allocat/allocatCarousel/queryById',

  dramaOptions = '/film/filmDrama/options',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.post({ url: Api.list, params });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateCarousel = (params, isUpdate) => {
  const url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};
/**
 * 根据ID删除
 * @param params
 */
export const deleteById = (params) => defHttp.post({ url: Api.deleteById, params });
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
 * 剧目信息
 */
export const dramaOptions = () => defHttp.get({ url: Api.dramaOptions });
