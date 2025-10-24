import { defHttp } from '/@/utils/http/axios';

enum Api {
  list = '/publicize/publicizeTask/list',
  save = '/publicize/publicizeTask/add',
  edit = '/publicize/publicizeTask/edit',
  dramaOptions = '/film/filmDrama/options',

  promotionIntroduce = '/publicize/publicizeIllustrate/list',
  promotionIntroduceAdd = '/publicize/publicizeIllustrate/add',
  promotionIntroduceEdit = '/publicize/publicizeIllustrate/edit',
}
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.list, params });
export const promotionIntroduce = () => defHttp.get({ url: Api.promotionIntroduce });

export const dramaOptions = (params) => defHttp.get({ url: Api.dramaOptions,params });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateDict = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
};

export const saveOrUpdatePromotionIntroduce = (params, isUpdate) => {
  let url = isUpdate ? Api.promotionIntroduceEdit : Api.promotionIntroduceAdd;
  return defHttp.post({ url: url, params });
};