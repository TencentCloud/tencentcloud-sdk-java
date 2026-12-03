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

public class StorageSpec extends AbstractModel {

    /**
    * <p>COS 模板存储规格。</p><p>入参限制：StorageType 为 Cos 时使用，与 Cfs、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Cos")
    @Expose
    private CosSpec Cos;

    /**
    * <p>CFS 模板存储规格。</p><p>入参限制：StorageType 为 Cfs 时使用，与 Cos、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Cfs")
    @Expose
    private CfsSpec Cfs;

    /**
    * <p>AgentCBS 模板存储规格。</p><p>入参限制：StorageType 为 AgentCbs 时使用，与 Cos、Cfs 互斥。</p>
    */
    @SerializedName("AgentCbs")
    @Expose
    private AgentCbsSpec AgentCbs;

    /**
     * Get <p>COS 模板存储规格。</p><p>入参限制：StorageType 为 Cos 时使用，与 Cfs、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Cos <p>COS 模板存储规格。</p><p>入参限制：StorageType 为 Cos 时使用，与 Cfs、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CosSpec getCos() {
        return this.Cos;
    }

    /**
     * Set <p>COS 模板存储规格。</p><p>入参限制：StorageType 为 Cos 时使用，与 Cfs、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Cos <p>COS 模板存储规格。</p><p>入参限制：StorageType 为 Cos 时使用，与 Cfs、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCos(CosSpec Cos) {
        this.Cos = Cos;
    }

    /**
     * Get <p>CFS 模板存储规格。</p><p>入参限制：StorageType 为 Cfs 时使用，与 Cos、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Cfs <p>CFS 模板存储规格。</p><p>入参限制：StorageType 为 Cfs 时使用，与 Cos、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CfsSpec getCfs() {
        return this.Cfs;
    }

    /**
     * Set <p>CFS 模板存储规格。</p><p>入参限制：StorageType 为 Cfs 时使用，与 Cos、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Cfs <p>CFS 模板存储规格。</p><p>入参限制：StorageType 为 Cfs 时使用，与 Cos、AgentCbs 互斥。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCfs(CfsSpec Cfs) {
        this.Cfs = Cfs;
    }

    /**
     * Get <p>AgentCBS 模板存储规格。</p><p>入参限制：StorageType 为 AgentCbs 时使用，与 Cos、Cfs 互斥。</p> 
     * @return AgentCbs <p>AgentCBS 模板存储规格。</p><p>入参限制：StorageType 为 AgentCbs 时使用，与 Cos、Cfs 互斥。</p>
     */
    public AgentCbsSpec getAgentCbs() {
        return this.AgentCbs;
    }

    /**
     * Set <p>AgentCBS 模板存储规格。</p><p>入参限制：StorageType 为 AgentCbs 时使用，与 Cos、Cfs 互斥。</p>
     * @param AgentCbs <p>AgentCBS 模板存储规格。</p><p>入参限制：StorageType 为 AgentCbs 时使用，与 Cos、Cfs 互斥。</p>
     */
    public void setAgentCbs(AgentCbsSpec AgentCbs) {
        this.AgentCbs = AgentCbs;
    }

    public StorageSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StorageSpec(StorageSpec source) {
        if (source.Cos != null) {
            this.Cos = new CosSpec(source.Cos);
        }
        if (source.Cfs != null) {
            this.Cfs = new CfsSpec(source.Cfs);
        }
        if (source.AgentCbs != null) {
            this.AgentCbs = new AgentCbsSpec(source.AgentCbs);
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

