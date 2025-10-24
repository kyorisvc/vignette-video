import { defHttp } from '/@/utils/http/axios';

enum Api {
  // 基础配置-系统配置
  systemList = '/allocat/allocatSystem/list',
  systemSave = '/allocat/allocatSystem/add',
  systemEdit = '/allocat/allocatSystem/edit',
  systemDeleteById = '/allocat/allocatSystem/delete',
  systemDeleteBatch = '/allocat/allocatSystem/deleteBatch',
  systemDetailById = '/allocat/allocatSystem/queryById',
  systemInfoByDepartId = '/allocat/allocatSystem/info/',
  systemCurrentUserDepartId = '/allocat/allocatSystem/departId',
  // 基础配置-会员配置
  memberList = '/allocat/allocatMember/list',
  memberSave = '/allocat/allocatMember/add',
  memberEdit = '/allocat/allocatMember/edit',
  memberDeleteById = '/allocat/allocatMember/delete',
  memberDeleteBatch = '/allocat/allocatMember/deleteBatch',
  memberDetailById = '/allocat/allocatMember/queryById',
  memberInfoByDepartId = '/allocat/allocatMember/info/',
  // 基础配置-充值设置
  rechargeList = '/allocat/allocatRecharge/list',
  rechargeSave = '/allocat/allocatRecharge/add',
  rechargeEdit = '/allocat/allocatRecharge/edit',
  rechargeDeleteById = '/allocat/allocatRecharge/delete',
  rechargeDeleteBatch = '/allocat/allocatRecharge/deleteBatch',
  rechargeDetailById = '/allocat/allocatRecharge/queryById',
  rechargeInfoByDepartId = '/allocat/allocatRecharge/info/',
  // 基础配置-签到福利
  siginSave = '/allocat/allocatSigninWelfare/add',
  siginDeleteById = '/allocat/allocatSigninWelfare/delete',
  siginDeleteBatch = '/allocat/allocatSigninWelfare/deleteBatch',
  siginEdit = '/allocat/allocatSigninWelfare/edit',
  siginInfoByDepartId = '/allocat/allocatSigninWelfare/info/',
  siginList = '/allocat/allocatSigninWelfare/list',
  siginDetailById = '/allocat/allocatSigninWelfare/queryById',
  // 小程序
  wxEdit = '/allocat/allocatProgram/edit',
  wxDeleteById = '/allocat/allocatProgram/delete',
  wxInfoByDepartId = '/allocat/allocatProgram/info/',
  //快手
  ksSave = '/api/allocat/allocatKwai/add',
  ksEdit = '/allocat/allocatKwai/edit',
  ksDeleteById = '/allocat/allocatKwai/delete',
  ksInfoByDepartId = '/allocat/allocatKwai/info/',
  //抖音
  dySave = '/allocat/allocatTiktok/add',
  dyEdit = '/allocat/allocatTiktok/edit',
  dyDeleteById = '/allocat/allocatTiktok/delete',
  dyInfoByDepartId = '/allocat/allocatTiktok/info/',
}

// ------------------------系统配置------------------------------
/**
 * 列表接口
 * @param params
 */
export const sysList = (params) => defHttp.get({ url: Api.systemList, params });
export const currentDepartId = () => defHttp.get({ url: Api.systemCurrentUserDepartId });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateSystem = (params, isUpdate) => {
  const url = isUpdate ? Api.systemEdit : Api.systemSave;
  return defHttp.post({ url: url, params });
};
export const saveOrUpdateDict = (params, isUpdate) => {
  const url = isUpdate ? Api.systemEdit : Api.systemSave;
  return defHttp.post({ url: url, params });
};
/**
 * 根据ID删除
 * @param params
 */
export const deleteSysById = (id) => defHttp.delete({ url: Api.systemDeleteById + `?id=${id}` });
/**
 * 批量删除
 * @param params
 */
export const deleteSysBatch = (ids) => defHttp.delete({ url: Api.systemDeleteBatch + `?ids=${ids}` });
/**
 * 批量删除
 * @param params
 */
