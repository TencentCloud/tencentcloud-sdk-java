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

public class NodeTreeVO extends AbstractModel {

    /**
    * 节点列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeList")
    @Expose
    private NodeVO [] NodeList;

    /**
    * 连接列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EdgeList")
    @Expose
    private EdgeVO [] EdgeList;

    /**
     * Get 节点列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeList 节点列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public NodeVO [] getNodeList() {
        return this.NodeList;
    }

    /**
     * Set 节点列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeList 节点列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeList(NodeVO [] NodeList) {
        this.NodeList = NodeList;
    }

    /**
     * Get 连接列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EdgeList 连接列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EdgeVO [] getEdgeList() {
        return this.EdgeList;
    }

    /**
     * Set 连接列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param EdgeList 连接列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEdgeList(EdgeVO [] EdgeList) {
        this.EdgeList = EdgeList;
    }

    public NodeTreeVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NodeTreeVO(NodeTreeVO source) {
        if (source.NodeList != null) {
            this.NodeList = new NodeVO[source.NodeList.length];
            for (int i = 0; i < source.NodeList.length; i++) {
                this.NodeList[i] = new NodeVO(source.NodeList[i]);
            }
        }
        if (source.EdgeList != null) {
            this.EdgeList = new EdgeVO[source.EdgeList.length];
            for (int i = 0; i < source.EdgeList.length; i++) {
                this.EdgeList[i] = new EdgeVO(source.EdgeList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "NodeList.", this.NodeList);
        this.setParamArrayObj(map, prefix + "EdgeList.", this.EdgeList);

    }
}

