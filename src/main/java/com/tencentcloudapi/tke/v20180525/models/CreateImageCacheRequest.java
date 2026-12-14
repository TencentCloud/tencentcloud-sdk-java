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

public class CreateImageCacheRequest extends AbstractModel {

    /**
    * <p>用于制作镜像缓存的容器镜像列表</p>
    */
    @SerializedName("Images")
    @Expose
    private String [] Images;

    /**
    * <p>实例所属子网 ID</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>实例所属 VPC ID</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>镜像缓存名称</p>
    */
    @SerializedName("ImageCacheName")
    @Expose
    private String ImageCacheName;

    /**
    * <p>安全组 ID</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
    * <p>镜像仓库凭证数组</p>
    */
    @SerializedName("ImageRegistryCredentials")
    @Expose
    private ImageRegistryCredential [] ImageRegistryCredentials;

    /**
    * <p>用来绑定容器实例的已有EIP</p>
    */
    @SerializedName("ExistedEipId")
    @Expose
    private String ExistedEipId;

    /**
    * <p>是否为容器实例自动创建EIP，默认为false。若传true，则此参数和ExistedEipIds互斥</p>
    */
    @SerializedName("AutoCreateEip")
    @Expose
    private Boolean AutoCreateEip;

    /**
    * <p>自动创建EIP的可选参数。若传此参数，则会自动创建EIP。<br>另外此参数和ExistedEipIds互斥</p>
    */
    @SerializedName("AutoCreateEipAttribute")
    @Expose
    private EipAttribute AutoCreateEipAttribute;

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
    * <p>指定拉取镜像仓库的镜像时不校验证书。如[&quot;harbor.example.com&quot;]。</p>
    */
    @SerializedName("RegistrySkipVerifyList")
    @Expose
    private String [] RegistrySkipVerifyList;

    /**
    * <p>指定拉取镜像仓库的镜像时使用 HTTP 协议。如[&quot;harbor.example.com&quot;]。</p>
    */
    @SerializedName("RegistryHttpEndPointList")
    @Expose
    private String [] RegistryHttpEndPointList;

    /**
    * <p>自定义制作镜像缓存过程中容器实例的宿主机上的 DNS。如：<br>&quot;nameserver 4.4.4.4\nnameserver 8.8.8.8&quot;</p>
    */
    @SerializedName("ResolveConfig")
    @Expose
    private String ResolveConfig;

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
     * Get <p>实例所属子网 ID</p> 
     * @return SubnetId <p>实例所属子网 ID</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>实例所属子网 ID</p>
     * @param SubnetId <p>实例所属子网 ID</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>实例所属 VPC ID</p> 
     * @return VpcId <p>实例所属 VPC ID</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>实例所属 VPC ID</p>
     * @param VpcId <p>实例所属 VPC ID</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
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
     * Get <p>安全组 ID</p> 
     * @return SecurityGroupIds <p>安全组 ID</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>安全组 ID</p>
     * @param SecurityGroupIds <p>安全组 ID</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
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
     * Get <p>用来绑定容器实例的已有EIP</p> 
     * @return ExistedEipId <p>用来绑定容器实例的已有EIP</p>
     */
    public String getExistedEipId() {
        return this.ExistedEipId;
    }

    /**
     * Set <p>用来绑定容器实例的已有EIP</p>
     * @param ExistedEipId <p>用来绑定容器实例的已有EIP</p>
     */
    public void setExistedEipId(String ExistedEipId) {
        this.ExistedEipId = ExistedEipId;
    }

    /**
     * Get <p>是否为容器实例自动创建EIP，默认为false。若传true，则此参数和ExistedEipIds互斥</p> 
     * @return AutoCreateEip <p>是否为容器实例自动创建EIP，默认为false。若传true，则此参数和ExistedEipIds互斥</p>
     */
    public Boolean getAutoCreateEip() {
        return this.AutoCreateEip;
    }

    /**
     * Set <p>是否为容器实例自动创建EIP，默认为false。若传true，则此参数和ExistedEipIds互斥</p>
     * @param AutoCreateEip <p>是否为容器实例自动创建EIP，默认为false。若传true，则此参数和ExistedEipIds互斥</p>
     */
    public void setAutoCreateEip(Boolean AutoCreateEip) {
        this.AutoCreateEip = AutoCreateEip;
    }

    /**
     * Get <p>自动创建EIP的可选参数。若传此参数，则会自动创建EIP。<br>另外此参数和ExistedEipIds互斥</p> 
     * @return AutoCreateEipAttribute <p>自动创建EIP的可选参数。若传此参数，则会自动创建EIP。<br>另外此参数和ExistedEipIds互斥</p>
     */
    public EipAttribute getAutoCreateEipAttribute() {
        return this.AutoCreateEipAttribute;
    }

