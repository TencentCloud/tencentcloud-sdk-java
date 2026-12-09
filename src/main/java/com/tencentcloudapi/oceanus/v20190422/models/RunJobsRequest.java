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

public class RunJobsRequest extends AbstractModel {

    /**
    * <p>批量启动作业的描述信息</p>
    */
    @SerializedName("RunJobDescriptions")
    @Expose
    private RunJobDescription [] RunJobDescriptions;

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
     * Get <p>批量启动作业的描述信息</p> 
     * @return RunJobDescriptions <p>批量启动作业的描述信息</p>
     */
    public RunJobDescription [] getRunJobDescriptions() {
        return this.RunJobDescriptions;
    }

    /**
     * Set <p>批量启动作业的描述信息</p>
     * @param RunJobDescriptions <p>批量启动作业的描述信息</p>
     */
    public void setRunJobDescriptions(RunJobDescription [] RunJobDescriptions) {
        this.RunJobDescriptions = RunJobDescriptions;
    }

    /**
     * Get <p>工作空间 SerialId</p> 
     * @return WorkSpaceId <p>工作空间 SerialId</p>
     */
    public String getWorkSpaceId() {
        return this.WorkSpaceId;
    }

    /**
     * Set <p>工作空间 SerialId</p>
     * @param WorkSpaceId <p>工作空间 SerialId</p>
     */
    public void setWorkSpaceId(String WorkSpaceId) {
        this.WorkSpaceId = WorkSpaceId;
    }

    public RunJobsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RunJobsRequest(RunJobsRequest source) {
        if (source.RunJobDescriptions != null) {
            this.RunJobDescriptions = new RunJobDescription[source.RunJobDescriptions.length];
            for (int i = 0; i < source.RunJobDescriptions.length; i++) {
                this.RunJobDescriptions[i] = new RunJobDescription(source.RunJobDescriptions[i]);
            }
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "RunJobDescriptions.", this.RunJobDescriptions);
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);

    }
}

