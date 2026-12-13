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
package com.tencentcloudapi.cloudhsm.v20191112.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyAlarmEventRequest extends AbstractModel {

    /**
    * <p>告警事件，支持CPU、MEM、TCP，ClusterSync</p>
    */
    @SerializedName("Event")
    @Expose
    private String Event;

    /**
    * <p>告警阈值</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>告警状态，0表示停用，1表示启动</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>告警开始时间，只有在这个时间后才会发送告警，当跟EndTime同时为空时表示全天告警</p>
    */
    @SerializedName("BeginTime")
    @Expose
    private String BeginTime;

    /**
    * <p>告警结束时间，只有在这个时间前才会发送告警，当跟BeginTime同时为空时表示全天告警</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
     * Get <p>告警事件，支持CPU、MEM、TCP，ClusterSync</p> 
     * @return Event <p>告警事件，支持CPU、MEM、TCP，ClusterSync</p>
     */
    public String getEvent() {
        return this.Event;
    }

    /**
     * Set <p>告警事件，支持CPU、MEM、TCP，ClusterSync</p>
     * @param Event <p>告警事件，支持CPU、MEM、TCP，ClusterSync</p>
     */
    public void setEvent(String Event) {
        this.Event = Event;
    }

    /**
     * Get <p>告警阈值</p> 
     * @return Limit <p>告警阈值</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>告警阈值</p>
     * @param Limit <p>告警阈值</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>告警状态，0表示停用，1表示启动</p> 
     * @return Status <p>告警状态，0表示停用，1表示启动</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>告警状态，0表示停用，1表示启动</p>
     * @param Status <p>告警状态，0表示停用，1表示启动</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>告警开始时间，只有在这个时间后才会发送告警，当跟EndTime同时为空时表示全天告警</p> 
     * @return BeginTime <p>告警开始时间，只有在这个时间后才会发送告警，当跟EndTime同时为空时表示全天告警</p>
     */
    public String getBeginTime() {
        return this.BeginTime;
    }

    /**
     * Set <p>告警开始时间，只有在这个时间后才会发送告警，当跟EndTime同时为空时表示全天告警</p>
     * @param BeginTime <p>告警开始时间，只有在这个时间后才会发送告警，当跟EndTime同时为空时表示全天告警</p>
     */
    public void setBeginTime(String BeginTime) {
        this.BeginTime = BeginTime;
    }

    /**
     * Get <p>告警结束时间，只有在这个时间前才会发送告警，当跟BeginTime同时为空时表示全天告警</p> 
     * @return EndTime <p>告警结束时间，只有在这个时间前才会发送告警，当跟BeginTime同时为空时表示全天告警</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>告警结束时间，只有在这个时间前才会发送告警，当跟BeginTime同时为空时表示全天告警</p>
     * @param EndTime <p>告警结束时间，只有在这个时间前才会发送告警，当跟BeginTime同时为空时表示全天告警</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    public ModifyAlarmEventRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAlarmEventRequest(ModifyAlarmEventRequest source) {
        if (source.Event != null) {
            this.Event = new String(source.Event);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.BeginTime != null) {
            this.BeginTime = new String(source.BeginTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Event", this.Event);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "BeginTime", this.BeginTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);

    }
}

