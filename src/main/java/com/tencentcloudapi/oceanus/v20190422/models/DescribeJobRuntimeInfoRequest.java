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

public class DescribeJobRuntimeInfoRequest extends AbstractModel {

    /**
    * <p>作业ID</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
    * <p>作业运行信息 key</p>
    */
    @SerializedName("IncludeInfo")
    @Expose
    private String [] IncludeInfo;

    /**
    * <p>实例id</p>
    */
    @SerializedName("JobInstanceSerialId")
    @Expose
    private String JobInstanceSerialId;

    /**
     * Get <p>作业ID</p> 
     * @return JobId <p>作业ID</p>
     */
    public String getJobId() {
        return this.JobId;
    }

    /**
     * Set <p>作业ID</p>
     * @param JobId <p>作业ID</p>
     */
    public void setJobId(String JobId) {
        this.JobId = JobId;
    }

    /**
     * Get <p>工作空间ID</p> 
     * @return WorkSpaceId <p>工作空间ID</p>
     */
    public String getWorkSpaceId() {
        return this.WorkSpaceId;
    }

    /**
     * Set <p>工作空间ID</p>
     * @param WorkSpaceId <p>工作空间ID</p>
     */
    public void setWorkSpaceId(String WorkSpaceId) {
        this.WorkSpaceId = WorkSpaceId;
    }

    /**
     * Get <p>作业运行信息 key</p> 
     * @return IncludeInfo <p>作业运行信息 key</p>
     */
    public String [] getIncludeInfo() {
        return this.IncludeInfo;
    }

    /**
     * Set <p>作业运行信息 key</p>
     * @param IncludeInfo <p>作业运行信息 key</p>
     */
    public void setIncludeInfo(String [] IncludeInfo) {
        this.IncludeInfo = IncludeInfo;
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

    public DescribeJobRuntimeInfoRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeJobRuntimeInfoRequest(DescribeJobRuntimeInfoRequest source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
        if (source.IncludeInfo != null) {
            this.IncludeInfo = new String[source.IncludeInfo.length];
            for (int i = 0; i < source.IncludeInfo.length; i++) {
                this.IncludeInfo[i] = new String(source.IncludeInfo[i]);
            }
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
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);
        this.setParamArraySimple(map, prefix + "IncludeInfo.", this.IncludeInfo);
        this.setParamSimple(map, prefix + "JobInstanceSerialId", this.JobInstanceSerialId);

    }
}

