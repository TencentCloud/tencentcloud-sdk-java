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

public class CreateAvatarRealtimeSessionRequest extends AbstractModel {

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
    * <p>实时会话模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>创建的实时会话，是否支持动作设置</p><p>枚举值：</p><ul><li>true： 支持</li><li>false： 不支持</li></ul><p>默认值：true</p><p>只V-avatar-s2支持</p>
    */
    @SerializedName("ActionEnabled")
    @Expose
    private Boolean ActionEnabled;

    /**
    * <p>动作库ID，其中0个系统自带动作库</p><p>默认值：0</p><p>只V-avatar-s2模型支持</p>
    */
    @SerializedName("ActionLibraryId")
    @Expose
    private String ActionLibraryId;

    /**
    * <p>内容安全审核</p><p>枚举值：</p><ul><li>disabled： 不审核</li><li>strict： 开启审核</li></ul><p>默认值：disabled</p><p>只V-avatar-s2模型支持</p>
    */
    @SerializedName("Moderation")
    @Expose
    private String Moderation;

    /**
    * <p>待机动作</p><p>枚举值：</p><ul><li>true： 开启</li><li>false： 关闭</li></ul>
    */
    @SerializedName("IdleMotionEnabled")
    @Expose
    private String IdleMotionEnabled;

    /**
    * <p>转推目标地址：把数字人画面推到客户自己直播账号的推流地址，只支持 rtmp</p>
    */
    @SerializedName("PublishCdnUrl")
    @Expose
    private String PublishCdnUrl;

    /**
    * <p>实时会话数字人人设</p><p>只有V-avatar-s3模型支持</p>
    */
    @SerializedName("Persona")
    @Expose
    private String Persona;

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
     * Get <p>实时会话模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p> 
     * @return Model <p>实时会话模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>实时会话模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
     * @param Model <p>实时会话模型</p><p>枚举值：</p><ul><li>V-avatar-s2： avatar-s2</li><li>V-avatar-s3： avatar-s3</li></ul><p>默认值：V-avatar-s2</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>创建的实时会话，是否支持动作设置</p><p>枚举值：</p><ul><li>true： 支持</li><li>false： 不支持</li></ul><p>默认值：true</p><p>只V-avatar-s2支持</p> 
     * @return ActionEnabled <p>创建的实时会话，是否支持动作设置</p><p>枚举值：</p><ul><li>true： 支持</li><li>false： 不支持</li></ul><p>默认值：true</p><p>只V-avatar-s2支持</p>
     */
    public Boolean getActionEnabled() {
        return this.ActionEnabled;
    }

    /**
     * Set <p>创建的实时会话，是否支持动作设置</p><p>枚举值：</p><ul><li>true： 支持</li><li>false： 不支持</li></ul><p>默认值：true</p><p>只V-avatar-s2支持</p>
     * @param ActionEnabled <p>创建的实时会话，是否支持动作设置</p><p>枚举值：</p><ul><li>true： 支持</li><li>false： 不支持</li></ul><p>默认值：true</p><p>只V-avatar-s2支持</p>
     */
    public void setActionEnabled(Boolean ActionEnabled) {
        this.ActionEnabled = ActionEnabled;
    }

    /**
     * Get <p>动作库ID，其中0个系统自带动作库</p><p>默认值：0</p><p>只V-avatar-s2模型支持</p> 
     * @return ActionLibraryId <p>动作库ID，其中0个系统自带动作库</p><p>默认值：0</p><p>只V-avatar-s2模型支持</p>
     */
    public String getActionLibraryId() {
        return this.ActionLibraryId;
    }

    /**
     * Set <p>动作库ID，其中0个系统自带动作库</p><p>默认值：0</p><p>只V-avatar-s2模型支持</p>
     * @param ActionLibraryId <p>动作库ID，其中0个系统自带动作库</p><p>默认值：0</p><p>只V-avatar-s2模型支持</p>
     */
    public void setActionLibraryId(String ActionLibraryId) {
        this.ActionLibraryId = ActionLibraryId;
    }

    /**
     * Get <p>内容安全审核</p><p>枚举值：</p><ul><li>disabled： 不审核</li><li>strict： 开启审核</li></ul><p>默认值：disabled</p><p>只V-avatar-s2模型支持</p> 
     * @return Moderation <p>内容安全审核</p><p>枚举值：</p><ul><li>disabled： 不审核</li><li>strict： 开启审核</li></ul><p>默认值：disabled</p><p>只V-avatar-s2模型支持</p>
     */
    public String getModeration() {
        return this.Moderation;
    }

