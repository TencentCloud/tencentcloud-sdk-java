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

public class CreateAvatarEditingLiveRequest extends AbstractModel {

    /**
    * <p>通道ID，这里是待编辑的直播流的源ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>各种编辑场景的参考图</p>
    */
    @SerializedName("ImageUrl")
    @Expose
    private String ImageUrl;

    /**
    * <p>支持的编辑类型</p><p>枚举值：</p><ul><li>style_transfer： 整体风格迁移</li><li>virtual_tryon： 虚拟试穿</li><li>subject_replacement： 主体替换</li><li>background_replacement： 背景替换</li></ul><p>默认值：style_transfer</p>
    */
    @SerializedName("EditingType")
    @Expose
    private String EditingType;

    /**
    * <p>转推给cdn的url地址</p>
    */
    @SerializedName("PublishCdnUrl")
    @Expose
    private String PublishCdnUrl;

    /**
    * <p>实时编辑模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>编辑所需要的源图片</p>
    */
    @SerializedName("ImageUrls")
    @Expose
    private String [] ImageUrls;

    /**
    * <p>想编辑的内容提示词</p>
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * <p>表示开启提示词增强，平台先增强提示词，再开始编辑。</p><p>枚举值：</p><ul><li>true： 开启提示词增强</li><li>false： 关闭提示词增强</li></ul><p>直接使用传入的 prompt。 省略或 null 时默认为 true； 已使用增强接口返回的 prompt 时，传 false，避免重复增强</p>
    */
    @SerializedName("Enhance")
    @Expose
    private String Enhance;

    /**
     * Get <p>通道ID，这里是待编辑的直播流的源ID</p> 
     * @return ChannelId <p>通道ID，这里是待编辑的直播流的源ID</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道ID，这里是待编辑的直播流的源ID</p>
     * @param ChannelId <p>通道ID，这里是待编辑的直播流的源ID</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>各种编辑场景的参考图</p> 
     * @return ImageUrl <p>各种编辑场景的参考图</p>
     */
    public String getImageUrl() {
        return this.ImageUrl;
    }

    /**
     * Set <p>各种编辑场景的参考图</p>
     * @param ImageUrl <p>各种编辑场景的参考图</p>
     */
    public void setImageUrl(String ImageUrl) {
        this.ImageUrl = ImageUrl;
    }

    /**
     * Get <p>支持的编辑类型</p><p>枚举值：</p><ul><li>style_transfer： 整体风格迁移</li><li>virtual_tryon： 虚拟试穿</li><li>subject_replacement： 主体替换</li><li>background_replacement： 背景替换</li></ul><p>默认值：style_transfer</p> 
     * @return EditingType <p>支持的编辑类型</p><p>枚举值：</p><ul><li>style_transfer： 整体风格迁移</li><li>virtual_tryon： 虚拟试穿</li><li>subject_replacement： 主体替换</li><li>background_replacement： 背景替换</li></ul><p>默认值：style_transfer</p>
     */
    public String getEditingType() {
        return this.EditingType;
    }

    /**
     * Set <p>支持的编辑类型</p><p>枚举值：</p><ul><li>style_transfer： 整体风格迁移</li><li>virtual_tryon： 虚拟试穿</li><li>subject_replacement： 主体替换</li><li>background_replacement： 背景替换</li></ul><p>默认值：style_transfer</p>
     * @param EditingType <p>支持的编辑类型</p><p>枚举值：</p><ul><li>style_transfer： 整体风格迁移</li><li>virtual_tryon： 虚拟试穿</li><li>subject_replacement： 主体替换</li><li>background_replacement： 背景替换</li></ul><p>默认值：style_transfer</p>
     */
    public void setEditingType(String EditingType) {
        this.EditingType = EditingType;
    }

    /**
     * Get <p>转推给cdn的url地址</p> 
     * @return PublishCdnUrl <p>转推给cdn的url地址</p>
     */
    public String getPublishCdnUrl() {
        return this.PublishCdnUrl;
    }

