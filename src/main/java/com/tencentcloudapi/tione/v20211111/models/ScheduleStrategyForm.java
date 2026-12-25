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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ScheduleStrategyForm extends AbstractModel {

    /**
    * <p>默认优先级 0-9</p>
    */
    @SerializedName("DefaultPriority")
    @Expose
    private Long DefaultPriority;

    /**
    * <p>排队策略</p>
    */
    @SerializedName("QueuePolicy")
    @Expose
    private String QueuePolicy;

    /**
    * <p>是否禁用抢占</p>
    */
    @SerializedName("DisablePreempt")
    @Expose
    private Boolean DisablePreempt;

    /**
    * <p>可被抢占的任务类型</p>
    */
    @SerializedName("PreemptiveTaskTypes")
    @Expose
    private String [] PreemptiveTaskTypes;

    /**
     * Get <p>默认优先级 0-9</p> 
     * @return DefaultPriority <p>默认优先级 0-9</p>
     */
    public Long getDefaultPriority() {
        return this.DefaultPriority;
    }

    /**
     * Set <p>默认优先级 0-9</p>
     * @param DefaultPriority <p>默认优先级 0-9</p>
     */
    public void setDefaultPriority(Long DefaultPriority) {
        this.DefaultPriority = DefaultPriority;
    }

    /**
     * Get <p>排队策略</p> 
     * @return QueuePolicy <p>排队策略</p>
     */
    public String getQueuePolicy() {
        return this.QueuePolicy;
    }

    /**
     * Set <p>排队策略</p>
     * @param QueuePolicy <p>排队策略</p>
     */
    public void setQueuePolicy(String QueuePolicy) {
        this.QueuePolicy = QueuePolicy;
    }

    /**
     * Get <p>是否禁用抢占</p> 
     * @return DisablePreempt <p>是否禁用抢占</p>
     */
    public Boolean getDisablePreempt() {
        return this.DisablePreempt;
    }

    /**
     * Set <p>是否禁用抢占</p>
     * @param DisablePreempt <p>是否禁用抢占</p>
     */
    public void setDisablePreempt(Boolean DisablePreempt) {
        this.DisablePreempt = DisablePreempt;
    }

    /**
     * Get <p>可被抢占的任务类型</p> 
     * @return PreemptiveTaskTypes <p>可被抢占的任务类型</p>
     */
    public String [] getPreemptiveTaskTypes() {
        return this.PreemptiveTaskTypes;
    }

    /**
     * Set <p>可被抢占的任务类型</p>
     * @param PreemptiveTaskTypes <p>可被抢占的任务类型</p>
     */
    public void setPreemptiveTaskTypes(String [] PreemptiveTaskTypes) {
        this.PreemptiveTaskTypes = PreemptiveTaskTypes;
    }

    public ScheduleStrategyForm() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ScheduleStrategyForm(ScheduleStrategyForm source) {
        if (source.DefaultPriority != null) {
            this.DefaultPriority = new Long(source.DefaultPriority);
        }
        if (source.QueuePolicy != null) {
            this.QueuePolicy = new String(source.QueuePolicy);
        }
        if (source.DisablePreempt != null) {
            this.DisablePreempt = new Boolean(source.DisablePreempt);
        }
        if (source.PreemptiveTaskTypes != null) {
            this.PreemptiveTaskTypes = new String[source.PreemptiveTaskTypes.length];
            for (int i = 0; i < source.PreemptiveTaskTypes.length; i++) {
                this.PreemptiveTaskTypes[i] = new String(source.PreemptiveTaskTypes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DefaultPriority", this.DefaultPriority);
        this.setParamSimple(map, prefix + "QueuePolicy", this.QueuePolicy);
        this.setParamSimple(map, prefix + "DisablePreempt", this.DisablePreempt);
        this.setParamArraySimple(map, prefix + "PreemptiveTaskTypes.", this.PreemptiveTaskTypes);

    }
}

