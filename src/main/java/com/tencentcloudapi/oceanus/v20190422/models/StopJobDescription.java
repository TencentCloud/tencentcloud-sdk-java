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

public class StopJobDescription extends AbstractModel {

    /**
    * <p>作业Id</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>停止类型，1 停止 2 暂停</p>
    */
    @SerializedName("StopType")
    @Expose
    private Long StopType;

    /**
    * <p>实例id</p>
    */
    @SerializedName("JobInstanceSerialId")
    @Expose
    private String JobInstanceSerialId;

    /**
     * Get <p>作业Id</p> 
     * @return JobId <p>作业Id</p>
     */
    public String getJobId() {
        return this.JobId;
    }

    /**
     * Set <p>作业Id</p>
     * @param JobId <p>作业Id</p>
     */
    public void setJobId(String JobId) {
        this.JobId = JobId;
    }

    /**
     * Get <p>停止类型，1 停止 2 暂停</p> 
     * @return StopType <p>停止类型，1 停止 2 暂停</p>
     */
    public Long getStopType() {
        return this.StopType;
    }

    /**
     * Set <p>停止类型，1 停止 2 暂停</p>
     * @param StopType <p>停止类型，1 停止 2 暂停</p>
     */
    public void setStopType(Long StopType) {
        this.StopType = StopType;
    }

    /**
     * Get <p>实例id</p> 
     * @return JobInstanceSerialId <p>实例id</p>
     */
    public String getJobInstanceSerialId() {
        return this.JobInstanceSerialId;
    }

    /**
     * Set <p>实例id</p>
     * @param JobInstanceSerialId <p>实例id</p>
     */
    public void setJobInstanceSerialId(String JobInstanceSerialId) {
        this.JobInstanceSerialId = JobInstanceSerialId;
    }

    public StopJobDescription() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StopJobDescription(StopJobDescription source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.StopType != null) {
            this.StopType = new Long(source.StopType);
        }
        if (source.JobInstanceSerialId != null) {
            this.JobInstanceSerialId = new String(source.JobInstanceSerialId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobId", this.JobId);
        this.setParamSimple(map, prefix + "StopType", this.StopType);
        this.setParamSimple(map, prefix + "JobInstanceSerialId", this.JobInstanceSerialId);

    }
}

