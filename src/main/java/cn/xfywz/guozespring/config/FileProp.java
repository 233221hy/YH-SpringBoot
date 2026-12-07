package cn.xfywz.guozespring.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "file")
public class FileProp {
    /**
     * CDN 平台加速域名，示例：https://s3.haiqikeji.com
     */
    private String cdnDomain;

    public String getCdnDomain() {
        return cdnDomain;
    }

    public void setCdnDomain(String cdnDomain) {
        this.cdnDomain = cdnDomain;
    }
}

