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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CFSCerts extends AbstractModel {

    /**
    * <p>访问凭证ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CertId")
    @Expose
    private String CertId;

    /**
    * <p>访问凭证描述</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CertDesc")
    @Expose
    private String CertDesc;

    /**
    * <p>访问凭证状态:<br>Activating<br>Activated<br>Deactivating<br>Deactivated<br>Deleting<br>Deleted<br>Unknown</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>访问凭证创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OperatorUin")
    @Expose
    private String OperatorUin;

    /**
    * <p>访问凭证Hash</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CertHash")
    @Expose
    private String CertHash;

    /**
    * <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>访问凭证绑定的文件系统列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BindFileSystems")
    @Expose
    private CFSCertBindFileSystems [] BindFileSystems;

    /**
    * <p>访问凭证类型</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
     * Get <p>访问凭证ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CertId <p>访问凭证ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCertId() {
        return this.CertId;
    }

    /**
     * Set <p>访问凭证ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CertId <p>访问凭证ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCertId(String CertId) {
        this.CertId = CertId;
    }

    /**
     * Get <p>访问凭证描述</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CertDesc <p>访问凭证描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCertDesc() {
        return this.CertDesc;
    }

    /**
     * Set <p>访问凭证描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CertDesc <p>访问凭证描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCertDesc(String CertDesc) {
        this.CertDesc = CertDesc;
    }

    /**
     * Get <p>访问凭证状态:<br>Activating<br>Activated<br>Deactivating<br>Deactivated<br>Deleting<br>Deleted<br>Unknown</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>访问凭证状态:<br>Activating<br>Activated<br>Deactivating<br>Deactivated<br>Deleting<br>Deleted<br>Unknown</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>访问凭证状态:<br>Activating<br>Activated<br>Deactivating<br>Deactivated<br>Deleting<br>Deleted<br>Unknown</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>访问凭证状态:<br>Activating<br>Activated<br>Deactivating<br>Deactivated<br>Deleting<br>Deleted<br>Unknown</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>访问凭证创建人</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OperatorUin <p>访问凭证创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOperatorUin() {
        return this.OperatorUin;
    }

    /**
     * Set <p>访问凭证创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OperatorUin <p>访问凭证创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOperatorUin(String OperatorUin) {
        this.OperatorUin = OperatorUin;
    }

    /**
     * Get <p>访问凭证Hash</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CertHash <p>访问凭证Hash</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCertHash() {
        return this.CertHash;
    }

    /**
     * Set <p>访问凭证Hash</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CertHash <p>访问凭证Hash</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCertHash(String CertHash) {
        this.CertHash = CertHash;
    }

    /**
     * Get <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateTime <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateTime <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>访问凭证绑定的文件系统列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BindFileSystems <p>访问凭证绑定的文件系统列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CFSCertBindFileSystems [] getBindFileSystems() {
        return this.BindFileSystems;
    }

    /**
     * Set <p>访问凭证绑定的文件系统列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BindFileSystems <p>访问凭证绑定的文件系统列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBindFileSystems(CFSCertBindFileSystems [] BindFileSystems) {
        this.BindFileSystems = BindFileSystems;
    }

    /**
     * Get <p>访问凭证类型</p> 
     * @return Type <p>访问凭证类型</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>访问凭证类型</p>
     * @param Type <p>访问凭证类型</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    public CFSCerts() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CFSCerts(CFSCerts source) {
        if (source.CertId != null) {
            this.CertId = new String(source.CertId);
        }
        if (source.CertDesc != null) {
            this.CertDesc = new String(source.CertDesc);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.OperatorUin != null) {
            this.OperatorUin = new String(source.OperatorUin);
        }
        if (source.CertHash != null) {
            this.CertHash = new String(source.CertHash);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.BindFileSystems != null) {
            this.BindFileSystems = new CFSCertBindFileSystems[source.BindFileSystems.length];
            for (int i = 0; i < source.BindFileSystems.length; i++) {
                this.BindFileSystems[i] = new CFSCertBindFileSystems(source.BindFileSystems[i]);
            }
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CertId", this.CertId);
        this.setParamSimple(map, prefix + "CertDesc", this.CertDesc);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "OperatorUin", this.OperatorUin);
        this.setParamSimple(map, prefix + "CertHash", this.CertHash);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamArrayObj(map, prefix + "BindFileSystems.", this.BindFileSystems);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

