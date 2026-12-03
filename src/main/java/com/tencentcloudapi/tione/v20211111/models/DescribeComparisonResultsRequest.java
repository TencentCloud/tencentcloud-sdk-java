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

public class DescribeComparisonResultsRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 指定用户选了哪些客观评测任务
    */
    @SerializedName("ObjectiveEvaluationIds")
    @Expose
    private String [] ObjectiveEvaluationIds;

    /**
    * 指定用户选了哪些主观评测任务
    */
    @SerializedName("SubjectiveEvaluationIds")
    @Expose
    private String [] SubjectiveEvaluationIds;

    /**
    * 指定客观评测选了哪些开源数据集
    */
    @SerializedName("EvaluationSuites")
    @Expose
    private String [] EvaluationSuites;

    /**
    * 指定主观评测选了哪些评测集
    */
    @SerializedName("SubjectiveDatasets")
    @Expose
    private SimpleCFSConfig [] SubjectiveDatasets;

    /**
    * 指定客观评测选了哪些模型
    */
    @SerializedName("ModelsForObjevals")
    @Expose
    private WhichModel [] ModelsForObjevals;

    /**
    * 指定主观评测选了哪些模型
    */
    @SerializedName("ModelsForSubevals")
    @Expose
    private WhichModel [] ModelsForSubevals;

    /**
    * 是否重置
    */
    @SerializedName("Reset")
    @Expose
    private Boolean Reset;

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
     * Get 指定用户选了哪些客观评测任务 
     * @return ObjectiveEvaluationIds 指定用户选了哪些客观评测任务
     */
    public String [] getObjectiveEvaluationIds() {
        return this.ObjectiveEvaluationIds;
    }

    /**
     * Set 指定用户选了哪些客观评测任务
     * @param ObjectiveEvaluationIds 指定用户选了哪些客观评测任务
     */
    public void setObjectiveEvaluationIds(String [] ObjectiveEvaluationIds) {
        this.ObjectiveEvaluationIds = ObjectiveEvaluationIds;
    }

    /**
     * Get 指定用户选了哪些主观评测任务 
     * @return SubjectiveEvaluationIds 指定用户选了哪些主观评测任务
     */
    public String [] getSubjectiveEvaluationIds() {
        return this.SubjectiveEvaluationIds;
    }

    /**
     * Set 指定用户选了哪些主观评测任务
     * @param SubjectiveEvaluationIds 指定用户选了哪些主观评测任务
     */
    public void setSubjectiveEvaluationIds(String [] SubjectiveEvaluationIds) {
        this.SubjectiveEvaluationIds = SubjectiveEvaluationIds;
    }

    /**
     * Get 指定客观评测选了哪些开源数据集 
     * @return EvaluationSuites 指定客观评测选了哪些开源数据集
     */
    public String [] getEvaluationSuites() {
        return this.EvaluationSuites;
    }

    /**
     * Set 指定客观评测选了哪些开源数据集
     * @param EvaluationSuites 指定客观评测选了哪些开源数据集
     */
    public void setEvaluationSuites(String [] EvaluationSuites) {
        this.EvaluationSuites = EvaluationSuites;
    }

    /**
     * Get 指定主观评测选了哪些评测集 
     * @return SubjectiveDatasets 指定主观评测选了哪些评测集
     */
    public SimpleCFSConfig [] getSubjectiveDatasets() {
        return this.SubjectiveDatasets;
    }

    /**
     * Set 指定主观评测选了哪些评测集
     * @param SubjectiveDatasets 指定主观评测选了哪些评测集
     */
    public void setSubjectiveDatasets(SimpleCFSConfig [] SubjectiveDatasets) {
        this.SubjectiveDatasets = SubjectiveDatasets;
    }

    /**
     * Get 指定客观评测选了哪些模型 
     * @return ModelsForObjevals 指定客观评测选了哪些模型
     */
    public WhichModel [] getModelsForObjevals() {
        return this.ModelsForObjevals;
    }

    /**
     * Set 指定客观评测选了哪些模型
     * @param ModelsForObjevals 指定客观评测选了哪些模型
     */
    public void setModelsForObjevals(WhichModel [] ModelsForObjevals) {
        this.ModelsForObjevals = ModelsForObjevals;
    }

    /**
     * Get 指定主观评测选了哪些模型 
     * @return ModelsForSubevals 指定主观评测选了哪些模型
     */
    public WhichModel [] getModelsForSubevals() {
        return this.ModelsForSubevals;
    }

    /**
     * Set 指定主观评测选了哪些模型
     * @param ModelsForSubevals 指定主观评测选了哪些模型
     */
    public void setModelsForSubevals(WhichModel [] ModelsForSubevals) {
        this.ModelsForSubevals = ModelsForSubevals;
    }

    /**
     * Get 是否重置 
     * @return Reset 是否重置
     */
    public Boolean getReset() {
        return this.Reset;
    }

    /**
     * Set 是否重置
     * @param Reset 是否重置
     */
    public void setReset(Boolean Reset) {
        this.Reset = Reset;
    }

    public DescribeComparisonResultsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeComparisonResultsRequest(DescribeComparisonResultsRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.ObjectiveEvaluationIds != null) {
            this.ObjectiveEvaluationIds = new String[source.ObjectiveEvaluationIds.length];
            for (int i = 0; i < source.ObjectiveEvaluationIds.length; i++) {
                this.ObjectiveEvaluationIds[i] = new String(source.ObjectiveEvaluationIds[i]);
            }
        }
        if (source.SubjectiveEvaluationIds != null) {
            this.SubjectiveEvaluationIds = new String[source.SubjectiveEvaluationIds.length];
            for (int i = 0; i < source.SubjectiveEvaluationIds.length; i++) {
                this.SubjectiveEvaluationIds[i] = new String(source.SubjectiveEvaluationIds[i]);
            }
        }
        if (source.EvaluationSuites != null) {
            this.EvaluationSuites = new String[source.EvaluationSuites.length];
            for (int i = 0; i < source.EvaluationSuites.length; i++) {
                this.EvaluationSuites[i] = new String(source.EvaluationSuites[i]);
            }
        }
        if (source.SubjectiveDatasets != null) {
            this.SubjectiveDatasets = new SimpleCFSConfig[source.SubjectiveDatasets.length];
            for (int i = 0; i < source.SubjectiveDatasets.length; i++) {
                this.SubjectiveDatasets[i] = new SimpleCFSConfig(source.SubjectiveDatasets[i]);
            }
        }
        if (source.ModelsForObjevals != null) {
            this.ModelsForObjevals = new WhichModel[source.ModelsForObjevals.length];
            for (int i = 0; i < source.ModelsForObjevals.length; i++) {
                this.ModelsForObjevals[i] = new WhichModel(source.ModelsForObjevals[i]);
            }
        }
        if (source.ModelsForSubevals != null) {
            this.ModelsForSubevals = new WhichModel[source.ModelsForSubevals.length];
            for (int i = 0; i < source.ModelsForSubevals.length; i++) {
                this.ModelsForSubevals[i] = new WhichModel(source.ModelsForSubevals[i]);
            }
        }
        if (source.Reset != null) {
            this.Reset = new Boolean(source.Reset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamArraySimple(map, prefix + "ObjectiveEvaluationIds.", this.ObjectiveEvaluationIds);
        this.setParamArraySimple(map, prefix + "SubjectiveEvaluationIds.", this.SubjectiveEvaluationIds);
        this.setParamArraySimple(map, prefix + "EvaluationSuites.", this.EvaluationSuites);
        this.setParamArrayObj(map, prefix + "SubjectiveDatasets.", this.SubjectiveDatasets);
        this.setParamArrayObj(map, prefix + "ModelsForObjevals.", this.ModelsForObjevals);
        this.setParamArrayObj(map, prefix + "ModelsForSubevals.", this.ModelsForSubevals);
        this.setParamSimple(map, prefix + "Reset", this.Reset);

    }
}

