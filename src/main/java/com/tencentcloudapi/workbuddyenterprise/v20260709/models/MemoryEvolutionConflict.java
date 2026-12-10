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

public class MemoryEvolutionConflict extends AbstractModel {

    /**
    * <p>冲突组 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConflictGroupId")
    @Expose
    private String ConflictGroupId;

    /**
    * <p>冲突点</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Point")
    @Expose
    private String Point;

    /**
    * <p>冲突的各方</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SideSet")
    @Expose
    private MemoryEvolutionSide [] SideSet;

    /**
    * <p>默认候选：SIDE_N 或 REJECT</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DefaultCandidate")
    @Expose
    private String DefaultCandidate;

    /**
    * <p>已选候选：SIDE_N，或 REJECT（整组驳回，不发布任何一方）；空串表示还没选</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ChosenCandidate")
    @Expose
    private String ChosenCandidate;

    /**
    * <p>是否已确认。批准前所有未被驳回的变更下的冲突组都必须已确认</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Confirmed")
    @Expose
    private Boolean Confirmed;

    /**
     * Get <p>冲突组 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConflictGroupId <p>冲突组 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConflictGroupId() {
        return this.ConflictGroupId;
    }

    /**
     * Set <p>冲突组 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConflictGroupId <p>冲突组 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConflictGroupId(String ConflictGroupId) {
        this.ConflictGroupId = ConflictGroupId;
    }

    /**
     * Get <p>冲突点</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Point <p>冲突点</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPoint() {
        return this.Point;
    }

    /**
     * Set <p>冲突点</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Point <p>冲突点</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPoint(String Point) {
        this.Point = Point;
    }

    /**
     * Get <p>冲突的各方</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SideSet <p>冲突的各方</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MemoryEvolutionSide [] getSideSet() {
        return this.SideSet;
    }

    /**
     * Set <p>冲突的各方</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SideSet <p>冲突的各方</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSideSet(MemoryEvolutionSide [] SideSet) {
        this.SideSet = SideSet;
    }

    /**
     * Get <p>默认候选：SIDE_N 或 REJECT</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DefaultCandidate <p>默认候选：SIDE_N 或 REJECT</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDefaultCandidate() {
        return this.DefaultCandidate;
    }

    /**
     * Set <p>默认候选：SIDE_N 或 REJECT</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DefaultCandidate <p>默认候选：SIDE_N 或 REJECT</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDefaultCandidate(String DefaultCandidate) {
        this.DefaultCandidate = DefaultCandidate;
    }

    /**
     * Get <p>已选候选：SIDE_N，或 REJECT（整组驳回，不发布任何一方）；空串表示还没选</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ChosenCandidate <p>已选候选：SIDE_N，或 REJECT（整组驳回，不发布任何一方）；空串表示还没选</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getChosenCandidate() {
        return this.ChosenCandidate;
    }

    /**
     * Set <p>已选候选：SIDE_N，或 REJECT（整组驳回，不发布任何一方）；空串表示还没选</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ChosenCandidate <p>已选候选：SIDE_N，或 REJECT（整组驳回，不发布任何一方）；空串表示还没选</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setChosenCandidate(String ChosenCandidate) {
        this.ChosenCandidate = ChosenCandidate;
    }

    /**
     * Get <p>是否已确认。批准前所有未被驳回的变更下的冲突组都必须已确认</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Confirmed <p>是否已确认。批准前所有未被驳回的变更下的冲突组都必须已确认</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getConfirmed() {
        return this.Confirmed;
    }

    /**
     * Set <p>是否已确认。批准前所有未被驳回的变更下的冲突组都必须已确认</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Confirmed <p>是否已确认。批准前所有未被驳回的变更下的冲突组都必须已确认</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConfirmed(Boolean Confirmed) {
        this.Confirmed = Confirmed;
    }

    public MemoryEvolutionConflict() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryEvolutionConflict(MemoryEvolutionConflict source) {
        if (source.ConflictGroupId != null) {
            this.ConflictGroupId = new String(source.ConflictGroupId);
        }
        if (source.Point != null) {
            this.Point = new String(source.Point);
        }
        if (source.SideSet != null) {
            this.SideSet = new MemoryEvolutionSide[source.SideSet.length];
            for (int i = 0; i < source.SideSet.length; i++) {
                this.SideSet[i] = new MemoryEvolutionSide(source.SideSet[i]);
            }
        }
        if (source.DefaultCandidate != null) {
            this.DefaultCandidate = new String(source.DefaultCandidate);
        }
        if (source.ChosenCandidate != null) {
            this.ChosenCandidate = new String(source.ChosenCandidate);
        }
        if (source.Confirmed != null) {
            this.Confirmed = new Boolean(source.Confirmed);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConflictGroupId", this.ConflictGroupId);
        this.setParamSimple(map, prefix + "Point", this.Point);
        this.setParamArrayObj(map, prefix + "SideSet.", this.SideSet);
        this.setParamSimple(map, prefix + "DefaultCandidate", this.DefaultCandidate);
        this.setParamSimple(map, prefix + "ChosenCandidate", this.ChosenCandidate);
        this.setParamSimple(map, prefix + "Confirmed", this.Confirmed);

    }
}

