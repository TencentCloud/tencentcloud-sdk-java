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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AgentZoneProjectMetric extends AbstractModel {

    /**
    * <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>项目名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectName")
    @Expose
    private String ProjectName;

    /**
    * <p>Agent 调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentCall")
    @Expose
    private Long AgentCall;

    /**
    * <p>模型调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelCall")
    @Expose
    private Long ModelCall;

    /**
     * Get <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectId <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectId <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>项目名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectName <p>项目名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProjectName() {
        return this.ProjectName;
    }

    /**
     * Set <p>项目名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectName <p>项目名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectName(String ProjectName) {
        this.ProjectName = ProjectName;
    }

    /**
     * Get <p>Agent 调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentCall <p>Agent 调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAgentCall() {
        return this.AgentCall;
    }

    /**
     * Set <p>Agent 调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentCall <p>Agent 调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentCall(Long AgentCall) {
        this.AgentCall = AgentCall;
    }

    /**
     * Get <p>模型调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelCall <p>模型调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getModelCall() {
        return this.ModelCall;
    }

    /**
     * Set <p>模型调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelCall <p>模型调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelCall(Long ModelCall) {
        this.ModelCall = ModelCall;
    }

    public AgentZoneProjectMetric() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentZoneProjectMetric(AgentZoneProjectMetric source) {
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.ProjectName != null) {
            this.ProjectName = new String(source.ProjectName);
        }
        if (source.AgentCall != null) {
            this.AgentCall = new Long(source.AgentCall);
        }
        if (source.ModelCall != null) {
            this.ModelCall = new Long(source.ModelCall);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "ProjectName", this.ProjectName);
        this.setParamSimple(map, prefix + "AgentCall", this.AgentCall);
        this.setParamSimple(map, prefix + "ModelCall", this.ModelCall);

    }
}

