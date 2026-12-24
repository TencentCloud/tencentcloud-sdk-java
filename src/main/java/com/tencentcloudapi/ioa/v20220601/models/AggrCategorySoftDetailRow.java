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
package com.tencentcloudapi.ioa.v20220601.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AggrCategorySoftDetailRow extends AbstractModel {

    /**
    * <p>软件列表行序号（从 0 开始递增）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ID")
    @Expose
    private Long ID;

    /**
    * <p>软件名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>盗版风险</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PiracyRisk")
    @Expose
    private Long PiracyRisk;

    /**
    * <p>系统平台</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OsType")
    @Expose
    private Long OsType;

    /**
    * <p>企业名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CorpName")
    @Expose
    private String CorpName;

    /**
    * <p>安装设备数量(只支持32位)</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstalledDeviceNum")
    @Expose
    private Long InstalledDeviceNum;

    /**
    * <p>盗版安装设备数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PiracyInstalledDeviceNum")
    @Expose
    private Long PiracyInstalledDeviceNum;

    /**
    * <p>已安装用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstalledUserNum")
    @Expose
    private Long InstalledUserNum;

    /**
    * <p>盗版软件用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PiracyInstalledUserNum")
    @Expose
    private Long PiracyInstalledUserNum;

    /**
    * <p>授权总数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AuthNum")
    @Expose
    private Long AuthNum;

    /**
    * <p>正版率</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GenuineRate")
    @Expose
    private Float GenuineRate;

    /**
    * <p>有新版本可升级的设备数量</p>
    */
    @SerializedName("UpgradableDeviceNum")
    @Expose
    private Long UpgradableDeviceNum;

    /**
    * <p>有新版本可升级的设备数量（下线废弃）</p>
    */
    @SerializedName("UpgradeDeviceNum")
    @Expose
    private Long UpgradeDeviceNum;

    /**
     * Get <p>软件列表行序号（从 0 开始递增）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ID <p>软件列表行序号（从 0 开始递增）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getID() {
        return this.ID;
    }

    /**
     * Set <p>软件列表行序号（从 0 开始递增）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ID <p>软件列表行序号（从 0 开始递增）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setID(Long ID) {
        this.ID = ID;
    }

    /**
     * Get <p>软件名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>软件名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>软件名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>软件名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>盗版风险</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PiracyRisk <p>盗版风险</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPiracyRisk() {
        return this.PiracyRisk;
    }

    /**
     * Set <p>盗版风险</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PiracyRisk <p>盗版风险</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPiracyRisk(Long PiracyRisk) {
        this.PiracyRisk = PiracyRisk;
    }

    /**
     * Get <p>系统平台</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OsType <p>系统平台</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getOsType() {
        return this.OsType;
    }

    /**
     * Set <p>系统平台</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OsType <p>系统平台</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOsType(Long OsType) {
        this.OsType = OsType;
    }

    /**
     * Get <p>企业名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CorpName <p>企业名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCorpName() {
        return this.CorpName;
    }

    /**
     * Set <p>企业名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CorpName <p>企业名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCorpName(String CorpName) {
        this.CorpName = CorpName;
    }

    /**
     * Get <p>安装设备数量(只支持32位)</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstalledDeviceNum <p>安装设备数量(只支持32位)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getInstalledDeviceNum() {
        return this.InstalledDeviceNum;
    }

    /**
     * Set <p>安装设备数量(只支持32位)</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstalledDeviceNum <p>安装设备数量(只支持32位)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstalledDeviceNum(Long InstalledDeviceNum) {
        this.InstalledDeviceNum = InstalledDeviceNum;
    }

    /**
     * Get <p>盗版安装设备数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PiracyInstalledDeviceNum <p>盗版安装设备数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPiracyInstalledDeviceNum() {
        return this.PiracyInstalledDeviceNum;
    }

    /**
     * Set <p>盗版安装设备数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PiracyInstalledDeviceNum <p>盗版安装设备数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPiracyInstalledDeviceNum(Long PiracyInstalledDeviceNum) {
        this.PiracyInstalledDeviceNum = PiracyInstalledDeviceNum;
    }

    /**
     * Get <p>已安装用户数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstalledUserNum <p>已安装用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getInstalledUserNum() {
        return this.InstalledUserNum;
    }

    /**
     * Set <p>已安装用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstalledUserNum <p>已安装用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstalledUserNum(Long InstalledUserNum) {
        this.InstalledUserNum = InstalledUserNum;
    }

    /**
     * Get <p>盗版软件用户数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PiracyInstalledUserNum <p>盗版软件用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPiracyInstalledUserNum() {
        return this.PiracyInstalledUserNum;
    }

    /**
     * Set <p>盗版软件用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PiracyInstalledUserNum <p>盗版软件用户数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPiracyInstalledUserNum(Long PiracyInstalledUserNum) {
        this.PiracyInstalledUserNum = PiracyInstalledUserNum;
    }

    /**
     * Get <p>授权总数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AuthNum <p>授权总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAuthNum() {
        return this.AuthNum;
    }

    /**
     * Set <p>授权总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AuthNum <p>授权总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAuthNum(Long AuthNum) {
        this.AuthNum = AuthNum;
    }

    /**
     * Get <p>正版率</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GenuineRate <p>正版率</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getGenuineRate() {
        return this.GenuineRate;
    }

    /**
     * Set <p>正版率</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GenuineRate <p>正版率</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGenuineRate(Float GenuineRate) {
        this.GenuineRate = GenuineRate;
    }

    /**
     * Get <p>有新版本可升级的设备数量</p> 
     * @return UpgradableDeviceNum <p>有新版本可升级的设备数量</p>
     */
    public Long getUpgradableDeviceNum() {
        return this.UpgradableDeviceNum;
    }

    /**
     * Set <p>有新版本可升级的设备数量</p>
     * @param UpgradableDeviceNum <p>有新版本可升级的设备数量</p>
     */
    public void setUpgradableDeviceNum(Long UpgradableDeviceNum) {
        this.UpgradableDeviceNum = UpgradableDeviceNum;
    }

    /**
     * Get <p>有新版本可升级的设备数量（下线废弃）</p> 
     * @return UpgradeDeviceNum <p>有新版本可升级的设备数量（下线废弃）</p>
     */
    public Long getUpgradeDeviceNum() {
        return this.UpgradeDeviceNum;
    }

    /**
     * Set <p>有新版本可升级的设备数量（下线废弃）</p>
     * @param UpgradeDeviceNum <p>有新版本可升级的设备数量（下线废弃）</p>
     */
    public void setUpgradeDeviceNum(Long UpgradeDeviceNum) {
        this.UpgradeDeviceNum = UpgradeDeviceNum;
    }

    public AggrCategorySoftDetailRow() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AggrCategorySoftDetailRow(AggrCategorySoftDetailRow source) {
        if (source.ID != null) {
            this.ID = new Long(source.ID);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.PiracyRisk != null) {
            this.PiracyRisk = new Long(source.PiracyRisk);
        }
        if (source.OsType != null) {
            this.OsType = new Long(source.OsType);
        }
        if (source.CorpName != null) {
            this.CorpName = new String(source.CorpName);
        }
        if (source.InstalledDeviceNum != null) {
            this.InstalledDeviceNum = new Long(source.InstalledDeviceNum);
        }
        if (source.PiracyInstalledDeviceNum != null) {
            this.PiracyInstalledDeviceNum = new Long(source.PiracyInstalledDeviceNum);
        }
        if (source.InstalledUserNum != null) {
            this.InstalledUserNum = new Long(source.InstalledUserNum);
        }
        if (source.PiracyInstalledUserNum != null) {
            this.PiracyInstalledUserNum = new Long(source.PiracyInstalledUserNum);
        }
        if (source.AuthNum != null) {
            this.AuthNum = new Long(source.AuthNum);
        }
        if (source.GenuineRate != null) {
            this.GenuineRate = new Float(source.GenuineRate);
        }
        if (source.UpgradableDeviceNum != null) {
            this.UpgradableDeviceNum = new Long(source.UpgradableDeviceNum);
        }
        if (source.UpgradeDeviceNum != null) {
            this.UpgradeDeviceNum = new Long(source.UpgradeDeviceNum);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "PiracyRisk", this.PiracyRisk);
        this.setParamSimple(map, prefix + "OsType", this.OsType);
        this.setParamSimple(map, prefix + "CorpName", this.CorpName);
        this.setParamSimple(map, prefix + "InstalledDeviceNum", this.InstalledDeviceNum);
        this.setParamSimple(map, prefix + "PiracyInstalledDeviceNum", this.PiracyInstalledDeviceNum);
        this.setParamSimple(map, prefix + "InstalledUserNum", this.InstalledUserNum);
        this.setParamSimple(map, prefix + "PiracyInstalledUserNum", this.PiracyInstalledUserNum);
        this.setParamSimple(map, prefix + "AuthNum", this.AuthNum);
        this.setParamSimple(map, prefix + "GenuineRate", this.GenuineRate);
        this.setParamSimple(map, prefix + "UpgradableDeviceNum", this.UpgradableDeviceNum);
        this.setParamSimple(map, prefix + "UpgradeDeviceNum", this.UpgradeDeviceNum);

    }
}