    /**
     * Set <p>转推给cdn的url地址</p>
     * @param PublishCdnUrl <p>转推给cdn的url地址</p>
     */
    public void setPublishCdnUrl(String PublishCdnUrl) {
        this.PublishCdnUrl = PublishCdnUrl;
    }

    /**
     * Get <p>实时编辑模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p> 
     * @return Model <p>实时编辑模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>实时编辑模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
     * @param Model <p>实时编辑模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>编辑所需要的源图片</p> 
     * @return ImageUrls <p>编辑所需要的源图片</p>
     */
    public String [] getImageUrls() {
        return this.ImageUrls;
    }

    /**
     * Set <p>编辑所需要的源图片</p>
     * @param ImageUrls <p>编辑所需要的源图片</p>
     */
    public void setImageUrls(String [] ImageUrls) {
        this.ImageUrls = ImageUrls;
    }

    /**
     * Get <p>想编辑的内容提示词</p> 
     * @return Prompt <p>想编辑的内容提示词</p>
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set <p>想编辑的内容提示词</p>
     * @param Prompt <p>想编辑的内容提示词</p>
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get <p>表示开启提示词增强，平台先增强提示词，再开始编辑。</p><p>枚举值：</p><ul><li>true： 开启提示词增强</li><li>false： 关闭提示词增强</li></ul><p>直接使用传入的 prompt。 省略或 null 时默认为 true； 已使用增强接口返回的 prompt 时，传 false，避免重复增强</p> 
     * @return Enhance <p>表示开启提示词增强，平台先增强提示词，再开始编辑。</p><p>枚举值：</p><ul><li>true： 开启提示词增强</li><li>false： 关闭提示词增强</li></ul><p>直接使用传入的 prompt。 省略或 null 时默认为 true； 已使用增强接口返回的 prompt 时，传 false，避免重复增强</p>
     */
    public String getEnhance() {
        return this.Enhance;
    }

    /**
     * Set <p>表示开启提示词增强，平台先增强提示词，再开始编辑。</p><p>枚举值：</p><ul><li>true： 开启提示词增强</li><li>false： 关闭提示词增强</li></ul><p>直接使用传入的 prompt。 省略或 null 时默认为 true； 已使用增强接口返回的 prompt 时，传 false，避免重复增强</p>
     * @param Enhance <p>表示开启提示词增强，平台先增强提示词，再开始编辑。</p><p>枚举值：</p><ul><li>true： 开启提示词增强</li><li>false： 关闭提示词增强</li></ul><p>直接使用传入的 prompt。 省略或 null 时默认为 true； 已使用增强接口返回的 prompt 时，传 false，避免重复增强</p>
     */
    public void setEnhance(String Enhance) {
        this.Enhance = Enhance;
    }

    public CreateAvatarEditingLiveRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAvatarEditingLiveRequest(CreateAvatarEditingLiveRequest source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.ImageUrl != null) {
            this.ImageUrl = new String(source.ImageUrl);
        }
        if (source.EditingType != null) {
            this.EditingType = new String(source.EditingType);
        }
        if (source.PublishCdnUrl != null) {
            this.PublishCdnUrl = new String(source.PublishCdnUrl);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.ImageUrls != null) {
            this.ImageUrls = new String[source.ImageUrls.length];
            for (int i = 0; i < source.ImageUrls.length; i++) {
                this.ImageUrls[i] = new String(source.ImageUrls[i]);
            }
        }
        if (source.Prompt != null) {
            this.Prompt = new String(source.Prompt);
        }
        if (source.Enhance != null) {
            this.Enhance = new String(source.Enhance);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "ImageUrl", this.ImageUrl);
        this.setParamSimple(map, prefix + "EditingType", this.EditingType);
        this.setParamSimple(map, prefix + "PublishCdnUrl", this.PublishCdnUrl);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamArraySimple(map, prefix + "ImageUrls.", this.ImageUrls);
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "Enhance", this.Enhance);

    }
}

