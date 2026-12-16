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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class NodeStatItem extends AbstractModel {

    /**
    * <p>节点ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeId")
    @Expose
    private String NodeId;

    /**
    * <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Running")
    @Expose
    private Long Running;

    /**
     * Get <p>节点ID。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeId <p>节点ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNodeId() {
        return this.NodeId;
    }

    /**
     * Set <p>节点ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeId <p>节点ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeId(String NodeId) {
        this.NodeId = NodeId;
    }

    /**
     * Get <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Count <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Count <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    /**
     * Get <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Running <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getRunning() {
        return this.Running;
    }

    /**
     * Set <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Running <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRunning(Long Running) {
        this.Running = Running;
    }

    public NodeStatItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NodeStatItem(NodeStatItem source) {
        if (source.NodeId != null) {
            this.NodeId = new String(source.NodeId);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
        if (source.Running != null) {
            this.Running = new Long(source.Running);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NodeId", this.NodeId);
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamSimple(map, prefix + "Running", this.Running);

    }
}

