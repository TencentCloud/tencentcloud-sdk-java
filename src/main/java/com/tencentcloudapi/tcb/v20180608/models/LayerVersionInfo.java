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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LayerVersionInfo extends AbstractModel {

    /**
    * <p>适用的运行时列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CompatibleRuntimes")
    @Expose
    private String [] CompatibleRuntimes;

    /**
    * <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AddTime")
    @Expose
    private String AddTime;

    /**
    * <p>版本描述</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>许可证信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LicenseInfo")
    @Expose
    private String LicenseInfo;

    /**
    * <p>版本号（整数）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LayerVersion")
    @Expose
    private Long LayerVersion;

    /**
    * <p>层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LayerName")
    @Expose
    private String LayerName;

    /**
    * <p>状态（如 &quot;Active&quot;）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Stamp 字段</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Stamp")
    @Expose
    private String Stamp;

    /**
    * <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
     * Get <p>适用的运行时列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CompatibleRuntimes <p>适用的运行时列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getCompatibleRuntimes() {
        return this.CompatibleRuntimes;
    }

    /**
     * Set <p>适用的运行时列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CompatibleRuntimes <p>适用的运行时列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCompatibleRuntimes(String [] CompatibleRuntimes) {
        this.CompatibleRuntimes = CompatibleRuntimes;
    }

    /**
     * Get <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AddTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAddTime() {
        return this.AddTime;
    }

    /**
     * Set <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AddTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAddTime(String AddTime) {
        this.AddTime = AddTime;
    }

    /**
     * Get <p>版本描述</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Description <p>版本描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>版本描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Description <p>版本描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>许可证信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LicenseInfo <p>许可证信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLicenseInfo() {
        return this.LicenseInfo;
    }

    /**
     * Set <p>许可证信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LicenseInfo <p>许可证信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLicenseInfo(String LicenseInfo) {
        this.LicenseInfo = LicenseInfo;
    }

    /**
     * Get <p>版本号（整数）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LayerVersion <p>版本号（整数）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getLayerVersion() {
        return this.LayerVersion;
    }

    /**
     * Set <p>版本号（整数）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LayerVersion <p>版本号（整数）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLayerVersion(Long LayerVersion) {
        this.LayerVersion = LayerVersion;
    }

    /**
     * Get <p>层名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LayerName <p>层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLayerName() {
        return this.LayerName;
    }

    /**
     * Set <p>层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LayerName <p>层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLayerName(String LayerName) {
        this.LayerName = LayerName;
    }

    /**
     * Get <p>状态（如 &quot;Active&quot;）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>状态（如 &quot;Active&quot;）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态（如 &quot;Active&quot;）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>状态（如 &quot;Active&quot;）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Stamp 字段</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Stamp <p>Stamp 字段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStamp() {
        return this.Stamp;
    }

    /**
     * Set <p>Stamp 字段</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Stamp <p>Stamp 字段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStamp(String Stamp) {
        this.Stamp = Stamp;
    }

    /**
     * Get <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    public LayerVersionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LayerVersionInfo(LayerVersionInfo source) {
        if (source.CompatibleRuntimes != null) {
            this.CompatibleRuntimes = new String[source.CompatibleRuntimes.length];
            for (int i = 0; i < source.CompatibleRuntimes.length; i++) {
                this.CompatibleRuntimes[i] = new String(source.CompatibleRuntimes[i]);
            }
        }
        if (source.AddTime != null) {
            this.AddTime = new String(source.AddTime);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.LicenseInfo != null) {
            this.LicenseInfo = new String(source.LicenseInfo);
        }
        if (source.LayerVersion != null) {
            this.LayerVersion = new Long(source.LayerVersion);
        }
        if (source.LayerName != null) {
            this.LayerName = new String(source.LayerName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Stamp != null) {
            this.Stamp = new String(source.Stamp);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "CompatibleRuntimes.", this.CompatibleRuntimes);
        this.setParamSimple(map, prefix + "AddTime", this.AddTime);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "LicenseInfo", this.LicenseInfo);
        this.setParamSimple(map, prefix + "LayerVersion", this.LayerVersion);
        this.setParamSimple(map, prefix + "LayerName", this.LayerName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Stamp", this.Stamp);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

