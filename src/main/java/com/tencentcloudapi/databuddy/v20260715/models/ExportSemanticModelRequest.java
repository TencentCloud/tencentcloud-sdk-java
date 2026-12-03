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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExportSemanticModelRequest extends AbstractModel {

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>语义模型 ID，可通过 ListSemanticModels 接口获取</p>
    */
    @SerializedName("SemanticModelId")
    @Expose
    private String SemanticModelId;

    /**
    * <p>指标 ID，可通过 ListMetrics 接口获取</p>
    */
    @SerializedName("MetricId")
    @Expose
    private String MetricId;

    /**
    * <p>维度 ID，可通过 ListDimensions 接口获取</p>
    */
    @SerializedName("DimensionId")
    @Expose
    private String DimensionId;

    /**
    * <p>语义模型名称</p>
    */
    @SerializedName("SemanticModelName")
    @Expose
    private String SemanticModelName;

    /**
    * <p>指标名称</p>
    */
    @SerializedName("MetricName")
    @Expose
    private String MetricName;

    /**
    * <p>维度名称</p>
    */
    @SerializedName("DimensionName")
    @Expose
    private String DimensionName;

    /**
    * <p>实体 ID，可通过 wedata 云 API 的 ListEntities 接口获取，也可改传 EntityName（实体英文名称）</p>
    */
    @SerializedName("EntityId")
    @Expose
    private String EntityId;

    /**
    * <p>实体名称</p>
    */
    @SerializedName("EntityName")
    @Expose
    private String EntityName;

    /**
     * Get <p>工作空间ID</p> 
     * @return WorkspaceId <p>工作空间ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID</p>
     * @param WorkspaceId <p>工作空间ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>语义模型 ID，可通过 ListSemanticModels 接口获取</p> 
     * @return SemanticModelId <p>语义模型 ID，可通过 ListSemanticModels 接口获取</p>
     */
    public String getSemanticModelId() {
        return this.SemanticModelId;
    }

    /**
     * Set <p>语义模型 ID，可通过 ListSemanticModels 接口获取</p>
     * @param SemanticModelId <p>语义模型 ID，可通过 ListSemanticModels 接口获取</p>
     */
    public void setSemanticModelId(String SemanticModelId) {
        this.SemanticModelId = SemanticModelId;
    }

    /**
     * Get <p>指标 ID，可通过 ListMetrics 接口获取</p> 
     * @return MetricId <p>指标 ID，可通过 ListMetrics 接口获取</p>
     */
    public String getMetricId() {
        return this.MetricId;
    }

    /**
     * Set <p>指标 ID，可通过 ListMetrics 接口获取</p>
     * @param MetricId <p>指标 ID，可通过 ListMetrics 接口获取</p>
     */
    public void setMetricId(String MetricId) {
        this.MetricId = MetricId;
    }

    /**
     * Get <p>维度 ID，可通过 ListDimensions 接口获取</p> 
     * @return DimensionId <p>维度 ID，可通过 ListDimensions 接口获取</p>
     */
    public String getDimensionId() {
        return this.DimensionId;
    }

    /**
     * Set <p>维度 ID，可通过 ListDimensions 接口获取</p>
     * @param DimensionId <p>维度 ID，可通过 ListDimensions 接口获取</p>
     */
    public void setDimensionId(String DimensionId) {
        this.DimensionId = DimensionId;
    }

    /**
     * Get <p>语义模型名称</p> 
     * @return SemanticModelName <p>语义模型名称</p>
     */
    public String getSemanticModelName() {
        return this.SemanticModelName;
    }

    /**
     * Set <p>语义模型名称</p>
     * @param SemanticModelName <p>语义模型名称</p>
     */
    public void setSemanticModelName(String SemanticModelName) {
        this.SemanticModelName = SemanticModelName;
    }

    /**
     * Get <p>指标名称</p> 
     * @return MetricName <p>指标名称</p>
     */
    public String getMetricName() {
        return this.MetricName;
    }

    /**
     * Set <p>指标名称</p>
     * @param MetricName <p>指标名称</p>
     */
    public void setMetricName(String MetricName) {
        this.MetricName = MetricName;
    }

    /**
     * Get <p>维度名称</p> 
     * @return DimensionName <p>维度名称</p>
     */
    public String getDimensionName() {
        return this.DimensionName;
    }

    /**
     * Set <p>维度名称</p>
     * @param DimensionName <p>维度名称</p>
     */
    public void setDimensionName(String DimensionName) {
        this.DimensionName = DimensionName;
    }

    /**
     * Get <p>实体 ID，可通过 wedata 云 API 的 ListEntities 接口获取，也可改传 EntityName（实体英文名称）</p> 
     * @return EntityId <p>实体 ID，可通过 wedata 云 API 的 ListEntities 接口获取，也可改传 EntityName（实体英文名称）</p>
     */
    public String getEntityId() {
        return this.EntityId;
    }

    /**
     * Set <p>实体 ID，可通过 wedata 云 API 的 ListEntities 接口获取，也可改传 EntityName（实体英文名称）</p>
     * @param EntityId <p>实体 ID，可通过 wedata 云 API 的 ListEntities 接口获取，也可改传 EntityName（实体英文名称）</p>
     */
    public void setEntityId(String EntityId) {
        this.EntityId = EntityId;
    }

    /**
     * Get <p>实体名称</p> 
     * @return EntityName <p>实体名称</p>
     */
    public String getEntityName() {
        return this.EntityName;
    }

    /**
     * Set <p>实体名称</p>
     * @param EntityName <p>实体名称</p>
     */
    public void setEntityName(String EntityName) {
        this.EntityName = EntityName;
    }

    public ExportSemanticModelRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportSemanticModelRequest(ExportSemanticModelRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.SemanticModelId != null) {
            this.SemanticModelId = new String(source.SemanticModelId);
        }
        if (source.MetricId != null) {
            this.MetricId = new String(source.MetricId);
        }
        if (source.DimensionId != null) {
            this.DimensionId = new String(source.DimensionId);
        }
        if (source.SemanticModelName != null) {
            this.SemanticModelName = new String(source.SemanticModelName);
        }
        if (source.MetricName != null) {
            this.MetricName = new String(source.MetricName);
        }
        if (source.DimensionName != null) {
            this.DimensionName = new String(source.DimensionName);
        }
        if (source.EntityId != null) {
            this.EntityId = new String(source.EntityId);
        }
        if (source.EntityName != null) {
            this.EntityName = new String(source.EntityName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "SemanticModelId", this.SemanticModelId);
        this.setParamSimple(map, prefix + "MetricId", this.MetricId);
        this.setParamSimple(map, prefix + "DimensionId", this.DimensionId);
        this.setParamSimple(map, prefix + "SemanticModelName", this.SemanticModelName);
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);
        this.setParamSimple(map, prefix + "DimensionName", this.DimensionName);
        this.setParamSimple(map, prefix + "EntityId", this.EntityId);
        this.setParamSimple(map, prefix + "EntityName", this.EntityName);

    }
}

