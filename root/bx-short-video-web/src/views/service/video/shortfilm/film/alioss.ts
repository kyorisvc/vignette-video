import OSS from 'ali-oss'


async function initOss(config) {
    return new OSS(config);
}

// 基本链接,当返回值中有CDN地址，则使用返回值中的地址，没有则用该地址
// const BASE_URL = "http://baixoss.oss-cn-shenzhen.aliyuncs.com";


/**
 *
 * @param filepath  文件存储路径
 * @param file 文件对象
 * @param progress  上传进度回调函数
 */
export async function uploadObject(filepath, file, progress, config) {
    const BASE_URL = process.env.VITE_GLOB_OSS_URL
    const client = await initOss(config)
    let result = await client.multipartUpload(filepath, file, { progress });

    if (result.res.status == 200) {
        if (config["cdnUrl"]) {
            return config["cdnUrl"] + filepath;
        }
        return BASE_URL + filepath
    }
}