    /**
     * Set <p>内容安全审核</p><p>枚举值：</p><ul><li>disabled： 不审核</li><li>strict： 开启审核</li></ul><p>默认值：disabled</p><p>只V-avatar-s2模型支持</p>
     * @param Moderation <p>内容安全审核</p><p>枚举值：</p><ul><li>disabled： 不审核</li><li>strict： 开启审核</li></ul><p>默认值：disabled</p><p>只V-avatar-s2模型支持</p>
     */
    public void setModeration(String Moderation) {
        this.Moderation = Moderation;
    }

    /**
     * Get <p>待机动作</p><p>枚举值：</p><ul><li>true： 开启</li><li>false： 关闭</li></ul> 
     * @return IdleMotionEnabled <p>待机动作</p><p>枚举值：</p><ul><li>true： 开启</li><li>false： 关闭</li></ul>
     */
    public String getIdleMotionEnabled() {
        return this.IdleMotionEnabled;
    }

    /**
     * Set <p>待机动作</p><p>枚举值：</p><ul><li>true： 开启</li><li>false： 关闭</li></ul>
     * @param IdleMotionEnabled <p>待机动作</p><p>枚举值：</p><ul><li>true： 开启</li><li>false： 关闭</li></ul>
     */
    public void setIdleMotionEnabled(String IdleMotionEnabled) {
        this.IdleMotionEnabled = IdleMotionEnabled;
    }

    /**
     * Get <p>转推目标地址：把数字人画面推到客户自己直播账号的推流地址，只支持 rtmp</p> 
     * @return PublishCdnUrl <p>转推目标地址：把数字人画面推到客户自己直播账号的推流地址，只支持 rtmp</p>
     */
    public String getPublishCdnUrl() {
        return this.PublishCdnUrl;
    }

    /**
     * Set <p>转推目标地址：把数字人画面推到客户自己直播账号的推流地址，只支持 rtmp</p>
     * @param PublishCdnUrl <p>转推目标地址：把数字人画面推到客户自己直播账号的推流地址，只支持 rtmp</p>
     */
    public void setPublishCdnUrl(String PublishCdnUrl) {
        this.PublishCdnUrl = PublishCdnUrl;
    }

    /**
     * Get <p>实时会话数字人人设</p><p>只有V-avatar-s3模型支持</p> 
     * @return Persona <p>实时会话数字人人设</p><p>只有V-avatar-s3模型支持</p>
     */
    public String getPersona() {
        return this.Persona;
    }

    /**
     * Set <p>实时会话数字人人设</p><p>只有V-avatar-s3模型支持</p>
     * @param Persona <p>实时会话数字人人设</p><p>只有V-avatar-s3模型支持</p>
     */
    public void setPersona(String Persona) {
        this.Persona = Persona;
    }

    public CreateAvatarRealtimeSessionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAvatarRealtimeSessionRequest(CreateAvatarRealtimeSessionRequest source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.ImageUrl != null) {
            this.ImageUrl = new String(source.ImageUrl);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.ActionEnabled != null) {
            this.ActionEnabled = new Boolean(source.ActionEnabled);
        }
        if (source.ActionLibraryId != null) {
            this.ActionLibraryId = new String(source.ActionLibraryId);
        }
        if (source.Moderation != null) {
            this.Moderation = new String(source.Moderation);
        }
        if (source.IdleMotionEnabled != null) {
            this.IdleMotionEnabled = new String(source.IdleMotionEnabled);
        }
        if (source.PublishCdnUrl != null) {
            this.PublishCdnUrl = new String(source.PublishCdnUrl);
        }
        if (source.Persona != null) {
            this.Persona = new String(source.Persona);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "ImageUrl", this.ImageUrl);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "ActionEnabled", this.ActionEnabled);
        this.setParamSimple(map, prefix + "ActionLibraryId", this.ActionLibraryId);
        this.setParamSimple(map, prefix + "Moderation", this.Moderation);
        this.setParamSimple(map, prefix + "IdleMotionEnabled", this.IdleMotionEnabled);
        this.setParamSimple(map, prefix + "PublishCdnUrl", this.PublishCdnUrl);
        this.setParamSimple(map, prefix + "Persona", this.Persona);

    }
}

