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

public class ModelProgress extends AbstractModel {

    /**
    * 模型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Model")
    @Expose
    private EvalModel Model;

    /**
    * 已标注数量
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ScoredCount")
    @Expose
    private Long ScoredCount;

    /**
    * 总数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * 人工标注得分
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Score")
    @Expose
    private Float Score;

    /**
     * Get 模型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Model 模型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalModel getModel() {
        return this.Model;
    }

    /**
     * Set 模型
注意：此字段可能返回 null，表示取不到有效值。
     * @param Model 模型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModel(EvalModel Model) {
        this.Model = Model;
    }

    /**
     * Get 已标注数量
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ScoredCount 已标注数量
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getScoredCount() {
        return this.ScoredCount;
    }

    /**
     * Set 已标注数量
注意：此字段可能返回 null，表示取不到有效值。
     * @param ScoredCount 已标注数量
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScoredCount(Long ScoredCount) {
        this.ScoredCount = ScoredCount;
    }

    /**
     * Get 总数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TotalCount 总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 总数
注意：此字段可能返回 null，表示取不到有效值。
     * @param TotalCount 总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 人工标注得分
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Score 人工标注得分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getScore() {
        return this.Score;
    }

    /**
     * Set 人工标注得分
注意：此字段可能返回 null，表示取不到有效值。
     * @param Score 人工标注得分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScore(Float Score) {
        this.Score = Score;
    }

    public ModelProgress() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelProgress(ModelProgress source) {
        if (source.Model != null) {
            this.Model = new EvalModel(source.Model);
        }
        if (source.ScoredCount != null) {
            this.ScoredCount = new Long(source.ScoredCount);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.Score != null) {
            this.Score = new Float(source.Score);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamSimple(map, prefix + "ScoredCount", this.ScoredCount);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "Score", this.Score);

    }
}

