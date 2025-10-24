import { defHttp } from '/@/utils/http/axios';

enum Api {
  // list = '/film/video/list',
  seriesByForeignKey = '/film/video/queryList',
  dramaOptions = '/film/video/options',
  dramaSyncList = '/film/filmDrama/syncDrama',
  // 确认提交
  upload = '/film/video/save',
  append = '/film/video/edit',
  // 删除
  deleteForeverById = '/film/video/delete/',
  // 上传视频
  uploadFiles = '/sys/common/upload/self',
  asyncUploadStatusCheck = '/film/filmDramaSeries/uploadAsyncStatus',
  asyncUploadStatusClean = '/film/filmDramaSeries/cleanUploadAsyncStatus',

  // 剧目信息
  save = '/film/drama/create',
  edit = '/film/drama/edit',
  detail = '/film/drama/detail/',
  list = '/film/drama/list',
  storage = '/film/drama/user/storage',
  series = '/film/drama/series/list/',
  seriesSave = '/film/drama/series/save',
  seriesEdit = '/film/drama/series/edit',
  seriesDel = '/film/drama/series/delete/',

  classifyOptions = '/film/filmDlassify/queryList',
}

/**
* 上传视频
* @param params
*/
export const saveOrUpdateDrama = (data, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, data });
};

export const seriesSave = (data) => defHttp.post({ url: Api.seriesSave, data });
export const seriesEdit = (data) => defHttp.post({ url: Api.seriesEdit, data });

export const list = (params) => defHttp.get({ url: Api.list, params });
export const classifyOptions = () => defHttp.get({ url: Api.classifyOptions, });
export const detailById = (id) => defHttp.get({ url: Api.detail + id });
export const series = (params) => defHttp.get({ url: Api.series + params.id, params });
export const seriesDelById = (id) => defHttp.delete({ url: Api.seriesDel + id });


export const storage = () => defHttp.get({ url: Api.storage });
export const seriesByForeignKey = (params) => defHttp.get({ url: Api.seriesByForeignKey, params });
export const asyncUploadStatusCheck = () => defHttp.get({ url: Api.asyncUploadStatusCheck });
export const asyncUploadStatusClean = () => defHttp.post({ url: Api.asyncUploadStatusClean });
export const dramaOptions = () => defHttp.get({ url: Api.dramaOptions });
export const dramaSyncList = (params) => defHttp.get({ url: Api.dramaSyncList, params });
export const uploadBatch = (formData, headers) => defHttp.post({ url: Api.uploadFiles, params: formData, headers });
export const upload = (data) => defHttp.post({ url: Api.upload, data });
export const append = (data) => defHttp.post({ url: Api.append, data });
export const deleteForeverById = (id) => defHttp.delete({ url: Api.deleteForeverById + `/${id}` });

