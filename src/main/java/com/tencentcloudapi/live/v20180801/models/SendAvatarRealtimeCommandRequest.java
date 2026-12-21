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

public class SendAvatarRealtimeCommandRequest extends AbstractModel {

    /**
    * <p>通道ID，通常是实时会话直播流ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>切换形象时的形象图</p>
    */
    @SerializedName("ImageUrl")
    @Expose
    private String ImageUrl;

    /**
    * <p>实时会话切换形象命令</p><p>枚举值：</p><ul><li>switch_avatar： 切换形象</li><li>baseline_reset： 复位</li></ul>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>是否形象准备好就切</p><p>枚举值：</p><ul><li>false： 转场视频播完再切</li><li>true： 形象准备就绪就切</li></ul><p>默认值：false</p>
    */
    @SerializedName("SwitchOnReady")
    @Expose
    private String SwitchOnReady;

    /**
    * <p>转场视频</p><p>最大支持十个转场视频</p>
    */
    @SerializedName("SwitchVideos")
    @Expose
    private String [] SwitchVideos;

    /**
     * Get <p>通道ID，通常是实时会话直播流ID</p> 
     * @return ChannelId <p>通道ID，通常是实时会话直播流ID</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道ID，通常是实时会话直播流ID</p>
     * @param ChannelId <p>通道ID，通常是实时会话直播流ID</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>切换形象时的形象图</p> 
     * @return ImageUrl <p>切换形象时的形象图</p>
     */
    public String getImageUrl() {
        return this.ImageUrl;
    }

    /**
     * Set <p>切换形象时的形象图</p>
     * @param ImageUrl <p>切换形象时的形象图</p>
     */
    public void setImageUrl(String ImageUrl) {
        this.ImageUrl = ImageUrl;
    }

    /**
     * Get <p>实时会话切换形象命令</p><p>枚举值：</p><ul><li>switch_avatar： 切换形象</li><li>baseline_reset： 复位</li></ul> 
     * @return Command <p>实时会话切换形象命令</p><p>枚举值：</p><ul><li>switch_avatar： 切换形象</li><li>baseline_reset： 复位</li></ul>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>实时会话切换形象命令</p><p>枚举值：</p><ul><li>switch_avatar： 切换形象</li><li>baseline_reset： 复位</li></ul>
     * @param Command <p>实时会话切换形象命令</p><p>枚举值：</p><ul><li>switch_avatar： 切换形象</li><li>baseline_reset： 复位</li></ul>
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>是否形象准备好就切</p><p>枚举值：</p><ul><li>false： 转场视频播完再切</li><li>true： 形象准备就绪就切</li></ul><p>默认值：false</p> 
     * @return SwitchOnReady <p>是否形象准备好就切</p><p>枚举值：</p><ul><li>false： 转场视频播完再切</li><li>true： 形象准备就绪就切</li></ul><p>默认值：false</p>
     */
    public String getSwitchOnReady() {
        return this.SwitchOnReady;
    }

    /**
     * Set <p>是否形象准备好就切</p><p>枚举值：</p><ul><li>false： 转场视频播完再切</li><li>true： 形象准备就绪就切</li></ul><p>默认值：false</p>
     * @param SwitchOnReady <p>是否形象准备好就切</p><p>枚举值：</p><ul><li>false： 转场视频播完再切</li><li>true： 形象准备就绪就切</li></ul><p>默认值：false</p>
     */
    public void setSwitchOnReady(String SwitchOnReady) {
        this.SwitchOnReady = SwitchOnReady;
    }

    /**
     * Get <p>转场视频</p><p>最大支持十个转场视频</p> 
     * @return SwitchVideos <p>转场视频</p><p>最大支持十个转场视频</p>
     */
    public String [] getSwitchVideos() {
        return this.SwitchVideos;
    }

    /**
     * Set <p>转场视频</p><p>最大支持十个转场视频</p>
     * @param SwitchVideos <p>转场视频</p><p>最大支持十个转场视频</p>
     */
    public void setSwitchVideos(String [] SwitchVideos) {
        this.SwitchVideos = SwitchVideos;
    }

    public SendAvatarRealtimeCommandRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SendAvatarRealtimeCommandRequest(SendAvatarRealtimeCommandRequest source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.ImageUrl != null) {
            this.ImageUrl = new String(source.ImageUrl);
        }
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.SwitchOnReady != null) {
            this.SwitchOnReady = new String(source.SwitchOnReady);
        }
        if (source.SwitchVideos != null) {
            this.SwitchVideos = new String[source.SwitchVideos.length];
            for (int i = 0; i < source.SwitchVideos.length; i++) {
                this.SwitchVideos[i] = new String(source.SwitchVideos[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "ImageUrl", this.ImageUrl);
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "SwitchOnReady", this.SwitchOnReady);
        this.setParamArraySimple(map, prefix + "SwitchVideos.", this.SwitchVideos);

    }
}

