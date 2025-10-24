import { defHttp } from '/@/utils/http/axios';

enum Api {
  // 推广配置
  promotion = '/allocat/promotion',
  promotionSave = '/allocat/promotion/save',
  promotionEdit = '/allocat/promotion/edit',
  // 云存储
  storageList = '/allocat/allocatStorage/list',
  storageSave = '/allocat/allocatStorage/add',
  storageEdit = '/allocat/allocatStorage/edit',
  storageDeleteById = '/allocat/allocatStorage/delete',
  storageDeleteBatch = '/allocat/allocatStorage/deleteBatch',
  storageDetailById = '/allocat/allocatStorage/queryById',
  storageInfoByDepartId = '/allocat/allocatStorage/info/',
  // 小程序
  wxSave = '/allocat/allocatProgram/add',
  wxEdit = '/allocat/allocatProgram/edit',
  wxDeleteById = '/allocat/allocatProgram/delete',
  wxInfoByDepartId = '/allocat/allocatProgram/info/',
  // 微信支付
  wxPaySave = '/allocat/allocatWxPayment/add',
  wxPayEdit = '/allocat/allocatWxPayment/edit',
  wxPayDeleteById = '/allocat/allocatWxPayment/delete',
  wxPayInfoByDepartId = '/allocat/allocatWxPayment/info/',
  // 微信虚拟支付
  wxFakePaySave = '/allocat/allocatVirtualPayment/add',
  wxFakePayEdit = '/allocat/allocatVirtualPayment/edit',
  wxFakePayDeleteById = '/allocat/allocatVirtualPayment/delete',
  wxFakePayInfoByDepartId = '/allocat/allocatVirtualPayment/info/',
  //抖音支付
  dyPaySave = '/allocat/allocatDyPayment/add',
  dyPayEdit = '/allocat/allocatDyPayment/edit',
  dyPayDeleteById = '/allocat/allocatDyPayment/delete',
  dyPayInfoByDepartId = '/allocat/allocatDyPayment/info/',
  //快手支付
  ksPaySave = '/allocat/allocatKwaiPayment/add',
  ksPayEdit = '/allocat/allocatKwaiPayment/edit',
  ksPayDeleteById = '/allocat/allocatKwaiPayment/delete',
  ksPayInfoByDepartId = '/allocat/allocatKwaiPayment/info/',

  // ------------------------平台配置api------------------------------
  //公众号
  gzhSave = '/allocat/allocatOfficialAccount/add',
  gzhEdit = '/allocat/allocatOfficialAccount/edit',
  gzhInfoByDepartId = '/allocat/allocatOfficialAccount/info/',
  //抖音
  dySave = '/allocat/allocatTiktok/add',
  dyEdit = '/allocat/allocatTiktok/edit',
  dyInfoByDepartId = '/allocat/allocatTiktok/info/',
  //快手
  ksSave = '/api/allocat/allocatKwai/add',
  ksEdit = '/allocat/allocatKwai/edit',
  ksInfoByDepartId = '/allocat/allocatKwai/info/',
}
// ------------------------推广配置------------------------------
/**
 * 保存或者更新
 * @param params
 */
export const promotionSaveOrUpdateStorage = (params, isUpdate) => {
  const url = isUpdate ? Api.promotionEdit : Api.promotionSave;
  return defHttp.post({ url: url, params });
};
/**
 * 推广配置查询
 * @param data
 */
export const promotionDetail = (id) => defHttp.get({ url: `${Api.promotion}/detail/${id}` });
// ------------------------云存储------------------------------
/**
 * 列表接口
 * @param params
 */
export const list = (params) => defHttp.get({ url: Api.storageList, params });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateStorage = (params, isUpdate) => {
  const url = isUpdate ? Api.storageEdit : Api.storageSave;
  return defHttp.post({ url: url, params });
};
export const saveOrUpdateDict = (params, isUpdate) => {
  const url = isUpdate ? Api.storageEdit : Api.storageSave;
  return defHttp.post({ url: url, params });
};
/**
 * 根据ID删除
 * @param params
 */
export const storageDeleteById = (id) => defHttp.delete({ url: Api.storageDeleteById + `?id=${id}` });
/**
 * 批量删除
 * @param params
 */
export const storageDeleteBatch = (ids) => defHttp.delete({ url: Api.storageDeleteBatch + `?ids=${ids}` });
/**
 * 详情
 * @param params
 */
export const storageDetailById = (id) => defHttp.get({ url: Api.storageDetailById + `?id=${id}` });
/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const storageInfoByDepartId = (id) => defHttp.get({ url: Api.storageInfoByDepartId + id });

// ------------------------小程序------------------------------

/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateWxConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.wxEdit : Api.wxSave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据ID删除
 * @param params
 */
export const wxDeleteById = (id) => defHttp.delete({ url: Api.wxDeleteById + `?id=${id}` });

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const wxInfoByDepartId = (id) => defHttp.get({ url: Api.wxInfoByDepartId + id });

// ------------------------微信支付------------------------------

/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateWxPayConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.wxPayEdit : Api.wxPaySave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据ID删除
 * @param params
 */
export const wxPayDeleteById = (id) => defHttp.delete({ url: Api.wxPayDeleteById + `?id=${id}` });

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const wxPayInfoByDepartId = (id) => defHttp.get({ url: Api.wxPayInfoByDepartId + id });

// ------------------------微信虚拟支付------------------------------

/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateWxFakePayConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.wxFakePayEdit : Api.wxFakePaySave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据ID删除
 * @param params
 */
export const wxFakePayDeleteById = (id) => defHttp.delete({ url: Api.wxFakePayDeleteById + `?id=${id}` });

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const wxFakePayInfoByDepartId = (id) => defHttp.get({ url: Api.wxFakePayInfoByDepartId + id });

// ------------------------抖音支付------------------------------

/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateDyPayConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.dyPayEdit : Api.dyPaySave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据ID删除
 * @param params
 */
export const dyPayDeleteById = (id) => defHttp.delete({ url: Api.dyPayDeleteById + `?id=${id}` });

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const dyPayInfoByDepartId = (id) => defHttp.get({ url: Api.dyPayInfoByDepartId + id });

// ------------------------快手支付------------------------------

/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateKsPayConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.ksPayEdit : Api.ksPaySave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据ID删除
 * @param params
 */
export const ksPayDeleteById = (id) => defHttp.delete({ url: Api.ksPayDeleteById + `?id=${id}` });

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const ksPayInfoByDepartId = (id) => defHttp.get({ url: Api.ksPayInfoByDepartId + id });

// ------------------------平台配置------------------------------

//公众号
/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateGzhConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.gzhEdit : Api.gzhSave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const gzhInfoByDepartId = (id) => defHttp.get({ url: Api.gzhInfoByDepartId + id });

//抖音
/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateDyConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.dyEdit : Api.dySave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const dyInfoByDepartId = (id) => defHttp.get({ url: Api.dyInfoByDepartId + id });

//快手
/**
 * 列表接口
 * @param params
 */
export const saveOrUpdateKsConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.ksEdit : Api.ksSave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据部门ID查询配置
 * @param id
 * @returns
 */
export const ksInfoByDepartId = (id) => defHttp.get({ url: Api.ksInfoByDepartId + id });
