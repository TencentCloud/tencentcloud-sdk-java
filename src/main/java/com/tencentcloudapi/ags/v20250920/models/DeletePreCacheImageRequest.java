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

public class DeletePreCacheImageRequest extends AbstractModel {

    /**
    * <p>镜像地址</p>
    */
    @SerializedName("Image")
    @Expose
    private String Image;

    /**
    * <p>镜像摘要。按镜像参数定位时，请使用创建预热任务返回的 ImageDigest。</p>
    */
    @SerializedName("ImageDigest")
    @Expose
    private String ImageDigest;

    /**
    * <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code> 。</p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
    */
    @SerializedName("ImageRegistryType")
    @Expose
    private String ImageRegistryType;

    /**
    * <p>预热资源 ID。普通镜像以 pcimg- 开头，镜像卷以 pcvol- 开头。</p><p>按 ID 卸载镜像卷须同时指定 PreCacheType 为 image_volume。也可改用 Image、ImageDigest 和 ImageRegistryType 三个参数定位，两种方式互斥。</p>
    */
    @SerializedName("PreCacheImageId")
    @Expose
    private String PreCacheImageId;

    /**
    * <p>预热资源类型</p><p>枚举值：</p><ul><li>image： 普通镜像</li><li>image_volume： 镜像卷</li></ul><p>默认值：image</p><p>卸载镜像卷时请指定 image_volume。仅卸载当前账号的预热记录，保留底层镜像卷，资源被引用时不能卸载。</p>
    */
    @SerializedName("PreCacheType")
    @Expose
    private String PreCacheType;

    /**
     * Get <p>镜像地址</p> 
     * @return Image <p>镜像地址</p>
     */
    public String getImage() {
        return this.Image;
    }

    /**
     * Set <p>镜像地址</p>
     * @param Image <p>镜像地址</p>
     */
    public void setImage(String Image) {
        this.Image = Image;
    }

    /**
     * Get <p>镜像摘要。按镜像参数定位时，请使用创建预热任务返回的 ImageDigest。</p> 
     * @return ImageDigest <p>镜像摘要。按镜像参数定位时，请使用创建预热任务返回的 ImageDigest。</p>
     */
    public String getImageDigest() {
        return this.ImageDigest;
    }

    /**
     * Set <p>镜像摘要。按镜像参数定位时，请使用创建预热任务返回的 ImageDigest。</p>
     * @param ImageDigest <p>镜像摘要。按镜像参数定位时，请使用创建预热任务返回的 ImageDigest。</p>
     */
    public void setImageDigest(String ImageDigest) {
        this.ImageDigest = ImageDigest;
    }

    /**
     * Get <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code> 。</p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul> 
     * @return ImageRegistryType <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code> 。</p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
     */
    public String getImageRegistryType() {
        return this.ImageRegistryType;
    }

    /**
     * Set <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code> 。</p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
     * @param ImageRegistryType <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code> 。</p><p>枚举值：</p><ul><li>enterprise： tcr 企业容器镜像服务</li><li>personal： ccr 个人容器镜像服务</li></ul>
     */
    public void setImageRegistryType(String ImageRegistryType) {
        this.ImageRegistryType = ImageRegistryType;
    }

    /**
     * Get <p>预热资源 ID。普通镜像以 pcimg- 开头，镜像卷以 pcvol- 开头。</p><p>按 ID 卸载镜像卷须同时指定 PreCacheType 为 image_volume。也可改用 Image、ImageDigest 和 ImageRegistryType 三个参数定位，两种方式互斥。</p> 
     * @return PreCacheImageId <p>预热资源 ID。普通镜像以 pcimg- 开头，镜像卷以 pcvol- 开头。</p><p>按 ID 卸载镜像卷须同时指定 PreCacheType 为 image_volume。也可改用 Image、ImageDigest 和 ImageRegistryType 三个参数定位，两种方式互斥。</p>
     */
    public String getPreCacheImageId() {
        return this.PreCacheImageId;
    }

    /**
     * Set <p>预热资源 ID。普通镜像以 pcimg- 开头，镜像卷以 pcvol- 开头。</p><p>按 ID 卸载镜像卷须同时指定 PreCacheType 为 image_volume。也可改用 Image、ImageDigest 和 ImageRegistryType 三个参数定位，两种方式互斥。</p>
     * @param PreCacheImageId <p>预热资源 ID。普通镜像以 pcimg- 开头，镜像卷以 pcvol- 开头。</p><p>按 ID 卸载镜像卷须同时指定 PreCacheType 为 image_volume。也可改用 Image、ImageDigest 和 ImageRegistryType 三个参数定位，两种方式互斥。</p>
     */
    public void setPreCacheImageId(String PreCacheImageId) {
        this.PreCacheImageId = PreCacheImageId;
    }

    /**
     * Get <p>预热资源类型</p><p>枚举值：</p><ul><li>image： 普通镜像</li><li>image_volume： 镜像卷</li></ul><p>默认值：image</p><p>卸载镜像卷时请指定 image_volume。仅卸载当前账号的预热记录，保留底层镜像卷，资源被引用时不能卸载。</p> 
     * @return PreCacheType <p>预热资源类型</p><p>枚举值：</p><ul><li>image： 普通镜像</li><li>image_volume： 镜像卷</li></ul><p>默认值：image</p><p>卸载镜像卷时请指定 image_volume。仅卸载当前账号的预热记录，保留底层镜像卷，资源被引用时不能卸载。</p>
     */
    public String getPreCacheType() {
        return this.PreCacheType;
    }

    /**
     * Set <p>预热资源类型</p><p>枚举值：</p><ul><li>image： 普通镜像</li><li>image_volume： 镜像卷</li></ul><p>默认值：image</p><p>卸载镜像卷时请指定 image_volume。仅卸载当前账号的预热记录，保留底层镜像卷，资源被引用时不能卸载。</p>
     * @param PreCacheType <p>预热资源类型</p><p>枚举值：</p><ul><li>image： 普通镜像</li><li>image_volume： 镜像卷</li></ul><p>默认值：image</p><p>卸载镜像卷时请指定 image_volume。仅卸载当前账号的预热记录，保留底层镜像卷，资源被引用时不能卸载。</p>
     */
    public void setPreCacheType(String PreCacheType) {
        this.PreCacheType = PreCacheType;
    }

    public DeletePreCacheImageRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeletePreCacheImageRequest(DeletePreCacheImageRequest source) {
        if (source.Image != null) {
            this.Image = new String(source.Image);
        }
        if (source.ImageDigest != null) {
            this.ImageDigest = new String(source.ImageDigest);
        }
        if (source.ImageRegistryType != null) {
            this.ImageRegistryType = new String(source.ImageRegistryType);
        }
        if (source.PreCacheImageId != null) {
            this.PreCacheImageId = new String(source.PreCacheImageId);
        }
        if (source.PreCacheType != null) {
            this.PreCacheType = new String(source.PreCacheType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Image", this.Image);
        this.setParamSimple(map, prefix + "ImageDigest", this.ImageDigest);
        this.setParamSimple(map, prefix + "ImageRegistryType", this.ImageRegistryType);
        this.setParamSimple(map, prefix + "PreCacheImageId", this.PreCacheImageId);
        this.setParamSimple(map, prefix + "PreCacheType", this.PreCacheType);

    }
}

