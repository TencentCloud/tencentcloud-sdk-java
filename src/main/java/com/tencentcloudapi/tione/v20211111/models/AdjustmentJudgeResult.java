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

public class AdjustmentJudgeResult extends AbstractModel {

    /**
    * 当前数据集某一条数据打分状态
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 打分各节点详情
    */
    @SerializedName("PipelineDetailedResults")
    @Expose
    private PipelineDetailedResults PipelineDetailedResults;

    /**
    * 打分失败的具体原因
    */
    @SerializedName("Error")
    @Expose
    private String Error;

    /**
     * Get 当前数据集某一条数据打分状态 
     * @return Status 当前数据集某一条数据打分状态
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 当前数据集某一条数据打分状态
     * @param Status 当前数据集某一条数据打分状态
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 打分各节点详情 
     * @return PipelineDetailedResults 打分各节点详情
     */
    public PipelineDetailedResults getPipelineDetailedResults() {
        return this.PipelineDetailedResults;
    }

    /**
     * Set 打分各节点详情
     * @param PipelineDetailedResults 打分各节点详情
     */
    public void setPipelineDetailedResults(PipelineDetailedResults PipelineDetailedResults) {
        this.PipelineDetailedResults = PipelineDetailedResults;
    }

    /**
     * Get 打分失败的具体原因 
     * @return Error 打分失败的具体原因
     */
    public String getError() {
        return this.Error;
    }

    /**
     * Set 打分失败的具体原因
     * @param Error 打分失败的具体原因
     */
    public void setError(String Error) {
        this.Error = Error;
    }

    public AdjustmentJudgeResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AdjustmentJudgeResult(AdjustmentJudgeResult source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.PipelineDetailedResults != null) {
            this.PipelineDetailedResults = new PipelineDetailedResults(source.PipelineDetailedResults);
        }
        if (source.Error != null) {
            this.Error = new String(source.Error);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamObj(map, prefix + "PipelineDetailedResults.", this.PipelineDetailedResults);
        this.setParamSimple(map, prefix + "Error", this.Error);

    }
}

