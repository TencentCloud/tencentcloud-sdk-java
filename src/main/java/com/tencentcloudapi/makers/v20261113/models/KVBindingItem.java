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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class KVBindingItem extends AbstractModel {

    /**
    * <p>命名空间 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NamespaceId")
    @Expose
    private String NamespaceId;

    /**
    * <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>项目中绑定此命名空间的变量名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VarName")
    @Expose
    private String VarName;

    /**
     * Get <p>命名空间 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NamespaceId <p>命名空间 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNamespaceId() {
        return this.NamespaceId;
    }

    /**
     * Set <p>命名空间 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NamespaceId <p>命名空间 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNamespaceId(String NamespaceId) {
        this.NamespaceId = NamespaceId;
    }

    /**
     * Get <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectId <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectId <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>项目中绑定此命名空间的变量名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VarName <p>项目中绑定此命名空间的变量名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVarName() {
        return this.VarName;
    }

    /**
     * Set <p>项目中绑定此命名空间的变量名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VarName <p>项目中绑定此命名空间的变量名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVarName(String VarName) {
        this.VarName = VarName;
    }

    public KVBindingItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KVBindingItem(KVBindingItem source) {
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.VarName != null) {
            this.VarName = new String(source.VarName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NamespaceId", this.NamespaceId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "VarName", this.VarName);

    }
}

