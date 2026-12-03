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

public class EdgeRelationVO extends AbstractModel {

    /**
    * 来源字段名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceNodeColName")
    @Expose
    private String SourceNodeColName;

    /**
    * 目标字段名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TargetNodeColName")
    @Expose
    private String TargetNodeColName;

    /**
    * 关系类型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RelationType")
    @Expose
    private String RelationType;

    /**
     * Get 来源字段名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceNodeColName 来源字段名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSourceNodeColName() {
        return this.SourceNodeColName;
    }

    /**
     * Set 来源字段名
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceNodeColName 来源字段名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceNodeColName(String SourceNodeColName) {
        this.SourceNodeColName = SourceNodeColName;
    }

    /**
     * Get 目标字段名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TargetNodeColName 目标字段名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTargetNodeColName() {
        return this.TargetNodeColName;
    }

    /**
     * Set 目标字段名
注意：此字段可能返回 null，表示取不到有效值。
     * @param TargetNodeColName 目标字段名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTargetNodeColName(String TargetNodeColName) {
        this.TargetNodeColName = TargetNodeColName;
    }

    /**
     * Get 关系类型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RelationType 关系类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRelationType() {
        return this.RelationType;
    }

    /**
     * Set 关系类型
注意：此字段可能返回 null，表示取不到有效值。
     * @param RelationType 关系类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRelationType(String RelationType) {
        this.RelationType = RelationType;
    }

    public EdgeRelationVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EdgeRelationVO(EdgeRelationVO source) {
        if (source.SourceNodeColName != null) {
            this.SourceNodeColName = new String(source.SourceNodeColName);
        }
        if (source.TargetNodeColName != null) {
            this.TargetNodeColName = new String(source.TargetNodeColName);
        }
        if (source.RelationType != null) {
            this.RelationType = new String(source.RelationType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceNodeColName", this.SourceNodeColName);
        this.setParamSimple(map, prefix + "TargetNodeColName", this.TargetNodeColName);
        this.setParamSimple(map, prefix + "RelationType", this.RelationType);

    }
}