export const sysDetail = (id) => defHttp.delete({ url: Api.systemDetailById + `?id=${id}` });
/**
 * 根据部门ID查询
 * @param params
 */
export const systemInfoByDepartId = (id) => defHttp.get({ url: Api.systemInfoByDepartId + id });

// ------------------------会员配置------------------------------
/**
 * 列表接口
 * @param params
 */
export const memberList = (params) => defHttp.get({ url: Api.memberList, params });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateMember = (params, isUpdate) => {
  const url = isUpdate ? Api.memberEdit : Api.memberSave;
  return defHttp.post({ url: url, params });
};
/**
 * 根据ID删除
 * @param params
 */
export const deleteMemberById = (id) => defHttp.delete({ url: Api.memberDeleteById + `?id=${id}` });
/**
 * 批量删除
 * @param params
 */
export const deleteMemberBatch = (ids) => defHttp.delete({ url: Api.memberDeleteBatch + `?ids=${ids}` });
/**
 * 批量删除
 * @param params
 */
export const MemberDetail = (id) => defHttp.delete({ url: Api.memberDetailById + `?id=${id}` });
/**
 * 根据部门ID查询
 * @param params
 */
export const memberInfoByDepartId = (id) => defHttp.get({ url: Api.memberInfoByDepartId + id });

// ------------------------充值设置------------------------------
/**
 * 列表接口
 * @param params
 */
export const rechargeList = (params) => defHttp.get({ url: Api.rechargeList, params });
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdateRecharge = (params, isUpdate) => {
  const url = isUpdate ? Api.rechargeEdit : Api.rechargeSave;
  return defHttp.post({ url: url, params });
};
/**
 * 根据ID删除
 * @param params
 */
export const deleteRechargeById = (id) => defHttp.delete({ url: Api.rechargeDeleteById + `?id=${id}` });
/**
 * 批量删除
 * @param params
 */
export const deleteRechargeBatch = (ids) => defHttp.delete({ url: Api.rechargeDeleteBatch + `?ids=${ids}` });
/**
 * 批量删除
 * @param params
 */
export const rechargeDetail = (id) => defHttp.delete({ url: Api.rechargeDetailById + `?id=${id}` });
/**
 * 根据部门ID查询
 * @param params
 */
export const rechargeInfoByDepartId = (id) => defHttp.get({ url: Api.rechargeInfoByDepartId + id });

// ------------------------小程序------------------------------

/**
 * 列表接口
 * @param params
 */
export const updateWxConfig = (params) => {
  return defHttp.post({ url: Api.wxEdit, params });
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

// ------------------------快手小程序------------------------------

/**
 * 列表接口
 * @param params
 */
export const updateKsConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.ksEdit : Api.ksSave;

  return defHttp.post({ url: url, params });
};

/**
 * 根据ID删除
 * @param params
 */
export const ksDeleteById = (id) => defHttp.delete({ url: Api.ksDeleteById + `?id=${id}` });

/**
 * 根据部门ID查询配置
 */
export const ksInfoByDepartId = (id) => defHttp.get({ url: Api.ksInfoByDepartId + id });

// ------------------------抖音小程序------------------------------

/**
 * 列表接口
 * @param params
 */
export const updateDyConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.dyEdit : Api.dySave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据ID删除
 * @param params
 */
export const dyDeleteById = (id) => defHttp.delete({ url: Api.dyDeleteById + `?id=${id}` });

/**
 * 根据部门ID查询配置
 */
export const dyInfoByDepartId = (id) => defHttp.get({ url: Api.dyInfoByDepartId + id });

// ------------------------签到福利配置------------------------------

/**
 * 列表接口
 * @param params
 */
export const updateSiginConfig = (params, isUpdate) => {
  const url = isUpdate ? Api.siginEdit : Api.siginSave;
  return defHttp.post({ url: url, params });
};

/**
 * 根据部门ID查询配置
 */
export const siginInfoByDepartId = (id) => defHttp.get({ url: Api.siginInfoByDepartId + id });
