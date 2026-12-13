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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogServiceInfo extends AbstractModel {

    /**
    * <p>log名</p>
    */
    @SerializedName("LogsetName")
    @Expose
    private String LogsetName;

    /**
    * <p>log-id</p>
    */
    @SerializedName("LogsetId")
    @Expose
    private String LogsetId;

    /**
    * <p>topic名</p>
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
    * <p>topic-id</p>
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * <p>cls日志所属地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>topic保存时长 默认7天</p>
    */
    @SerializedName("Period")
    @Expose
    private Long Period;

    /**
     * Get <p>log名</p> 
     * @return LogsetName <p>log名</p>
     */
    public String getLogsetName() {
        return this.LogsetName;
    }

    /**
     * Set <p>log名</p>
     * @param LogsetName <p>log名</p>
     */
    public void setLogsetName(String LogsetName) {
        this.LogsetName = LogsetName;
    }

    /**
     * Get <p>log-id</p> 
     * @return LogsetId <p>log-id</p>
     */
    public String getLogsetId() {
        return this.LogsetId;
    }

    /**
     * Set <p>log-id</p>
     * @param LogsetId <p>log-id</p>
     */
    public void setLogsetId(String LogsetId) {
        this.LogsetId = LogsetId;
    }

    /**
     * Get <p>topic名</p> 
     * @return TopicName <p>topic名</p>
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set <p>topic名</p>
     * @param TopicName <p>topic名</p>
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    /**
     * Get <p>topic-id</p> 
     * @return TopicId <p>topic-id</p>
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set <p>topic-id</p>
     * @param TopicId <p>topic-id</p>
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get <p>cls日志所属地域</p> 
     * @return Region <p>cls日志所属地域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>cls日志所属地域</p>
     * @param Region <p>cls日志所属地域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>topic保存时长 默认7天</p> 
     * @return Period <p>topic保存时长 默认7天</p>
     */
    public Long getPeriod() {
        return this.Period;
    }

    /**
     * Set <p>topic保存时长 默认7天</p>
     * @param Period <p>topic保存时长 默认7天</p>
     */
    public void setPeriod(Long Period) {
        this.Period = Period;
    }

    public LogServiceInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogServiceInfo(LogServiceInfo source) {
        if (source.LogsetName != null) {
            this.LogsetName = new String(source.LogsetName);
        }
        if (source.LogsetId != null) {
            this.LogsetId = new String(source.LogsetId);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Period != null) {
            this.Period = new Long(source.Period);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LogsetName", this.LogsetName);
        this.setParamSimple(map, prefix + "LogsetId", this.LogsetId);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Period", this.Period);

    }
}

