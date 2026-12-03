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
package com.tencentcloudapi.mna.v20210119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AddDeviceRequest extends AbstractModel {

    /**
    * <p>新建设备的名称</p>
    */
    @SerializedName("DeviceName")
    @Expose
    private String DeviceName;

    /**
    * <p>新建设备的备注</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>新建设备的base64密钥字符串，非必选，如果不填写则由系统自动生成</p>
    */
    @SerializedName("DataKey")
    @Expose
    private String DataKey;

    /**
    * <p>是否设置预置密钥。<br>true：设置预置密钥；<br>false：不设置预置密钥。</p>
    */
    @SerializedName("Encrypted")
    @Expose
    private Boolean Encrypted;

    /**
    * <p>接入环境。0：公有云网关；1：自有网关；2：公有云网关和自有网关。不填默认公有云网关。<br>具体含义：<br>公有云网关：即该设备只能接入公有云网关（就近接入）<br>自有网关：即该设备只能接入已经注册上线的自有网关（就近接入或固定ip接入）<br>公有云网关和自有网关：即该设备同时可以接入公有云网关和已经注册上线的自有网关（就近接入或固定ip接入）</p>
    */
    @SerializedName("AccessScope")
    @Expose
    private Long AccessScope;

    /**
    * <p>license付费方式：<br>0，月度授权<br>1，永久授权<br>若不传则默认为月度授权，永久授权设备需要调用OrderPerLicense接口支付授权费，否则设备无法使用</p>
    */
    @SerializedName("LicensePayMode")
    @Expose
    private Long LicensePayMode;

    /**
    * <p>设备分组名称，非必选，预留参数，需要分组时传入GroupId</p>
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
    * <p>设备分组ID，非必选，如果不填写则默认设备无分组</p>
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

    /**
    * <p>设备无流量包处理方式，0: 按量付费，1: 截断加速</p>
    */
    @SerializedName("FlowTrunc")
    @Expose
    private Long FlowTrunc;

    /**
     * Get <p>新建设备的名称</p> 
     * @return DeviceName <p>新建设备的名称</p>
     */
    public String getDeviceName() {
        return this.DeviceName;
    }

    /**
     * Set <p>新建设备的名称</p>
     * @param DeviceName <p>新建设备的名称</p>
     */
    public void setDeviceName(String DeviceName) {
        this.DeviceName = DeviceName;
    }

    /**
     * Get <p>新建设备的备注</p> 
     * @return Remark <p>新建设备的备注</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>新建设备的备注</p>
     * @param Remark <p>新建设备的备注</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>新建设备的base64密钥字符串，非必选，如果不填写则由系统自动生成</p> 
     * @return DataKey <p>新建设备的base64密钥字符串，非必选，如果不填写则由系统自动生成</p>
     */
    public String getDataKey() {
        return this.DataKey;
    }

    /**
     * Set <p>新建设备的base64密钥字符串，非必选，如果不填写则由系统自动生成</p>
     * @param DataKey <p>新建设备的base64密钥字符串，非必选，如果不填写则由系统自动生成</p>
     */
    public void setDataKey(String DataKey) {
        this.DataKey = DataKey;
    }

    /**
     * Get <p>是否设置预置密钥。<br>true：设置预置密钥；<br>false：不设置预置密钥。</p> 
     * @return Encrypted <p>是否设置预置密钥。<br>true：设置预置密钥；<br>false：不设置预置密钥。</p>
     */
    public Boolean getEncrypted() {
        return this.Encrypted;
    }

    /**
     * Set <p>是否设置预置密钥。<br>true：设置预置密钥；<br>false：不设置预置密钥。</p>
     * @param Encrypted <p>是否设置预置密钥。<br>true：设置预置密钥；<br>false：不设置预置密钥。</p>
     */
    public void setEncrypted(Boolean Encrypted) {
        this.Encrypted = Encrypted;
    }

    /**
     * Get <p>接入环境。0：公有云网关；1：自有网关；2：公有云网关和自有网关。不填默认公有云网关。<br>具体含义：<br>公有云网关：即该设备只能接入公有云网关（就近接入）<br>自有网关：即该设备只能接入已经注册上线的自有网关（就近接入或固定ip接入）<br>公有云网关和自有网关：即该设备同时可以接入公有云网关和已经注册上线的自有网关（就近接入或固定ip接入）</p> 
     * @return AccessScope <p>接入环境。0：公有云网关；1：自有网关；2：公有云网关和自有网关。不填默认公有云网关。<br>具体含义：<br>公有云网关：即该设备只能接入公有云网关（就近接入）<br>自有网关：即该设备只能接入已经注册上线的自有网关（就近接入或固定ip接入）<br>公有云网关和自有网关：即该设备同时可以接入公有云网关和已经注册上线的自有网关（就近接入或固定ip接入）</p>
     */
    public Long getAccessScope() {
        return this.AccessScope;
    }

    /**
     * Set <p>接入环境。0：公有云网关；1：自有网关；2：公有云网关和自有网关。不填默认公有云网关。<br>具体含义：<br>公有云网关：即该设备只能接入公有云网关（就近接入）<br>自有网关：即该设备只能接入已经注册上线的自有网关（就近接入或固定ip接入）<br>公有云网关和自有网关：即该设备同时可以接入公有云网关和已经注册上线的自有网关（就近接入或固定ip接入）</p>
     * @param AccessScope <p>接入环境。0：公有云网关；1：自有网关；2：公有云网关和自有网关。不填默认公有云网关。<br>具体含义：<br>公有云网关：即该设备只能接入公有云网关（就近接入）<br>自有网关：即该设备只能接入已经注册上线的自有网关（就近接入或固定ip接入）<br>公有云网关和自有网关：即该设备同时可以接入公有云网关和已经注册上线的自有网关（就近接入或固定ip接入）</p>
     */
    public void setAccessScope(Long AccessScope) {
        this.AccessScope = AccessScope;
    }

    /**
     * Get <p>license付费方式：<br>0，月度授权<br>1，永久授权<br>若不传则默认为月度授权，永久授权设备需要调用OrderPerLicense接口支付授权费，否则设备无法使用</p> 
     * @return LicensePayMode <p>license付费方式：<br>0，月度授权<br>1，永久授权<br>若不传则默认为月度授权，永久授权设备需要调用OrderPerLicense接口支付授权费，否则设备无法使用</p>
     */
    public Long getLicensePayMode() {
        return this.LicensePayMode;
    }

    /**
     * Set <p>license付费方式：<br>0，月度授权<br>1，永久授权<br>若不传则默认为月度授权，永久授权设备需要调用OrderPerLicense接口支付授权费，否则设备无法使用</p>
     * @param LicensePayMode <p>license付费方式：<br>0，月度授权<br>1，永久授权<br>若不传则默认为月度授权，永久授权设备需要调用OrderPerLicense接口支付授权费，否则设备无法使用</p>
     */
    public void setLicensePayMode(Long LicensePayMode) {
        this.LicensePayMode = LicensePayMode;
    }

    /**
     * Get <p>设备分组名称，非必选，预留参数，需要分组时传入GroupId</p> 
     * @return GroupName <p>设备分组名称，非必选，预留参数，需要分组时传入GroupId</p>
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set <p>设备分组名称，非必选，预留参数，需要分组时传入GroupId</p>
     * @param GroupName <p>设备分组名称，非必选，预留参数，需要分组时传入GroupId</p>
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * Get <p>设备分组ID，非必选，如果不填写则默认设备无分组</p> 
     * @return GroupId <p>设备分组ID，非必选，如果不填写则默认设备无分组</p>
     */
    public String getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>设备分组ID，非必选，如果不填写则默认设备无分组</p>
     * @param GroupId <p>设备分组ID，非必选，如果不填写则默认设备无分组</p>
     */
    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }

    /**
     * Get <p>设备无流量包处理方式，0: 按量付费，1: 截断加速</p> 
     * @return FlowTrunc <p>设备无流量包处理方式，0: 按量付费，1: 截断加速</p>
     */
    public Long getFlowTrunc() {
        return this.FlowTrunc;
    }

    /**
     * Set <p>设备无流量包处理方式，0: 按量付费，1: 截断加速</p>
     * @param FlowTrunc <p>设备无流量包处理方式，0: 按量付费，1: 截断加速</p>
     */
    public void setFlowTrunc(Long FlowTrunc) {
        this.FlowTrunc = FlowTrunc;
    }

    public AddDeviceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddDeviceRequest(AddDeviceRequest source) {
        if (source.DeviceName != null) {
            this.DeviceName = new String(source.DeviceName);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.DataKey != null) {
            this.DataKey = new String(source.DataKey);
        }
        if (source.Encrypted != null) {
            this.Encrypted = new Boolean(source.Encrypted);
        }
        if (source.AccessScope != null) {
            this.AccessScope = new Long(source.AccessScope);
        }
        if (source.LicensePayMode != null) {
            this.LicensePayMode = new Long(source.LicensePayMode);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
        }
        if (source.FlowTrunc != null) {
            this.FlowTrunc = new Long(source.FlowTrunc);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DeviceName", this.DeviceName);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "DataKey", this.DataKey);
        this.setParamSimple(map, prefix + "Encrypted", this.Encrypted);
        this.setParamSimple(map, prefix + "AccessScope", this.AccessScope);
        this.setParamSimple(map, prefix + "LicensePayMode", this.LicensePayMode);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamSimple(map, prefix + "FlowTrunc", this.FlowTrunc);

    }
}

