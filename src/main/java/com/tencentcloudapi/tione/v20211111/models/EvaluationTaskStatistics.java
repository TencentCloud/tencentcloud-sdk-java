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

public class EvaluationTaskStatistics extends AbstractModel {

    /**
    * 权限范围内的逻辑任务总数
    */
    @SerializedName("TotalTaskCount")
    @Expose
    private Long TotalTaskCount;

    /**
    * latest execution 状态为 COMPLETED 的逻辑任务数
    */
    @SerializedName("CompletedTaskCount")
    @Expose
    private Long CompletedTaskCount;

    /**
    * latest execution 状态为 EVALUATING 的逻辑任务数
    */
    @SerializedName("EvaluatingTaskCount")
    @Expose
    private Long EvaluatingTaskCount;

    /**
    * latest execution 由评测模板创建的逻辑任务数
    */
    @SerializedName("TemplateTaskCount")
    @Expose
    private Long TemplateTaskCount;

    /**
     * Get 权限范围内的逻辑任务总数 
     * @return TotalTaskCount 权限范围内的逻辑任务总数
     */
    public Long getTotalTaskCount() {
        return this.TotalTaskCount;
    }

    /**
     * Set 权限范围内的逻辑任务总数
     * @param TotalTaskCount 权限范围内的逻辑任务总数
     */
    public void setTotalTaskCount(Long TotalTaskCount) {
        this.TotalTaskCount = TotalTaskCount;
    }

    /**
     * Get latest execution 状态为 COMPLETED 的逻辑任务数 
     * @return CompletedTaskCount latest execution 状态为 COMPLETED 的逻辑任务数
     */
    public Long getCompletedTaskCount() {
        return this.CompletedTaskCount;
    }

    /**
     * Set latest execution 状态为 COMPLETED 的逻辑任务数
     * @param CompletedTaskCount latest execution 状态为 COMPLETED 的逻辑任务数
     */
    public void setCompletedTaskCount(Long CompletedTaskCount) {
        this.CompletedTaskCount = CompletedTaskCount;
    }

    /**
     * Get latest execution 状态为 EVALUATING 的逻辑任务数 
     * @return EvaluatingTaskCount latest execution 状态为 EVALUATING 的逻辑任务数
     */
    public Long getEvaluatingTaskCount() {
        return this.EvaluatingTaskCount;
    }

    /**
     * Set latest execution 状态为 EVALUATING 的逻辑任务数
     * @param EvaluatingTaskCount latest execution 状态为 EVALUATING 的逻辑任务数
     */
    public void setEvaluatingTaskCount(Long EvaluatingTaskCount) {
        this.EvaluatingTaskCount = EvaluatingTaskCount;
    }

    /**
     * Get latest execution 由评测模板创建的逻辑任务数 
     * @return TemplateTaskCount latest execution 由评测模板创建的逻辑任务数
     */
    public Long getTemplateTaskCount() {
        return this.TemplateTaskCount;
    }

    /**
     * Set latest execution 由评测模板创建的逻辑任务数
     * @param TemplateTaskCount latest execution 由评测模板创建的逻辑任务数
     */
    public void setTemplateTaskCount(Long TemplateTaskCount) {
        this.TemplateTaskCount = TemplateTaskCount;
    }

    public EvaluationTaskStatistics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationTaskStatistics(EvaluationTaskStatistics source) {
        if (source.TotalTaskCount != null) {
            this.TotalTaskCount = new Long(source.TotalTaskCount);
        }
        if (source.CompletedTaskCount != null) {
            this.CompletedTaskCount = new Long(source.CompletedTaskCount);
        }
        if (source.EvaluatingTaskCount != null) {
            this.EvaluatingTaskCount = new Long(source.EvaluatingTaskCount);
        }
        if (source.TemplateTaskCount != null) {
            this.TemplateTaskCount = new Long(source.TemplateTaskCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalTaskCount", this.TotalTaskCount);
        this.setParamSimple(map, prefix + "CompletedTaskCount", this.CompletedTaskCount);
        this.setParamSimple(map, prefix + "EvaluatingTaskCount", this.EvaluatingTaskCount);
        this.setParamSimple(map, prefix + "TemplateTaskCount", this.TemplateTaskCount);

    }
}

