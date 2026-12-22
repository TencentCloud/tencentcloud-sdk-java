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
package com.tencentcloudapi.ckafka.v20190819.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateSystemMaintenanceTimeRequest extends AbstractModel {

    /**
    * <p>ckafka集群实例Id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>持续维护时长，1-24小时</p>
    */
    @SerializedName("Duration")
    @Expose
    private Long Duration;

    /**
    * <p>维护时长，第一位表示周一，0表示不维护，1表示维护</p>
    */
    @SerializedName("Week")
    @Expose
    private Long [] Week;

    /**
    * <p>每天维护窗口打开时间</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
     * Get <p>ckafka集群实例Id</p> 
     * @return InstanceId <p>ckafka集群实例Id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>ckafka集群实例Id</p>
     * @param InstanceId <p>ckafka集群实例Id</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>持续维护时长，1-24小时</p> 
     * @return Duration <p>持续维护时长，1-24小时</p>
     */
    public Long getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>持续维护时长，1-24小时</p>
     * @param Duration <p>持续维护时长，1-24小时</p>
     */
    public void setDuration(Long Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>维护时长，第一位表示周一，0表示不维护，1表示维护</p> 
     * @return Week <p>维护时长，第一位表示周一，0表示不维护，1表示维护</p>
     */
    public Long [] getWeek() {
        return this.Week;
    }

    /**
     * Set <p>维护时长，第一位表示周一，0表示不维护，1表示维护</p>
     * @param Week <p>维护时长，第一位表示周一，0表示不维护，1表示维护</p>
     */
    public void setWeek(Long [] Week) {
        this.Week = Week;
    }

    /**
     * Get <p>每天维护窗口打开时间</p> 
     * @return StartTime <p>每天维护窗口打开时间</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>每天维护窗口打开时间</p>
     * @param StartTime <p>每天维护窗口打开时间</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    public CreateSystemMaintenanceTimeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateSystemMaintenanceTimeRequest(CreateSystemMaintenanceTimeRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Duration != null) {
            this.Duration = new Long(source.Duration);
        }
        if (source.Week != null) {
            this.Week = new Long[source.Week.length];
            for (int i = 0; i < source.Week.length; i++) {
                this.Week[i] = new Long(source.Week[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamArraySimple(map, prefix + "Week.", this.Week);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);

    }
}

