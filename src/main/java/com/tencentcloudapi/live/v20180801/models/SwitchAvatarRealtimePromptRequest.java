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

public class SwitchAvatarRealtimePromptRequest extends AbstractModel {

    /**
    * <p>通道ID，通常是待编辑的直播流的源ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>动作类型</p><p>枚举值：</p><ul><li>switch： 切换</li><li>remove： 删除</li></ul>
    */
    @SerializedName("OpType")
    @Expose
    private String OpType;

    /**
    * <p>切换动作的具体参数</p>
    */
    @SerializedName("Images")
    @Expose
    private LiveAvatarMaterials [] Images;

    /**
     * Get <p>通道ID，通常是待编辑的直播流的源ID</p> 
     * @return ChannelId <p>通道ID，通常是待编辑的直播流的源ID</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道ID，通常是待编辑的直播流的源ID</p>
     * @param ChannelId <p>通道ID，通常是待编辑的直播流的源ID</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>动作类型</p><p>枚举值：</p><ul><li>switch： 切换</li><li>remove： 删除</li></ul> 
     * @return OpType <p>动作类型</p><p>枚举值：</p><ul><li>switch： 切换</li><li>remove： 删除</li></ul>
     */
    public String getOpType() {
        return this.OpType;
    }

    /**
     * Set <p>动作类型</p><p>枚举值：</p><ul><li>switch： 切换</li><li>remove： 删除</li></ul>
     * @param OpType <p>动作类型</p><p>枚举值：</p><ul><li>switch： 切换</li><li>remove： 删除</li></ul>
     */
    public void setOpType(String OpType) {
        this.OpType = OpType;
    }

    /**
     * Get <p>切换动作的具体参数</p> 
     * @return Images <p>切换动作的具体参数</p>
     */
    public LiveAvatarMaterials [] getImages() {
        return this.Images;
    }

    /**
     * Set <p>切换动作的具体参数</p>
     * @param Images <p>切换动作的具体参数</p>
     */
    public void setImages(LiveAvatarMaterials [] Images) {
        this.Images = Images;
    }

    public SwitchAvatarRealtimePromptRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SwitchAvatarRealtimePromptRequest(SwitchAvatarRealtimePromptRequest source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.OpType != null) {
            this.OpType = new String(source.OpType);
        }
        if (source.Images != null) {
            this.Images = new LiveAvatarMaterials[source.Images.length];
            for (int i = 0; i < source.Images.length; i++) {
                this.Images[i] = new LiveAvatarMaterials(source.Images[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "OpType", this.OpType);
        this.setParamArrayObj(map, prefix + "Images.", this.Images);

    }
}

