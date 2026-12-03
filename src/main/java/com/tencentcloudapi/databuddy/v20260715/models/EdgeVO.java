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

public class EdgeVO extends AbstractModel {

    /**
    * 连接ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EdgeId")
    @Expose
    private String EdgeId;

    /**
    * 来源节点ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceNodeId")
    @Expose
    private String SourceNodeId;

    /**
    * 来源handle
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceHandle")
    @Expose
    private String SourceHandle;

    /**
    * 目标节点ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TargetNodeId")
    @Expose
    private String TargetNodeId;

    /**
    * 目标handle
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TargetHandle")
    @Expose
    private String TargetHandle;

    /**
    * 关系列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EdgeRelationList")
    @Expose
    private EdgeRelationVO [] EdgeRelationList;

    /**
    * 连接类型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EdgeType")
    @Expose
    private String EdgeType;

    /**
    * join别名（YAML模型中joins[].name物化到edge的值；本体关系join_ref.name按此引用。非YAML创建或未命名时为空串）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("JoinName")
    @Expose
    private String JoinName;

    /**
    * join描述（YAML模型中joins[].description物化到edge的值，可为空串）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("JoinDescription")
    @Expose
    private String JoinDescription;

    /**
     * Get 连接ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EdgeId 连接ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEdgeId() {
        return this.EdgeId;
    }

    /**
     * Set 连接ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param EdgeId 连接ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEdgeId(String EdgeId) {
        this.EdgeId = EdgeId;
    }

    /**
     * Get 来源节点ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceNodeId 来源节点ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSourceNodeId() {
        return this.SourceNodeId;
    }

    /**
     * Set 来源节点ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceNodeId 来源节点ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceNodeId(String SourceNodeId) {
        this.SourceNodeId = SourceNodeId;
    }

    /**
     * Get 来源handle
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceHandle 来源handle
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSourceHandle() {
        return this.SourceHandle;
    }

    /**
     * Set 来源handle
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceHandle 来源handle
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceHandle(String SourceHandle) {
        this.SourceHandle = SourceHandle;
    }

    /**
     * Get 目标节点ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TargetNodeId 目标节点ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTargetNodeId() {
        return this.TargetNodeId;
    }

    /**
     * Set 目标节点ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param TargetNodeId 目标节点ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTargetNodeId(String TargetNodeId) {
        this.TargetNodeId = TargetNodeId;
    }

    /**
     * Get 目标handle
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TargetHandle 目标handle
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTargetHandle() {
        return this.TargetHandle;
    }

    /**
     * Set 目标handle
注意：此字段可能返回 null，表示取不到有效值。
     * @param TargetHandle 目标handle
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTargetHandle(String TargetHandle) {
        this.TargetHandle = TargetHandle;
    }

    /**
     * Get 关系列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EdgeRelationList 关系列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EdgeRelationVO [] getEdgeRelationList() {
        return this.EdgeRelationList;
    }

    /**
     * Set 关系列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param EdgeRelationList 关系列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEdgeRelationList(EdgeRelationVO [] EdgeRelationList) {
        this.EdgeRelationList = EdgeRelationList;
    }

    /**
     * Get 连接类型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EdgeType 连接类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEdgeType() {
        return this.EdgeType;
    }

    /**
     * Set 连接类型
注意：此字段可能返回 null，表示取不到有效值。
     * @param EdgeType 连接类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEdgeType(String EdgeType) {
        this.EdgeType = EdgeType;
    }

    /**
     * Get join别名（YAML模型中joins[].name物化到edge的值；本体关系join_ref.name按此引用。非YAML创建或未命名时为空串）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return JoinName join别名（YAML模型中joins[].name物化到edge的值；本体关系join_ref.name按此引用。非YAML创建或未命名时为空串）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getJoinName() {
        return this.JoinName;
    }

    /**
     * Set join别名（YAML模型中joins[].name物化到edge的值；本体关系join_ref.name按此引用。非YAML创建或未命名时为空串）
注意：此字段可能返回 null，表示取不到有效值。
     * @param JoinName join别名（YAML模型中joins[].name物化到edge的值；本体关系join_ref.name按此引用。非YAML创建或未命名时为空串）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setJoinName(String JoinName) {
        this.JoinName = JoinName;
    }

    /**
     * Get join描述（YAML模型中joins[].description物化到edge的值，可为空串）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return JoinDescription join描述（YAML模型中joins[].description物化到edge的值，可为空串）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getJoinDescription() {
        return this.JoinDescription;
    }

    /**
     * Set join描述（YAML模型中joins[].description物化到edge的值，可为空串）
注意：此字段可能返回 null，表示取不到有效值。
     * @param JoinDescription join描述（YAML模型中joins[].description物化到edge的值，可为空串）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setJoinDescription(String JoinDescription) {
        this.JoinDescription = JoinDescription;
    }

    public EdgeVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EdgeVO(EdgeVO source) {
        if (source.EdgeId != null) {
            this.EdgeId = new String(source.EdgeId);
        }
        if (source.SourceNodeId != null) {
            this.SourceNodeId = new String(source.SourceNodeId);
        }
        if (source.SourceHandle != null) {
            this.SourceHandle = new String(source.SourceHandle);
        }
        if (source.TargetNodeId != null) {
            this.TargetNodeId = new String(source.TargetNodeId);
        }
        if (source.TargetHandle != null) {
            this.TargetHandle = new String(source.TargetHandle);
        }
        if (source.EdgeRelationList != null) {
            this.EdgeRelationList = new EdgeRelationVO[source.EdgeRelationList.length];
            for (int i = 0; i < source.EdgeRelationList.length; i++) {
                this.EdgeRelationList[i] = new EdgeRelationVO(source.EdgeRelationList[i]);
            }
        }
        if (source.EdgeType != null) {
            this.EdgeType = new String(source.EdgeType);
        }
        if (source.JoinName != null) {
            this.JoinName = new String(source.JoinName);
        }
        if (source.JoinDescription != null) {
            this.JoinDescription = new String(source.JoinDescription);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EdgeId", this.EdgeId);
        this.setParamSimple(map, prefix + "SourceNodeId", this.SourceNodeId);
        this.setParamSimple(map, prefix + "SourceHandle", this.SourceHandle);
        this.setParamSimple(map, prefix + "TargetNodeId", this.TargetNodeId);
        this.setParamSimple(map, prefix + "TargetHandle", this.TargetHandle);
        this.setParamArrayObj(map, prefix + "EdgeRelationList.", this.EdgeRelationList);
        this.setParamSimple(map, prefix + "EdgeType", this.EdgeType);
        this.setParamSimple(map, prefix + "JoinName", this.JoinName);
        this.setParamSimple(map, prefix + "JoinDescription", this.JoinDescription);

    }
}

