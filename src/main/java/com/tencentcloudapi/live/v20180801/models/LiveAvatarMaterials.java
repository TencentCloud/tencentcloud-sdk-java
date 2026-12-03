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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LiveAvatarMaterials extends AbstractModel {

    /**
    * <p>切换场景所需要的参考图</p>
    */
    @SerializedName("ImageUri")
    @Expose
    private String ImageUri;

    /**
    * <p>每张参考图的唯一标识，由调用方自己定义，核心作用是后续能定点移除这张图</p>
    */
    @SerializedName("ImageId")
    @Expose
    private String ImageId;

    /**
    * <p>切换场景的类型</p><p>枚举值：</p><ul><li>object： 加手持物或者道具</li><li>garment： 换装</li><li>background： 换背景</li></ul><p>默认值：为空，表示服务端自动识别</p>
    */
    @SerializedName("Kind")
    @Expose
    private String Kind;

    /**
    * <p>切换场景，配合参考图，更好的呈现效果</p>
    */
    @SerializedName("UserText")
    @Expose
    private String UserText;

    /**
     * Get <p>切换场景所需要的参考图</p> 
     * @return ImageUri <p>切换场景所需要的参考图</p>
     */
    public String getImageUri() {
        return this.ImageUri;
    }

    /**
     * Set <p>切换场景所需要的参考图</p>
     * @param ImageUri <p>切换场景所需要的参考图</p>
     */
    public void setImageUri(String ImageUri) {
        this.ImageUri = ImageUri;
    }

    /**
     * Get <p>每张参考图的唯一标识，由调用方自己定义，核心作用是后续能定点移除这张图</p> 
     * @return ImageId <p>每张参考图的唯一标识，由调用方自己定义，核心作用是后续能定点移除这张图</p>
     */
    public String getImageId() {
        return this.ImageId;
    }

    /**
     * Set <p>每张参考图的唯一标识，由调用方自己定义，核心作用是后续能定点移除这张图</p>
     * @param ImageId <p>每张参考图的唯一标识，由调用方自己定义，核心作用是后续能定点移除这张图</p>
     */
    public void setImageId(String ImageId) {
        this.ImageId = ImageId;
    }

    /**
     * Get <p>切换场景的类型</p><p>枚举值：</p><ul><li>object： 加手持物或者道具</li><li>garment： 换装</li><li>background： 换背景</li></ul><p>默认值：为空，表示服务端自动识别</p> 
     * @return Kind <p>切换场景的类型</p><p>枚举值：</p><ul><li>object： 加手持物或者道具</li><li>garment： 换装</li><li>background： 换背景</li></ul><p>默认值：为空，表示服务端自动识别</p>
     */
    public String getKind() {
        return this.Kind;
    }

    /**
     * Set <p>切换场景的类型</p><p>枚举值：</p><ul><li>object： 加手持物或者道具</li><li>garment： 换装</li><li>background： 换背景</li></ul><p>默认值：为空，表示服务端自动识别</p>
     * @param Kind <p>切换场景的类型</p><p>枚举值：</p><ul><li>object： 加手持物或者道具</li><li>garment： 换装</li><li>background： 换背景</li></ul><p>默认值：为空，表示服务端自动识别</p>
     */
    public void setKind(String Kind) {
        this.Kind = Kind;
    }

    /**
     * Get <p>切换场景，配合参考图，更好的呈现效果</p> 
     * @return UserText <p>切换场景，配合参考图，更好的呈现效果</p>
     */
    public String getUserText() {
        return this.UserText;
    }

    /**
     * Set <p>切换场景，配合参考图，更好的呈现效果</p>
     * @param UserText <p>切换场景，配合参考图，更好的呈现效果</p>
     */
    public void setUserText(String UserText) {
        this.UserText = UserText;
    }

    public LiveAvatarMaterials() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LiveAvatarMaterials(LiveAvatarMaterials source) {
        if (source.ImageUri != null) {
            this.ImageUri = new String(source.ImageUri);
        }
        if (source.ImageId != null) {
            this.ImageId = new String(source.ImageId);
        }
        if (source.Kind != null) {
            this.Kind = new String(source.Kind);
        }
        if (source.UserText != null) {
            this.UserText = new String(source.UserText);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImageUri", this.ImageUri);
        this.setParamSimple(map, prefix + "ImageId", this.ImageId);
        this.setParamSimple(map, prefix + "Kind", this.Kind);
        this.setParamSimple(map, prefix + "UserText", this.UserText);

    }
}

