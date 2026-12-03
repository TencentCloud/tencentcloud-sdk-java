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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Storage extends AbstractModel {

    /**
    * <p>真实 COS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Cos")
    @Expose
    private CosSource Cos;

    /**
    * <p>真实 CFS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Cfs")
    @Expose
    private CfsSource Cfs;

    /**
    * <p>AgentCBS 配置</p>
    */
    @SerializedName("AgentCbs")
    @Expose
    private AgentCbsSource AgentCbs;

    /**
     * Get <p>真实 COS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Cos <p>真实 COS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CosSource getCos() {
        return this.Cos;
    }

    /**
     * Set <p>真实 COS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Cos <p>真实 COS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCos(CosSource Cos) {
        this.Cos = Cos;
    }

    /**
     * Get <p>真实 CFS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Cfs <p>真实 CFS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CfsSource getCfs() {
        return this.Cfs;
    }

    /**
     * Set <p>真实 CFS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Cfs <p>真实 CFS 存储来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCfs(CfsSource Cfs) {
        this.Cfs = Cfs;
    }

    /**
     * Get <p>AgentCBS 配置</p> 
     * @return AgentCbs <p>AgentCBS 配置</p>
     */
    public AgentCbsSource getAgentCbs() {
        return this.AgentCbs;
    }

    /**
     * Set <p>AgentCBS 配置</p>
     * @param AgentCbs <p>AgentCBS 配置</p>
     */
    public void setAgentCbs(AgentCbsSource AgentCbs) {
        this.AgentCbs = AgentCbs;
    }

    public Storage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Storage(Storage source) {
        if (source.Cos != null) {
            this.Cos = new CosSource(source.Cos);
        }
        if (source.Cfs != null) {
            this.Cfs = new CfsSource(source.Cfs);
        }
        if (source.AgentCbs != null) {
            this.AgentCbs = new AgentCbsSource(source.AgentCbs);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Cos.", this.Cos);
        this.setParamObj(map, prefix + "Cfs.", this.Cfs);
        this.setParamObj(map, prefix + "AgentCbs.", this.AgentCbs);

    }
}

