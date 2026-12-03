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

public class ModifyPerformanceEvaluationConclusionConfigRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>任务ID</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>性能评测模型整体结论</p>
    */
    @SerializedName("ModelMetricConclusionConfigList")
    @Expose
    private ModelMetricConclusionConfig [] ModelMetricConclusionConfigList;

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
     * Get <p>任务ID</p> 
     * @return TaskId <p>任务ID</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>任务ID</p>
     * @param TaskId <p>任务ID</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>性能评测模型整体结论</p> 
     * @return ModelMetricConclusionConfigList <p>性能评测模型整体结论</p>
     */
    public ModelMetricConclusionConfig [] getModelMetricConclusionConfigList() {
        return this.ModelMetricConclusionConfigList;
    }

    /**
     * Set <p>性能评测模型整体结论</p>
     * @param ModelMetricConclusionConfigList <p>性能评测模型整体结论</p>
     */
    public void setModelMetricConclusionConfigList(ModelMetricConclusionConfig [] ModelMetricConclusionConfigList) {
        this.ModelMetricConclusionConfigList = ModelMetricConclusionConfigList;
    }

    public ModifyPerformanceEvaluationConclusionConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPerformanceEvaluationConclusionConfigRequest(ModifyPerformanceEvaluationConclusionConfigRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.ModelMetricConclusionConfigList != null) {
            this.ModelMetricConclusionConfigList = new ModelMetricConclusionConfig[source.ModelMetricConclusionConfigList.length];
            for (int i = 0; i < source.ModelMetricConclusionConfigList.length; i++) {
                this.ModelMetricConclusionConfigList[i] = new ModelMetricConclusionConfig(source.ModelMetricConclusionConfigList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamArrayObj(map, prefix + "ModelMetricConclusionConfigList.", this.ModelMetricConclusionConfigList);

    }
}

