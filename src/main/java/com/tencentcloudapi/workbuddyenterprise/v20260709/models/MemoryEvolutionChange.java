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

public class MemoryEvolutionChange extends AbstractModel {

    /**
    * <p>变更 ID，使用 kinfra 返回的 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ChangeId")
    @Expose
    private String ChangeId;

    /**
    * <p>变更操作：ADD / UPDATE / DELETE。UPDATE / DELETE 暂无目标条目 ID 与修改前正文</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Operation")
    @Expose
    private String Operation;

    /**
    * <p>领域标识（平台 kebab-case 标识，中文展示名的映射待定）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
    * <p>主题标识（平台 kebab-case 标识）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Topic")
    @Expose
    private String Topic;

    /**
    * <p>标题</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * <p>正文</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Body")
    @Expose
    private String Body;

    /**
    * <p>变更理由</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Rationale")
    @Expose
    private String Rationale;

    /**
    * <p>支持这条变更的人数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SupportCount")
    @Expose
    private Long SupportCount;

    /**
    * <p>true 表示本条在本轮不发布</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Rejected")
    @Expose
    private Boolean Rejected;

    /**
    * <p>驳回原因，Rejected 为 true 时有值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RejectReason")
    @Expose
    private String RejectReason;

    /**
    * <p>脱敏来源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SourceSet")
    @Expose
    private MemoryEvolutionSource [] SourceSet;

    /**
    * <p>冲突组；一条变更可以有多个</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConflictGroupSet")
    @Expose
    private MemoryEvolutionConflict [] ConflictGroupSet;

    /**
     * Get <p>变更 ID，使用 kinfra 返回的 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ChangeId <p>变更 ID，使用 kinfra 返回的 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getChangeId() {
        return this.ChangeId;
    }

    /**
     * Set <p>变更 ID，使用 kinfra 返回的 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ChangeId <p>变更 ID，使用 kinfra 返回的 ID，只在所属进化记录下有效</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setChangeId(String ChangeId) {
        this.ChangeId = ChangeId;
    }

    /**
     * Get <p>变更操作：ADD / UPDATE / DELETE。UPDATE / DELETE 暂无目标条目 ID 与修改前正文</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Operation <p>变更操作：ADD / UPDATE / DELETE。UPDATE / DELETE 暂无目标条目 ID 与修改前正文</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOperation() {
        return this.Operation;
    }

    /**
     * Set <p>变更操作：ADD / UPDATE / DELETE。UPDATE / DELETE 暂无目标条目 ID 与修改前正文</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Operation <p>变更操作：ADD / UPDATE / DELETE。UPDATE / DELETE 暂无目标条目 ID 与修改前正文</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOperation(String Operation) {
        this.Operation = Operation;
    }

    /**
     * Get <p>领域标识（平台 kebab-case 标识，中文展示名的映射待定）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Domain <p>领域标识（平台 kebab-case 标识，中文展示名的映射待定）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set <p>领域标识（平台 kebab-case 标识，中文展示名的映射待定）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Domain <p>领域标识（平台 kebab-case 标识，中文展示名的映射待定）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    /**
     * Get <p>主题标识（平台 kebab-case 标识）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Topic <p>主题标识（平台 kebab-case 标识）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTopic() {
        return this.Topic;
    }

    /**
     * Set <p>主题标识（平台 kebab-case 标识）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Topic <p>主题标识（平台 kebab-case 标识）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTopic(String Topic) {
        this.Topic = Topic;
    }

    /**
     * Get <p>标题</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Title <p>标题</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set <p>标题</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Title <p>标题</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get <p>正文</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Body <p>正文</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBody() {
        return this.Body;
    }

    /**
     * Set <p>正文</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Body <p>正文</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBody(String Body) {
        this.Body = Body;
    }

    /**
     * Get <p>变更理由</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Rationale <p>变更理由</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRationale() {
        return this.Rationale;
    }

    /**
     * Set <p>变更理由</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Rationale <p>变更理由</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRationale(String Rationale) {
        this.Rationale = Rationale;
    }

    /**
     * Get <p>支持这条变更的人数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SupportCount <p>支持这条变更的人数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSupportCount() {
        return this.SupportCount;
    }

    /**
     * Set <p>支持这条变更的人数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SupportCount <p>支持这条变更的人数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSupportCount(Long SupportCount) {
        this.SupportCount = SupportCount;
    }

    /**
     * Get <p>true 表示本条在本轮不发布</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Rejected <p>true 表示本条在本轮不发布</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getRejected() {
        return this.Rejected;
    }

    /**
     * Set <p>true 表示本条在本轮不发布</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Rejected <p>true 表示本条在本轮不发布</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRejected(Boolean Rejected) {
        this.Rejected = Rejected;
    }

    /**
     * Get <p>驳回原因，Rejected 为 true 时有值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RejectReason <p>驳回原因，Rejected 为 true 时有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRejectReason() {
        return this.RejectReason;
    }

    /**
     * Set <p>驳回原因，Rejected 为 true 时有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RejectReason <p>驳回原因，Rejected 为 true 时有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRejectReason(String RejectReason) {
        this.RejectReason = RejectReason;
    }

    /**
     * Get <p>脱敏来源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SourceSet <p>脱敏来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MemoryEvolutionSource [] getSourceSet() {
        return this.SourceSet;
    }

    /**
     * Set <p>脱敏来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SourceSet <p>脱敏来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSourceSet(MemoryEvolutionSource [] SourceSet) {
        this.SourceSet = SourceSet;
    }

    /**
     * Get <p>冲突组；一条变更可以有多个</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConflictGroupSet <p>冲突组；一条变更可以有多个</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MemoryEvolutionConflict [] getConflictGroupSet() {
        return this.ConflictGroupSet;
    }

    /**
     * Set <p>冲突组；一条变更可以有多个</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConflictGroupSet <p>冲突组；一条变更可以有多个</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConflictGroupSet(MemoryEvolutionConflict [] ConflictGroupSet) {
        this.ConflictGroupSet = ConflictGroupSet;
    }

    public MemoryEvolutionChange() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryEvolutionChange(MemoryEvolutionChange source) {
        if (source.ChangeId != null) {
            this.ChangeId = new String(source.ChangeId);
        }
        if (source.Operation != null) {
            this.Operation = new String(source.Operation);
        }
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
        if (source.Topic != null) {
            this.Topic = new String(source.Topic);
        }
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.Body != null) {
            this.Body = new String(source.Body);
        }
        if (source.Rationale != null) {
            this.Rationale = new String(source.Rationale);
        }
        if (source.SupportCount != null) {
            this.SupportCount = new Long(source.SupportCount);
        }
        if (source.Rejected != null) {
            this.Rejected = new Boolean(source.Rejected);
        }
        if (source.RejectReason != null) {
            this.RejectReason = new String(source.RejectReason);
        }
        if (source.SourceSet != null) {
            this.SourceSet = new MemoryEvolutionSource[source.SourceSet.length];
            for (int i = 0; i < source.SourceSet.length; i++) {
                this.SourceSet[i] = new MemoryEvolutionSource(source.SourceSet[i]);
            }
        }
        if (source.ConflictGroupSet != null) {
            this.ConflictGroupSet = new MemoryEvolutionConflict[source.ConflictGroupSet.length];
            for (int i = 0; i < source.ConflictGroupSet.length; i++) {
                this.ConflictGroupSet[i] = new MemoryEvolutionConflict(source.ConflictGroupSet[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChangeId", this.ChangeId);
        this.setParamSimple(map, prefix + "Operation", this.Operation);
        this.setParamSimple(map, prefix + "Domain", this.Domain);
        this.setParamSimple(map, prefix + "Topic", this.Topic);
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "Body", this.Body);
        this.setParamSimple(map, prefix + "Rationale", this.Rationale);
        this.setParamSimple(map, prefix + "SupportCount", this.SupportCount);
        this.setParamSimple(map, prefix + "Rejected", this.Rejected);
        this.setParamSimple(map, prefix + "RejectReason", this.RejectReason);
        this.setParamArrayObj(map, prefix + "SourceSet.", this.SourceSet);
        this.setParamArrayObj(map, prefix + "ConflictGroupSet.", this.ConflictGroupSet);

    }
}

