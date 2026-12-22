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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreatePreCacheImageTaskRequest extends AbstractModel {

    /**
    * <p>镜像地址。仅支持 repository:tag、repository@sha256:&lt;64 位摘要&gt; 或 repository:tag@sha256:&lt;64 位摘要&gt;。</p>
    */
    @SerializedName("Image")
    @Expose
    private String Image;

    /**
    * <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code></p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
    */
    @SerializedName("ImageRegistryType")
    @Expose
    private String ImageRegistryType;

    /**
    * <p>镜像仓库配置</p>
    */
    @SerializedName("ImageRegistryConfig")
    @Expose
    private ImageRegistryConfig ImageRegistryConfig;

    /**
    * <p>镜像预热类型</p><p>枚举值：</p><ul><li>image： 镜像预热</li><li>image_volume： 镜像卷预热</li></ul><p>默认值：image</p>
    */
    @SerializedName("PreCacheType")
    @Expose
    private String PreCacheType;

    /**
    * <p>镜像或镜像卷的闲置清理设置。</p><p>枚举值：</p><ul><li>inherit： 继承账号配置的自动清理策略</li><li>0： 永不自动清理</li><li>正整数加 m/h/d： 空闲相应时间后自动清理</li></ul><p>默认值：inherit</p><p>新建资源时，未传此参数则继承账号策略。重复预热并复用已有资源时，未传此参数则保留原设置。</p>
    */
    @SerializedName("IdleTTL")
    @Expose
    private String IdleTTL;

    /**
     * Get <p>镜像地址。仅支持 repository:tag、repository@sha256:&lt;64 位摘要&gt; 或 repository:tag@sha256:&lt;64 位摘要&gt;。</p> 
     * @return Image <p>镜像地址。仅支持 repository:tag、repository@sha256:&lt;64 位摘要&gt; 或 repository:tag@sha256:&lt;64 位摘要&gt;。</p>
     */
    public String getImage() {
        return this.Image;
    }

    /**
     * Set <p>镜像地址。仅支持 repository:tag、repository@sha256:&lt;64 位摘要&gt; 或 repository:tag@sha256:&lt;64 位摘要&gt;。</p>
     * @param Image <p>镜像地址。仅支持 repository:tag、repository@sha256:&lt;64 位摘要&gt; 或 repository:tag@sha256:&lt;64 位摘要&gt;。</p>
     */
    public void setImage(String Image) {
        this.Image = Image;
    }

    /**
     * Get <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code></p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul> 
     * @return ImageRegistryType <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code></p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
     */
    public String getImageRegistryType() {
        return this.ImageRegistryType;
    }

    /**
     * Set <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code></p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
     * @param ImageRegistryType <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code></p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
     */
    public void setImageRegistryType(String ImageRegistryType) {
        this.ImageRegistryType = ImageRegistryType;
    }

    /**
     * Get <p>镜像仓库配置</p> 
     * @return ImageRegistryConfig <p>镜像仓库配置</p>
     */
    public ImageRegistryConfig getImageRegistryConfig() {
        return this.ImageRegistryConfig;
    }

    /**
     * Set <p>镜像仓库配置</p>
     * @param ImageRegistryConfig <p>镜像仓库配置</p>
     */
    public void setImageRegistryConfig(ImageRegistryConfig ImageRegistryConfig) {
        this.ImageRegistryConfig = ImageRegistryConfig;
    }

    /**
     * Get <p>镜像预热类型</p><p>枚举值：</p><ul><li>image： 镜像预热</li><li>image_volume： 镜像卷预热</li></ul><p>默认值：image</p> 
     * @return PreCacheType <p>镜像预热类型</p><p>枚举值：</p><ul><li>image： 镜像预热</li><li>image_volume： 镜像卷预热</li></ul><p>默认值：image</p>
     */
    public String getPreCacheType() {
        return this.PreCacheType;
    }

    /**
     * Set <p>镜像预热类型</p><p>枚举值：</p><ul><li>image： 镜像预热</li><li>image_volume： 镜像卷预热</li></ul><p>默认值：image</p>
     * @param PreCacheType <p>镜像预热类型</p><p>枚举值：</p><ul><li>image： 镜像预热</li><li>image_volume： 镜像卷预热</li></ul><p>默认值：image</p>
     */
    public void setPreCacheType(String PreCacheType) {
        this.PreCacheType = PreCacheType;
    }

    /**
     * Get <p>镜像或镜像卷的闲置清理设置。</p><p>枚举值：</p><ul><li>inherit： 继承账号配置的自动清理策略</li><li>0： 永不自动清理</li><li>正整数加 m/h/d： 空闲相应时间后自动清理</li></ul><p>默认值：inherit</p><p>新建资源时，未传此参数则继承账号策略。重复预热并复用已有资源时，未传此参数则保留原设置。</p> 
     * @return IdleTTL <p>镜像或镜像卷的闲置清理设置。</p><p>枚举值：</p><ul><li>inherit： 继承账号配置的自动清理策略</li><li>0： 永不自动清理</li><li>正整数加 m/h/d： 空闲相应时间后自动清理</li></ul><p>默认值：inherit</p><p>新建资源时，未传此参数则继承账号策略。重复预热并复用已有资源时，未传此参数则保留原设置。</p>
     */
    public String getIdleTTL() {
        return this.IdleTTL;
    }

    /**
     * Set <p>镜像或镜像卷的闲置清理设置。</p><p>枚举值：</p><ul><li>inherit： 继承账号配置的自动清理策略</li><li>0： 永不自动清理</li><li>正整数加 m/h/d： 空闲相应时间后自动清理</li></ul><p>默认值：inherit</p><p>新建资源时，未传此参数则继承账号策略。重复预热并复用已有资源时，未传此参数则保留原设置。</p>
     * @param IdleTTL <p>镜像或镜像卷的闲置清理设置。</p><p>枚举值：</p><ul><li>inherit： 继承账号配置的自动清理策略</li><li>0： 永不自动清理</li><li>正整数加 m/h/d： 空闲相应时间后自动清理</li></ul><p>默认值：inherit</p><p>新建资源时，未传此参数则继承账号策略。重复预热并复用已有资源时，未传此参数则保留原设置。</p>
     */
    public void setIdleTTL(String IdleTTL) {
        this.IdleTTL = IdleTTL;
    }

    public CreatePreCacheImageTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreatePreCacheImageTaskRequest(CreatePreCacheImageTaskRequest source) {
        if (source.Image != null) {
            this.Image = new String(source.Image);
        }
        if (source.ImageRegistryType != null) {
            this.ImageRegistryType = new String(source.ImageRegistryType);
        }
        if (source.ImageRegistryConfig != null) {
            this.ImageRegistryConfig = new ImageRegistryConfig(source.ImageRegistryConfig);
        }
        if (source.PreCacheType != null) {
            this.PreCacheType = new String(source.PreCacheType);
        }
        if (source.IdleTTL != null) {
            this.IdleTTL = new String(source.IdleTTL);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Image", this.Image);
        this.setParamSimple(map, prefix + "ImageRegistryType", this.ImageRegistryType);
        this.setParamObj(map, prefix + "ImageRegistryConfig.", this.ImageRegistryConfig);
        this.setParamSimple(map, prefix + "PreCacheType", this.PreCacheType);
        this.setParamSimple(map, prefix + "IdleTTL", this.IdleTTL);

    }
}

