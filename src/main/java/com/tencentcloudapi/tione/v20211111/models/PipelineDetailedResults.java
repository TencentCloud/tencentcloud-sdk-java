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

public class PipelineDetailedResults extends AbstractModel {

    /**
    * 分数
    */
    @SerializedName("Score")
    @Expose
    private Float Score;

    /**
    * 裁判模型打分详情
    */
    @SerializedName("PipelineItemResults")
    @Expose
    private PipelineItemResult [] PipelineItemResults;

    /**
     * Get 分数 
     * @return Score 分数
     */
    public Float getScore() {
        return this.Score;
    }

    /**
     * Set 分数
     * @param Score 分数
     */
    public void setScore(Float Score) {
        this.Score = Score;
    }

    /**
     * Get 裁判模型打分详情 
     * @return PipelineItemResults 裁判模型打分详情
     */
    public PipelineItemResult [] getPipelineItemResults() {
        return this.PipelineItemResults;
    }

    /**
     * Set 裁判模型打分详情
     * @param PipelineItemResults 裁判模型打分详情
     */
    public void setPipelineItemResults(PipelineItemResult [] PipelineItemResults) {
        this.PipelineItemResults = PipelineItemResults;
    }

    public PipelineDetailedResults() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PipelineDetailedResults(PipelineDetailedResults source) {
        if (source.Score != null) {
            this.Score = new Float(source.Score);
        }
        if (source.PipelineItemResults != null) {
            this.PipelineItemResults = new PipelineItemResult[source.PipelineItemResults.length];
            for (int i = 0; i < source.PipelineItemResults.length; i++) {
                this.PipelineItemResults[i] = new PipelineItemResult(source.PipelineItemResults[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Score", this.Score);
        this.setParamArrayObj(map, prefix + "PipelineItemResults.", this.PipelineItemResults);

    }
}

