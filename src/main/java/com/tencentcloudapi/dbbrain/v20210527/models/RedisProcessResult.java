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

public class RedisProcessResult extends AbstractModel {

    /**
    * <p>实时会话详情列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Processes")
    @Expose
    private RedisProcessItem [] Processes;

    /**
    * <p>该实例的 Proxy 节点数量，可用于分页查询（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProxyCount")
    @Expose
    private Long ProxyCount;

    /**
    * <p>该实例的 Node 节点数量，可用于分页查询（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
     * Get <p>实时会话详情列表。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Processes <p>实时会话详情列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public RedisProcessItem [] getProcesses() {
        return this.Processes;
    }

    /**
     * Set <p>实时会话详情列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Processes <p>实时会话详情列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProcesses(RedisProcessItem [] Processes) {
        this.Processes = Processes;
    }

    /**
     * Get <p>该实例的 Proxy 节点数量，可用于分页查询（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProxyCount <p>该实例的 Proxy 节点数量，可用于分页查询（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getProxyCount() {
        return this.ProxyCount;
    }

    /**
     * Set <p>该实例的 Proxy 节点数量，可用于分页查询（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProxyCount <p>该实例的 Proxy 节点数量，可用于分页查询（仅在 proxy 模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProxyCount(Long ProxyCount) {
        this.ProxyCount = ProxyCount;
    }

    /**
     * Get <p>该实例的 Node 节点数量，可用于分页查询（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeCount <p>该实例的 Node 节点数量，可用于分页查询（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set <p>该实例的 Node 节点数量，可用于分页查询（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeCount <p>该实例的 Node 节点数量，可用于分页查询（仅在直连模式下返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    public RedisProcessResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RedisProcessResult(RedisProcessResult source) {
        if (source.Processes != null) {
            this.Processes = new RedisProcessItem[source.Processes.length];
            for (int i = 0; i < source.Processes.length; i++) {
                this.Processes[i] = new RedisProcessItem(source.Processes[i]);
            }
        }
        if (source.ProxyCount != null) {
            this.ProxyCount = new Long(source.ProxyCount);
        }
        if (source.NodeCount != null) {
            this.NodeCount = new Long(source.NodeCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Processes.", this.Processes);
        this.setParamSimple(map, prefix + "ProxyCount", this.ProxyCount);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);

    }
}

