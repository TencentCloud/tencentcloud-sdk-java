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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MemoryConflictDecision extends AbstractModel {

    /**
    * 冲突组 ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConflictGroupId")
    @Expose
    private String ConflictGroupId;

    /**
    * 选择：SIDE_N（N 为正整数），或 REJECT（整组驳回，不发布任何一方）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Candidate")
    @Expose
    private String Candidate;

    /**
     * Get 冲突组 ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConflictGroupId 冲突组 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConflictGroupId() {
        return this.ConflictGroupId;
    }

    /**
     * Set 冲突组 ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConflictGroupId 冲突组 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConflictGroupId(String ConflictGroupId) {
        this.ConflictGroupId = ConflictGroupId;
    }

    /**
     * Get 选择：SIDE_N（N 为正整数），或 REJECT（整组驳回，不发布任何一方）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Candidate 选择：SIDE_N（N 为正整数），或 REJECT（整组驳回，不发布任何一方）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCandidate() {
        return this.Candidate;
    }

    /**
     * Set 选择：SIDE_N（N 为正整数），或 REJECT（整组驳回，不发布任何一方）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Candidate 选择：SIDE_N（N 为正整数），或 REJECT（整组驳回，不发布任何一方）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCandidate(String Candidate) {
        this.Candidate = Candidate;
    }

    public MemoryConflictDecision() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryConflictDecision(MemoryConflictDecision source) {
        if (source.ConflictGroupId != null) {
            this.ConflictGroupId = new String(source.ConflictGroupId);
        }
        if (source.Candidate != null) {
            this.Candidate = new String(source.Candidate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConflictGroupId", this.ConflictGroupId);
        this.setParamSimple(map, prefix + "Candidate", this.Candidate);

    }
}