    /**
     * Set <p>自动创建EIP的可选参数。若传此参数，则会自动创建EIP。<br>另外此参数和ExistedEipIds互斥</p>
     * @param AutoCreateEipAttribute <p>自动创建EIP的可选参数。若传此参数，则会自动创建EIP。<br>另外此参数和ExistedEipIds互斥</p>
     */
    public void setAutoCreateEipAttribute(EipAttribute AutoCreateEipAttribute) {
        this.AutoCreateEipAttribute = AutoCreateEipAttribute;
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
     * Get <p>指定拉取镜像仓库的镜像时不校验证书。如[&quot;harbor.example.com&quot;]。</p> 
     * @return RegistrySkipVerifyList <p>指定拉取镜像仓库的镜像时不校验证书。如[&quot;harbor.example.com&quot;]。</p>
     */
    public String [] getRegistrySkipVerifyList() {
        return this.RegistrySkipVerifyList;
    }

    /**
     * Set <p>指定拉取镜像仓库的镜像时不校验证书。如[&quot;harbor.example.com&quot;]。</p>
     * @param RegistrySkipVerifyList <p>指定拉取镜像仓库的镜像时不校验证书。如[&quot;harbor.example.com&quot;]。</p>
     */
    public void setRegistrySkipVerifyList(String [] RegistrySkipVerifyList) {
        this.RegistrySkipVerifyList = RegistrySkipVerifyList;
    }

    /**
     * Get <p>指定拉取镜像仓库的镜像时使用 HTTP 协议。如[&quot;harbor.example.com&quot;]。</p> 
     * @return RegistryHttpEndPointList <p>指定拉取镜像仓库的镜像时使用 HTTP 协议。如[&quot;harbor.example.com&quot;]。</p>
     */
    public String [] getRegistryHttpEndPointList() {
        return this.RegistryHttpEndPointList;
    }

    /**
     * Set <p>指定拉取镜像仓库的镜像时使用 HTTP 协议。如[&quot;harbor.example.com&quot;]。</p>
     * @param RegistryHttpEndPointList <p>指定拉取镜像仓库的镜像时使用 HTTP 协议。如[&quot;harbor.example.com&quot;]。</p>
     */
    public void setRegistryHttpEndPointList(String [] RegistryHttpEndPointList) {
        this.RegistryHttpEndPointList = RegistryHttpEndPointList;
    }

    /**
     * Get <p>自定义制作镜像缓存过程中容器实例的宿主机上的 DNS。如：<br>&quot;nameserver 4.4.4.4\nnameserver 8.8.8.8&quot;</p> 
     * @return ResolveConfig <p>自定义制作镜像缓存过程中容器实例的宿主机上的 DNS。如：<br>&quot;nameserver 4.4.4.4\nnameserver 8.8.8.8&quot;</p>
     */
    public String getResolveConfig() {
        return this.ResolveConfig;
    }

    /**
     * Set <p>自定义制作镜像缓存过程中容器实例的宿主机上的 DNS。如：<br>&quot;nameserver 4.4.4.4\nnameserver 8.8.8.8&quot;</p>
     * @param ResolveConfig <p>自定义制作镜像缓存过程中容器实例的宿主机上的 DNS。如：<br>&quot;nameserver 4.4.4.4\nnameserver 8.8.8.8&quot;</p>
     */
    public void setResolveConfig(String ResolveConfig) {
        this.ResolveConfig = ResolveConfig;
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

    public CreateImageCacheRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateImageCacheRequest(CreateImageCacheRequest source) {
        if (source.Images != null) {
            this.Images = new String[source.Images.length];
            for (int i = 0; i < source.Images.length; i++) {
                this.Images[i] = new String(source.Images[i]);
            }
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.ImageCacheName != null) {
            this.ImageCacheName = new String(source.ImageCacheName);
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
        if (source.ImageRegistryCredentials != null) {
            this.ImageRegistryCredentials = new ImageRegistryCredential[source.ImageRegistryCredentials.length];
            for (int i = 0; i < source.ImageRegistryCredentials.length; i++) {
                this.ImageRegistryCredentials[i] = new ImageRegistryCredential(source.ImageRegistryCredentials[i]);
            }
        }
        if (source.ExistedEipId != null) {
            this.ExistedEipId = new String(source.ExistedEipId);
        }
        if (source.AutoCreateEip != null) {
            this.AutoCreateEip = new Boolean(source.AutoCreateEip);
        }
        if (source.AutoCreateEipAttribute != null) {
            this.AutoCreateEipAttribute = new EipAttribute(source.AutoCreateEipAttribute);
        }
        if (source.ImageCacheSize != null) {
            this.ImageCacheSize = new Long(source.ImageCacheSize);
        }
        if (source.RetentionDays != null) {
            this.RetentionDays = new Long(source.RetentionDays);
        }
        if (source.RegistrySkipVerifyList != null) {
            this.RegistrySkipVerifyList = new String[source.RegistrySkipVerifyList.length];
            for (int i = 0; i < source.RegistrySkipVerifyList.length; i++) {
                this.RegistrySkipVerifyList[i] = new String(source.RegistrySkipVerifyList[i]);
            }
        }
        if (source.RegistryHttpEndPointList != null) {
            this.RegistryHttpEndPointList = new String[source.RegistryHttpEndPointList.length];
            for (int i = 0; i < source.RegistryHttpEndPointList.length; i++) {
                this.RegistryHttpEndPointList[i] = new String(source.RegistryHttpEndPointList[i]);
            }
        }
        if (source.ResolveConfig != null) {
            this.ResolveConfig = new String(source.ResolveConfig);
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
        this.setParamArraySimple(map, prefix + "Images.", this.Images);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "ImageCacheName", this.ImageCacheName);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);
        this.setParamArrayObj(map, prefix + "ImageRegistryCredentials.", this.ImageRegistryCredentials);
        this.setParamSimple(map, prefix + "ExistedEipId", this.ExistedEipId);
        this.setParamSimple(map, prefix + "AutoCreateEip", this.AutoCreateEip);
        this.setParamObj(map, prefix + "AutoCreateEipAttribute.", this.AutoCreateEipAttribute);
        this.setParamSimple(map, prefix + "ImageCacheSize", this.ImageCacheSize);
        this.setParamSimple(map, prefix + "RetentionDays", this.RetentionDays);
        this.setParamArraySimple(map, prefix + "RegistrySkipVerifyList.", this.RegistrySkipVerifyList);
        this.setParamArraySimple(map, prefix + "RegistryHttpEndPointList.", this.RegistryHttpEndPointList);
        this.setParamSimple(map, prefix + "ResolveConfig", this.ResolveConfig);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "ImageCacheSizeRange.", this.ImageCacheSizeRange);

    }
}

