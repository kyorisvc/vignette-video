package org.jeecg.modules.system.vo;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Data
public class SysUserUploadVo {

    private String userId;
    private String bizPath;
    private MultipartFile file;
    private String customBucket;
    private String customEndPoint;
    private String customAccessKeyId;
    private String customAccessKeySec;
    private String customStaticDomain;
    private InputStream fileStream;
    private String fileName;
    private String contentType;

    public SysUserUploadVo(String userId,String bizPath,MultipartFile file,String customBucket,
                           String customEndPoint,String customAccessKeyId,String customAccessKeySec,
                           String customStaticDomain){
        this.userId = userId;
        this.bizPath = bizPath;
        this.file = file;
        this.customBucket = customBucket;
        this.customEndPoint = customEndPoint;
        this.customAccessKeyId = customAccessKeyId;
        this.customAccessKeySec = customAccessKeySec;
        this.customStaticDomain = customStaticDomain;
    }
}
