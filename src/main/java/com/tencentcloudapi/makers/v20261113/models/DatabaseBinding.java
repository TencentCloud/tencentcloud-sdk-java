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

public class DatabaseBinding extends AbstractModel {

    /**
    * <p>绑定记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BindingId")
    @Expose
    private String BindingId;

    /**
    * <p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>绑定时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedOn")
    @Expose
    private String CreatedOn;

    /**
     * Get <p>绑定记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BindingId <p>绑定记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBindingId() {
        return this.BindingId;
    }

    /**
     * Set <p>绑定记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BindingId <p>绑定记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBindingId(String BindingId) {
        this.BindingId = BindingId;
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
     * Get <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Alias <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Alias <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>绑定时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreatedOn <p>绑定时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreatedOn() {
        return this.CreatedOn;
    }

    /**
     * Set <p>绑定时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreatedOn <p>绑定时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreatedOn(String CreatedOn) {
        this.CreatedOn = CreatedOn;
    }

    public DatabaseBinding() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DatabaseBinding(DatabaseBinding source) {
        if (source.BindingId != null) {
            this.BindingId = new String(source.BindingId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.CreatedOn != null) {
            this.CreatedOn = new String(source.CreatedOn);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BindingId", this.BindingId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "CreatedOn", this.CreatedOn);

    }
}

