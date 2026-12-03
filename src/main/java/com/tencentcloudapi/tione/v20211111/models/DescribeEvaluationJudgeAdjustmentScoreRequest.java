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

public class DescribeEvaluationJudgeAdjustmentScoreRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 调试评测指标配置
    */
    @SerializedName("UserMetrics")
    @Expose
    private EvaluationMetricConfig UserMetrics;

    /**
    * 调试打分数据+推理结果组合的列表
    */
    @SerializedName("ScoringInputs")
    @Expose
    private ScoringInput [] ScoringInputs;

    /**
    * 数据集详情
    */
    @SerializedName("Dataset")
    @Expose
    private SimpleCFSConfig Dataset;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 调试评测指标配置 
     * @return UserMetrics 调试评测指标配置
     */
    public EvaluationMetricConfig getUserMetrics() {
        return this.UserMetrics;
    }

    /**
     * Set 调试评测指标配置
     * @param UserMetrics 调试评测指标配置
     */
    public void setUserMetrics(EvaluationMetricConfig UserMetrics) {
        this.UserMetrics = UserMetrics;
    }

    /**
     * Get 调试打分数据+推理结果组合的列表 
     * @return ScoringInputs 调试打分数据+推理结果组合的列表
     */
    public ScoringInput [] getScoringInputs() {
        return this.ScoringInputs;
    }

    /**
     * Set 调试打分数据+推理结果组合的列表
     * @param ScoringInputs 调试打分数据+推理结果组合的列表
     */
    public void setScoringInputs(ScoringInput [] ScoringInputs) {
        this.ScoringInputs = ScoringInputs;
    }

    /**
     * Get 数据集详情 
     * @return Dataset 数据集详情
     */
    public SimpleCFSConfig getDataset() {
        return this.Dataset;
    }

    /**
     * Set 数据集详情
     * @param Dataset 数据集详情
     */
    public void setDataset(SimpleCFSConfig Dataset) {
        this.Dataset = Dataset;
    }

    public DescribeEvaluationJudgeAdjustmentScoreRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationJudgeAdjustmentScoreRequest(DescribeEvaluationJudgeAdjustmentScoreRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.UserMetrics != null) {
            this.UserMetrics = new EvaluationMetricConfig(source.UserMetrics);
        }
        if (source.ScoringInputs != null) {
            this.ScoringInputs = new ScoringInput[source.ScoringInputs.length];
            for (int i = 0; i < source.ScoringInputs.length; i++) {
                this.ScoringInputs[i] = new ScoringInput(source.ScoringInputs[i]);
            }
        }
        if (source.Dataset != null) {
            this.Dataset = new SimpleCFSConfig(source.Dataset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamObj(map, prefix + "UserMetrics.", this.UserMetrics);
        this.setParamArrayObj(map, prefix + "ScoringInputs.", this.ScoringInputs);
        this.setParamObj(map, prefix + "Dataset.", this.Dataset);

    }
}

