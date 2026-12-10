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

public class MemoryEvolutionSide extends AbstractModel {

    /**
    * 候选值：SIDE_1 / SIDE_2 / …
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Candidate")
    @Expose
    private String Candidate;

    /**
    * 这一方的陈述
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Statement")
    @Expose
    private String Statement;

    /**
    * 支持这一方的人数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SupportCount")
    @Expose
    private Long SupportCount;

    /**
     * Get 候选值：SIDE_1 / SIDE_2 / …
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Candidate 候选值：SIDE_1 / SIDE_2 / …
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCandidate() {
        return this.Candidate;
    }

    /**
     * Set 候选值：SIDE_1 / SIDE_2 / …
注意：此字段可能返回 null，表示取不到有效值。
     * @param Candidate 候选值：SIDE_1 / SIDE_2 / …
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCandidate(String Candidate) {
        this.Candidate = Candidate;
    }

    /**
     * Get 这一方的陈述
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Statement 这一方的陈述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatement() {
        return this.Statement;
    }

    /**
     * Set 这一方的陈述
注意：此字段可能返回 null，表示取不到有效值。
     * @param Statement 这一方的陈述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatement(String Statement) {
        this.Statement = Statement;
    }

    /**
     * Get 支持这一方的人数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SupportCount 支持这一方的人数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSupportCount() {
        return this.SupportCount;
    }

    /**
     * Set 支持这一方的人数
注意：此字段可能返回 null，表示取不到有效值。
     * @param SupportCount 支持这一方的人数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSupportCount(Long SupportCount) {
        this.SupportCount = SupportCount;
    }

    public MemoryEvolutionSide() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryEvolutionSide(MemoryEvolutionSide source) {
        if (source.Candidate != null) {
            this.Candidate = new String(source.Candidate);
        }
        if (source.Statement != null) {
            this.Statement = new String(source.Statement);
        }
        if (source.SupportCount != null) {
            this.SupportCount = new Long(source.SupportCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Candidate", this.Candidate);
        this.setParamSimple(map, prefix + "Statement", this.Statement);
        this.setParamSimple(map, prefix + "SupportCount", this.SupportCount);

    }
}

