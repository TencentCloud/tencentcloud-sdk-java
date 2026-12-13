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
package com.tencentcloudapi.es.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GrayBatch extends AbstractModel {

    /**
    * <p>灰度批次</p>
    */
    @SerializedName("BatchIndex")
    @Expose
    private Long BatchIndex;

    /**
    * <p>节点灰度状态</p>
    */
    @SerializedName("Nodes")
    @Expose
    private GrayNodeState [] Nodes;

    /**
     * Get <p>灰度批次</p> 
     * @return BatchIndex <p>灰度批次</p>
     */
    public Long getBatchIndex() {
        return this.BatchIndex;
    }

    /**
     * Set <p>灰度批次</p>
     * @param BatchIndex <p>灰度批次</p>
     */
    public void setBatchIndex(Long BatchIndex) {
        this.BatchIndex = BatchIndex;
    }

    /**
     * Get <p>节点灰度状态</p> 
     * @return Nodes <p>节点灰度状态</p>
     */
    public GrayNodeState [] getNodes() {
        return this.Nodes;
    }

    /**
     * Set <p>节点灰度状态</p>
     * @param Nodes <p>节点灰度状态</p>
     */
    public void setNodes(GrayNodeState [] Nodes) {
        this.Nodes = Nodes;
    }

    public GrayBatch() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GrayBatch(GrayBatch source) {
        if (source.BatchIndex != null) {
            this.BatchIndex = new Long(source.BatchIndex);
        }
        if (source.Nodes != null) {
            this.Nodes = new GrayNodeState[source.Nodes.length];
            for (int i = 0; i < source.Nodes.length; i++) {
                this.Nodes[i] = new GrayNodeState(source.Nodes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BatchIndex", this.BatchIndex);
        this.setParamArrayObj(map, prefix + "Nodes.", this.Nodes);

    }
}

