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
package com.tencentcloudapi.oceanus.v20190422.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class JobRunningOrder extends AbstractModel {

    /**
    * <p>作业id</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>作业启动的实例序号</p>
    */
    @SerializedName("RunningOrderId")
    @Expose
    private Long RunningOrderId;

    /**
     * Get <p>作业id</p> 
     * @return JobId <p>作业id</p>
     */
    public String getJobId() {
        return this.JobId;
    }

    /**
     * Set <p>作业id</p>
     * @param JobId <p>作业id</p>
     */
    public void setJobId(String JobId) {
        this.JobId = JobId;
    }

    /**
     * Get <p>作业启动的实例序号</p> 
     * @return RunningOrderId <p>作业启动的实例序号</p>
     */
    public Long getRunningOrderId() {
        return this.RunningOrderId;
    }

    /**
     * Set <p>作业启动的实例序号</p>
     * @param RunningOrderId <p>作业启动的实例序号</p>
     */
    public void setRunningOrderId(Long RunningOrderId) {
        this.RunningOrderId = RunningOrderId;
    }

    public JobRunningOrder() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JobRunningOrder(JobRunningOrder source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.RunningOrderId != null) {
            this.RunningOrderId = new Long(source.RunningOrderId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobId", this.JobId);
        this.setParamSimple(map, prefix + "RunningOrderId", this.RunningOrderId);

    }
}

