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

public class DescribeRecordPlaybackUrlRequest extends AbstractModel {

    /**
    * <p>设备通道ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>回放开始时间，UTC秒数，例如：1662114146，开始和结束时间段最长为一天，且不能跨天</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>回放结束时间，UTC秒数，例如：1662114246，开始和结束时间段最长为一天，且不能跨天</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>是否获取内网地址</p>
    */
    @SerializedName("IsInternal")
    @Expose
    private Boolean IsInternal;

    /**
    * <p>云录像回放时，是否需要开启时间戳矫正，主要解决时间戳反转、回退等问题导致无法播放</p>
    */
    @SerializedName("CorrectTimestamp")
    @Expose
    private Boolean CorrectTimestamp;

    /**
    * <p>播放倍速，仅对 flv 地址生效。可选值：0.25、0.5、1、2、4、8。不带默认是 1 倍速</p><p>默认值：1</p>
    */
    @SerializedName("Scale")
    @Expose
    private Float Scale;

    /**
     * Get <p>设备通道ID</p> 
     * @return ChannelId <p>设备通道ID</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>设备通道ID</p>
     * @param ChannelId <p>设备通道ID</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>回放开始时间，UTC秒数，例如：1662114146，开始和结束时间段最长为一天，且不能跨天</p> 
     * @return StartTime <p>回放开始时间，UTC秒数，例如：1662114146，开始和结束时间段最长为一天，且不能跨天</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>回放开始时间，UTC秒数，例如：1662114146，开始和结束时间段最长为一天，且不能跨天</p>
     * @param StartTime <p>回放开始时间，UTC秒数，例如：1662114146，开始和结束时间段最长为一天，且不能跨天</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>回放结束时间，UTC秒数，例如：1662114246，开始和结束时间段最长为一天，且不能跨天</p> 
     * @return EndTime <p>回放结束时间，UTC秒数，例如：1662114246，开始和结束时间段最长为一天，且不能跨天</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>回放结束时间，UTC秒数，例如：1662114246，开始和结束时间段最长为一天，且不能跨天</p>
     * @param EndTime <p>回放结束时间，UTC秒数，例如：1662114246，开始和结束时间段最长为一天，且不能跨天</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>是否获取内网地址</p> 
     * @return IsInternal <p>是否获取内网地址</p>
     */
    public Boolean getIsInternal() {
        return this.IsInternal;
    }

    /**
     * Set <p>是否获取内网地址</p>
     * @param IsInternal <p>是否获取内网地址</p>
     */
    public void setIsInternal(Boolean IsInternal) {
        this.IsInternal = IsInternal;
    }

    /**
     * Get <p>云录像回放时，是否需要开启时间戳矫正，主要解决时间戳反转、回退等问题导致无法播放</p> 
     * @return CorrectTimestamp <p>云录像回放时，是否需要开启时间戳矫正，主要解决时间戳反转、回退等问题导致无法播放</p>
     */
    public Boolean getCorrectTimestamp() {
        return this.CorrectTimestamp;
    }

    /**
     * Set <p>云录像回放时，是否需要开启时间戳矫正，主要解决时间戳反转、回退等问题导致无法播放</p>
     * @param CorrectTimestamp <p>云录像回放时，是否需要开启时间戳矫正，主要解决时间戳反转、回退等问题导致无法播放</p>
     */
    public void setCorrectTimestamp(Boolean CorrectTimestamp) {
        this.CorrectTimestamp = CorrectTimestamp;
    }

    /**
     * Get <p>播放倍速，仅对 flv 地址生效。可选值：0.25、0.5、1、2、4、8。不带默认是 1 倍速</p><p>默认值：1</p> 
     * @return Scale <p>播放倍速，仅对 flv 地址生效。可选值：0.25、0.5、1、2、4、8。不带默认是 1 倍速</p><p>默认值：1</p>
     */
    public Float getScale() {
        return this.Scale;
    }

    /**
     * Set <p>播放倍速，仅对 flv 地址生效。可选值：0.25、0.5、1、2、4、8。不带默认是 1 倍速</p><p>默认值：1</p>
     * @param Scale <p>播放倍速，仅对 flv 地址生效。可选值：0.25、0.5、1、2、4、8。不带默认是 1 倍速</p><p>默认值：1</p>
     */
    public void setScale(Float Scale) {
        this.Scale = Scale;
    }

    public DescribeRecordPlaybackUrlRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRecordPlaybackUrlRequest(DescribeRecordPlaybackUrlRequest source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.IsInternal != null) {
            this.IsInternal = new Boolean(source.IsInternal);
        }
        if (source.CorrectTimestamp != null) {
            this.CorrectTimestamp = new Boolean(source.CorrectTimestamp);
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
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "IsInternal", this.IsInternal);
        this.setParamSimple(map, prefix + "CorrectTimestamp", this.CorrectTimestamp);
        this.setParamSimple(map, prefix + "Scale", this.Scale);

    }
}

