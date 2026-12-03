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

public class DescribeEvaluationComparisonContextRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 初始化模式使用；与 ModelTemplateSelections 必须且只能填写一个
    */
    @SerializedName("Models")
    @Expose
    private ComparisonModelIdentity [] Models;

    /**
    * 显式模板模式使用；与 Models 必须且只能填写一个
    */
    @SerializedName("ModelTemplateSelections")
    @Expose
    private ComparisonModelTemplateSelection [] ModelTemplateSelections;

    /**
    * 可选；未指定的分组使用最新 completed execution
    */
    @SerializedName("CurrentTasks")
    @Expose
    private ComparisonCurrentTaskSelection [] CurrentTasks;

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
     * Get 初始化模式使用；与 ModelTemplateSelections 必须且只能填写一个 
     * @return Models 初始化模式使用；与 ModelTemplateSelections 必须且只能填写一个
     */
    public ComparisonModelIdentity [] getModels() {
        return this.Models;
    }

    /**
     * Set 初始化模式使用；与 ModelTemplateSelections 必须且只能填写一个
     * @param Models 初始化模式使用；与 ModelTemplateSelections 必须且只能填写一个
     */
    public void setModels(ComparisonModelIdentity [] Models) {
        this.Models = Models;
    }

    /**
     * Get 显式模板模式使用；与 Models 必须且只能填写一个 
     * @return ModelTemplateSelections 显式模板模式使用；与 Models 必须且只能填写一个
     */
    public ComparisonModelTemplateSelection [] getModelTemplateSelections() {
        return this.ModelTemplateSelections;
    }

    /**
     * Set 显式模板模式使用；与 Models 必须且只能填写一个
     * @param ModelTemplateSelections 显式模板模式使用；与 Models 必须且只能填写一个
     */
    public void setModelTemplateSelections(ComparisonModelTemplateSelection [] ModelTemplateSelections) {
        this.ModelTemplateSelections = ModelTemplateSelections;
    }

    /**
     * Get 可选；未指定的分组使用最新 completed execution 
     * @return CurrentTasks 可选；未指定的分组使用最新 completed execution
     */
    public ComparisonCurrentTaskSelection [] getCurrentTasks() {
        return this.CurrentTasks;
    }

    /**
     * Set 可选；未指定的分组使用最新 completed execution
     * @param CurrentTasks 可选；未指定的分组使用最新 completed execution
     */
    public void setCurrentTasks(ComparisonCurrentTaskSelection [] CurrentTasks) {
        this.CurrentTasks = CurrentTasks;
    }

    public DescribeEvaluationComparisonContextRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationComparisonContextRequest(DescribeEvaluationComparisonContextRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.Models != null) {
            this.Models = new ComparisonModelIdentity[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new ComparisonModelIdentity(source.Models[i]);
            }
        }
        if (source.ModelTemplateSelections != null) {
            this.ModelTemplateSelections = new ComparisonModelTemplateSelection[source.ModelTemplateSelections.length];
            for (int i = 0; i < source.ModelTemplateSelections.length; i++) {
                this.ModelTemplateSelections[i] = new ComparisonModelTemplateSelection(source.ModelTemplateSelections[i]);
            }
        }
        if (source.CurrentTasks != null) {
            this.CurrentTasks = new ComparisonCurrentTaskSelection[source.CurrentTasks.length];
            for (int i = 0; i < source.CurrentTasks.length; i++) {
                this.CurrentTasks[i] = new ComparisonCurrentTaskSelection(source.CurrentTasks[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamArrayObj(map, prefix + "ModelTemplateSelections.", this.ModelTemplateSelections);
        this.setParamArrayObj(map, prefix + "CurrentTasks.", this.CurrentTasks);

    }
}

