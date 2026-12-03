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
package com.tencentcloudapi.iss.v20230517.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ControlCloudRecordRequest extends AbstractModel {

    /**
    * <p>通道 ID。</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>录像会话 ID，取自 Flv 回放地址中的 session 查询参数。</p><p>参数格式：https://domain/playback/{ChannelId}/record.flv?starttime=1727164597&amp;endtime=1727164770&amp;session={SessionId}&amp;token=<strong>****</strong></p>
    */
    @SerializedName("Session")
    @Expose
    private String Session;

    /**
    * <p>录像控制操作。取值：play（播放）、pause（暂停）、stop（关闭）。</p>
    */
    @SerializedName("ControlAction")
    @Expose
    private String ControlAction;

    /**
    * <p>跳转位置，单位为秒，表示相对录像开始时间的偏移量。取值范围：≥ 0；0 表示从录像开始时间播放。仅当 ControlAction 为 play 时生效，且不可与 Scale 同时传入。</p>
    */
    @SerializedName("Position")
    @Expose
    private Long Position;

    /**
    * <p>播放倍速。可选值：0.25、0.5、1、2、4、8。仅当 ControlAction 为 play 时生效，且不可与 Position 同时传入。</p>
    */
    @SerializedName("Scale")
    @Expose
    private Float Scale;

    /**
     * Get <p>通道 ID。</p> 
     * @return ChannelId <p>通道 ID。</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道 ID。</p>
     * @param ChannelId <p>通道 ID。</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>录像会话 ID，取自 Flv 回放地址中的 session 查询参数。</p><p>参数格式：https://domain/playback/{ChannelId}/record.flv?starttime=1727164597&amp;endtime=1727164770&amp;session={SessionId}&amp;token=<strong>****</strong></p> 
     * @return Session <p>录像会话 ID，取自 Flv 回放地址中的 session 查询参数。</p><p>参数格式：https://domain/playback/{ChannelId}/record.flv?starttime=1727164597&amp;endtime=1727164770&amp;session={SessionId}&amp;token=<strong>****</strong></p>
     */
    public String getSession() {
        return this.Session;
    }

    /**
     * Set <p>录像会话 ID，取自 Flv 回放地址中的 session 查询参数。</p><p>参数格式：https://domain/playback/{ChannelId}/record.flv?starttime=1727164597&amp;endtime=1727164770&amp;session={SessionId}&amp;token=<strong>****</strong></p>
     * @param Session <p>录像会话 ID，取自 Flv 回放地址中的 session 查询参数。</p><p>参数格式：https://domain/playback/{ChannelId}/record.flv?starttime=1727164597&amp;endtime=1727164770&amp;session={SessionId}&amp;token=<strong>****</strong></p>
     */
    public void setSession(String Session) {
        this.Session = Session;
    }

    /**
     * Get <p>录像控制操作。取值：play（播放）、pause（暂停）、stop（关闭）。</p> 
     * @return ControlAction <p>录像控制操作。取值：play（播放）、pause（暂停）、stop（关闭）。</p>
     */
    public String getControlAction() {
        return this.ControlAction;
    }

    /**
     * Set <p>录像控制操作。取值：play（播放）、pause（暂停）、stop（关闭）。</p>
     * @param ControlAction <p>录像控制操作。取值：play（播放）、pause（暂停）、stop（关闭）。</p>
     */
    public void setControlAction(String ControlAction) {
        this.ControlAction = ControlAction;
    }

    /**
     * Get <p>跳转位置，单位为秒，表示相对录像开始时间的偏移量。取值范围：≥ 0；0 表示从录像开始时间播放。仅当 ControlAction 为 play 时生效，且不可与 Scale 同时传入。</p> 
     * @return Position <p>跳转位置，单位为秒，表示相对录像开始时间的偏移量。取值范围：≥ 0；0 表示从录像开始时间播放。仅当 ControlAction 为 play 时生效，且不可与 Scale 同时传入。</p>
     */
    public Long getPosition() {
        return this.Position;
    }

    /**
     * Set <p>跳转位置，单位为秒，表示相对录像开始时间的偏移量。取值范围：≥ 0；0 表示从录像开始时间播放。仅当 ControlAction 为 play 时生效，且不可与 Scale 同时传入。</p>
     * @param Position <p>跳转位置，单位为秒，表示相对录像开始时间的偏移量。取值范围：≥ 0；0 表示从录像开始时间播放。仅当 ControlAction 为 play 时生效，且不可与 Scale 同时传入。</p>
     */
    public void setPosition(Long Position) {
        this.Position = Position;
    }

    /**
     * Get <p>播放倍速。可选值：0.25、0.5、1、2、4、8。仅当 ControlAction 为 play 时生效，且不可与 Position 同时传入。</p> 
     * @return Scale <p>播放倍速。可选值：0.25、0.5、1、2、4、8。仅当 ControlAction 为 play 时生效，且不可与 Position 同时传入。</p>
     */
    public Float getScale() {
        return this.Scale;
    }

    /**
     * Set <p>播放倍速。可选值：0.25、0.5、1、2、4、8。仅当 ControlAction 为 play 时生效，且不可与 Position 同时传入。</p>
     * @param Scale <p>播放倍速。可选值：0.25、0.5、1、2、4、8。仅当 ControlAction 为 play 时生效，且不可与 Position 同时传入。</p>
     */
    public void setScale(Float Scale) {
        this.Scale = Scale;
    }

    public ControlCloudRecordRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ControlCloudRecordRequest(ControlCloudRecordRequest source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.Session != null) {
            this.Session = new String(source.Session);
        }
        if (source.ControlAction != null) {
            this.ControlAction = new String(source.ControlAction);
        }
        if (source.Position != null) {
            this.Position = new Long(source.Position);
        }
        if (source.Scale != null) {
            this.Scale = new Float(source.Scale);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "Session", this.Session);
        this.setParamSimple(map, prefix + "ControlAction", this.ControlAction);
        this.setParamSimple(map, prefix + "Position", this.Position);
        this.setParamSimple(map, prefix + "Scale", this.Scale);

    }
}

