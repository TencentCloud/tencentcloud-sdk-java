/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.tke.v20180525.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateImageCacheRequest extends AbstractModel {

    /**
    * <p>镜像缓存ID</p>
    */
    @SerializedName("ImageCacheId")
    @Expose
    private String ImageCacheId;

    /**
    * <p>镜像缓存名称</p>
    */
    @SerializedName("ImageCacheName")
    @Expose
    private String ImageCacheName;

    /**
    * <p>镜像仓库凭证数组</p>
    */
    @SerializedName("ImageRegistryCredentials")
    @Expose
    private ImageRegistryCredential [] ImageRegistryCredentials;

    /**
    * <p>用于制作镜像缓存的容器镜像列表</p>
    */
    @SerializedName("Images")
    @Expose
    private String [] Images;

    /**
    * <p>镜像缓存的大小。默认为20 GiB。取值范围参考<a href="https://cloud.tencent.com/document/product/362/2353">云硬盘类型</a>中的高性能云盘类型的大小限制。</p>
    */
    @SerializedName("ImageCacheSize")
    @Expose
    private Long ImageCacheSize;

    /**
    * <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
    */
    @SerializedName("RetentionDays")
    @Expose
    private Long RetentionDays;

    /**
    * <p>安全组Id</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
    * <p>腾讯云标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>镜像缓存盘的动态容量区间</p>
    */
    @SerializedName("ImageCacheSizeRange")
    @Expose
    private ImageCacheSizeRange ImageCacheSizeRange;

    /**
     * Get <p>镜像缓存ID</p> 
     * @return ImageCacheId <p>镜像缓存ID</p>
     */
    public String getImageCacheId() {
        return this.ImageCacheId;
    }

    /**
     * Set <p>镜像缓存ID</p>
     * @param ImageCacheId <p>镜像缓存ID</p>
     */
    public void setImageCacheId(String ImageCacheId) {
        this.ImageCacheId = ImageCacheId;
    }

    /**
     * Get <p>镜像缓存名称</p> 
     * @return ImageCacheName <p>镜像缓存名称</p>
     */
    public String getImageCacheName() {
        return this.ImageCacheName;
    }

    /**
     * Set <p>镜像缓存名称</p>
     * @param ImageCacheName <p>镜像缓存名称</p>
     */
    public void setImageCacheName(String ImageCacheName) {
        this.ImageCacheName = ImageCacheName;
    }

    /**
     * Get <p>镜像仓库凭证数组</p> 
     * @return ImageRegistryCredentials <p>镜像仓库凭证数组</p>
     */
    public ImageRegistryCredential [] getImageRegistryCredentials() {
        return this.ImageRegistryCredentials;
    }

    /**
     * Set <p>镜像仓库凭证数组</p>
     * @param ImageRegistryCredentials <p>镜像仓库凭证数组</p>
     */
    public void setImageRegistryCredentials(ImageRegistryCredential [] ImageRegistryCredentials) {
        this.ImageRegistryCredentials = ImageRegistryCredentials;
    }

    /**
     * Get <p>用于制作镜像缓存的容器镜像列表</p> 
     * @return Images <p>用于制作镜像缓存的容器镜像列表</p>
     */
    public String [] getImages() {
        return this.Images;
    }

    /**
     * Set <p>用于制作镜像缓存的容器镜像列表</p>
     * @param Images <p>用于制作镜像缓存的容器镜像列表</p>
     */
    public void setImages(String [] Images) {
        this.Images = Images;
    }

    /**
     * Get <p>镜像缓存的大小。默认为20 GiB。取值范围参考<a href="https://cloud.tencent.com/document/product/362/2353">云硬盘类型</a>中的高性能云盘类型的大小限制。</p> 
     * @return ImageCacheSize <p>镜像缓存的大小。默认为20 GiB。取值范围参考<a href="https://cloud.tencent.com/document/product/362/2353">云硬盘类型</a>中的高性能云盘类型的大小限制。</p>
     */
    public Long getImageCacheSize() {
        return this.ImageCacheSize;
    }

    /**
     * Set <p>镜像缓存的大小。默认为20 GiB。取值范围参考<a href="https://cloud.tencent.com/document/product/362/2353">云硬盘类型</a>中的高性能云盘类型的大小限制。</p>
     * @param ImageCacheSize <p>镜像缓存的大小。默认为20 GiB。取值范围参考<a href="https://cloud.tencent.com/document/product/362/2353">云硬盘类型</a>中的高性能云盘类型的大小限制。</p>
     */
    public void setImageCacheSize(Long ImageCacheSize) {
        this.ImageCacheSize = ImageCacheSize;
    }

    /**
     * Get <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p> 
     * @return RetentionDays <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
     */
    public Long getRetentionDays() {
        return this.RetentionDays;
    }

    /**
     * Set <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
     * @param RetentionDays <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
     */
    public void setRetentionDays(Long RetentionDays) {
        this.RetentionDays = RetentionDays;
    }

    /**
     * Get <p>安全组Id</p> 
     * @return SecurityGroupIds <p>安全组Id</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>安全组Id</p>
     * @param SecurityGroupIds <p>安全组Id</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    /**
     * Get <p>腾讯云标签</p> 
     * @return Tags <p>腾讯云标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>腾讯云标签</p>
     * @param Tags <p>腾讯云标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>镜像缓存盘的动态容量区间</p> 
     * @return ImageCacheSizeRange <p>镜像缓存盘的动态容量区间</p>
     */
    public ImageCacheSizeRange getImageCacheSizeRange() {
        return this.ImageCacheSizeRange;
    }

    /**
     * Set <p>镜像缓存盘的动态容量区间</p>
     * @param ImageCacheSizeRange <p>镜像缓存盘的动态容量区间</p>
     */
    public void setImageCacheSizeRange(ImageCacheSizeRange ImageCacheSizeRange) {
        this.ImageCacheSizeRange = ImageCacheSizeRange;
    }

    public UpdateImageCacheRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateImageCacheRequest(UpdateImageCacheRequest source) {
        if (source.ImageCacheId != null) {
            this.ImageCacheId = new String(source.ImageCacheId);
        }
        if (source.ImageCacheName != null) {
            this.ImageCacheName = new String(source.ImageCacheName);
        }
        if (source.ImageRegistryCredentials != null) {
            this.ImageRegistryCredentials = new ImageRegistryCredential[source.ImageRegistryCredentials.length];
            for (int i = 0; i < source.ImageRegistryCredentials.length; i++) {
                this.ImageRegistryCredentials[i] = new ImageRegistryCredential(source.ImageRegistryCredentials[i]);
            }
        }
        if (source.Images != null) {
            this.Images = new String[source.Images.length];
            for (int i = 0; i < source.Images.length; i++) {
                this.Images[i] = new String(source.Images[i]);
            }
        }
        if (source.ImageCacheSize != null) {
            this.ImageCacheSize = new Long(source.ImageCacheSize);
        }
        if (source.RetentionDays != null) {
            this.RetentionDays = new Long(source.RetentionDays);
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.ImageCacheSizeRange != null) {
            this.ImageCacheSizeRange = new ImageCacheSizeRange(source.ImageCacheSizeRange);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImageCacheId", this.ImageCacheId);
        this.setParamSimple(map, prefix + "ImageCacheName", this.ImageCacheName);
        this.setParamArrayObj(map, prefix + "ImageRegistryCredentials.", this.ImageRegistryCredentials);
        this.setParamArraySimple(map, prefix + "Images.", this.Images);
        this.setParamSimple(map, prefix + "ImageCacheSize", this.ImageCacheSize);
        this.setParamSimple(map, prefix + "RetentionDays", this.RetentionDays);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "ImageCacheSizeRange.", this.ImageCacheSizeRange);

    }
}

