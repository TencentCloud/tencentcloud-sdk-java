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
package com.tencentcloudapi.dlc.v20210125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateJobFromDefinitionRequest extends AbstractModel {

    /**
    * <p>作业定义 ID（由 CreateJobDefinition 返回）。必填。</p>
    */
    @SerializedName("JobDefinitionId")
    @Expose
    private String JobDefinitionId;

    /**
    * <p>任务渠道标签：非空则覆盖定义上的渠道，否则继承定义值。</p>
    */
    @SerializedName("JobSource")
    @Expose
    private String JobSource;

    /**
    * <p>任务子渠道标签：非空则覆盖定义上的子渠道，否则继承定义值。</p>
    */
    @SerializedName("SourceExtra")
    @Expose
    private String SourceExtra;

    /**
     * Get <p>作业定义 ID（由 CreateJobDefinition 返回）。必填。</p> 
     * @return JobDefinitionId <p>作业定义 ID（由 CreateJobDefinition 返回）。必填。</p>
     */
    public String getJobDefinitionId() {
        return this.JobDefinitionId;
    }

    /**
     * Set <p>作业定义 ID（由 CreateJobDefinition 返回）。必填。</p>
     * @param JobDefinitionId <p>作业定义 ID（由 CreateJobDefinition 返回）。必填。</p>
     */
    public void setJobDefinitionId(String JobDefinitionId) {
        this.JobDefinitionId = JobDefinitionId;
    }

    /**
     * Get <p>任务渠道标签：非空则覆盖定义上的渠道，否则继承定义值。</p> 
     * @return JobSource <p>任务渠道标签：非空则覆盖定义上的渠道，否则继承定义值。</p>
     */
    public String getJobSource() {
        return this.JobSource;
    }

    /**
     * Set <p>任务渠道标签：非空则覆盖定义上的渠道，否则继承定义值。</p>
     * @param JobSource <p>任务渠道标签：非空则覆盖定义上的渠道，否则继承定义值。</p>
     */
    public void setJobSource(String JobSource) {
        this.JobSource = JobSource;
    }

    /**
     * Get <p>任务子渠道标签：非空则覆盖定义上的子渠道，否则继承定义值。</p> 
     * @return SourceExtra <p>任务子渠道标签：非空则覆盖定义上的子渠道，否则继承定义值。</p>
     */
    public String getSourceExtra() {
        return this.SourceExtra;
    }

    /**
     * Set <p>任务子渠道标签：非空则覆盖定义上的子渠道，否则继承定义值。</p>
     * @param SourceExtra <p>任务子渠道标签：非空则覆盖定义上的子渠道，否则继承定义值。</p>
     */
    public void setSourceExtra(String SourceExtra) {
        this.SourceExtra = SourceExtra;
    }

    public CreateJobFromDefinitionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateJobFromDefinitionRequest(CreateJobFromDefinitionRequest source) {
        if (source.JobDefinitionId != null) {
            this.JobDefinitionId = new String(source.JobDefinitionId);
        }
        if (source.JobSource != null) {
            this.JobSource = new String(source.JobSource);
        }
        if (source.SourceExtra != null) {
            this.SourceExtra = new String(source.SourceExtra);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobDefinitionId", this.JobDefinitionId);
        this.setParamSimple(map, prefix + "JobSource", this.JobSource);
        this.setParamSimple(map, prefix + "SourceExtra", this.SourceExtra);

    }
}

