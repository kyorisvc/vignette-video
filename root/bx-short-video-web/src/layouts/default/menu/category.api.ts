import { defHttp } from '/@/utils/http/axios';

enum Api {
  appInfo = '/allocat/allocatSystem/appInfo',
}
/**
 * 列表接口
 * @param params
 */
export const appInfo = () => defHttp.get({ url: Api.appInfo });

