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
package com.tencentcloudapi.sqlserver.v20180328.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyDBInstanceSSLRequest extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>操作类型。enable-开启SSL，disable-关闭SSL，renew-更新证书有效期</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>操作设置。0-立即执行，1- 维护时间内执行，默认取值0。</p>
    */
    @SerializedName("WaitSwitch")
    @Expose
    private Long WaitSwitch;

    /**
    * <p>是否被KMS加密保护，0-表示否，1表示被KMS保护，默认取值0</p>
    */
    @SerializedName("IsKMS")
    @Expose
    private Long IsKMS;

    /**
    * <p>IsKMS为1时必填</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>IsKMS为1时必填</p>
    */
    @SerializedName("KeyRegion")
    @Expose
    private String KeyRegion;

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>操作类型。enable-开启SSL，disable-关闭SSL，renew-更新证书有效期</p> 
     * @return Type <p>操作类型。enable-开启SSL，disable-关闭SSL，renew-更新证书有效期</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>操作类型。enable-开启SSL，disable-关闭SSL，renew-更新证书有效期</p>
     * @param Type <p>操作类型。enable-开启SSL，disable-关闭SSL，renew-更新证书有效期</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>操作设置。0-立即执行，1- 维护时间内执行，默认取值0。</p> 
     * @return WaitSwitch <p>操作设置。0-立即执行，1- 维护时间内执行，默认取值0。</p>
     */
    public Long getWaitSwitch() {
        return this.WaitSwitch;
    }

    /**
     * Set <p>操作设置。0-立即执行，1- 维护时间内执行，默认取值0。</p>
     * @param WaitSwitch <p>操作设置。0-立即执行，1- 维护时间内执行，默认取值0。</p>
     */
    public void setWaitSwitch(Long WaitSwitch) {
        this.WaitSwitch = WaitSwitch;
    }

    /**
     * Get <p>是否被KMS加密保护，0-表示否，1表示被KMS保护，默认取值0</p> 
     * @return IsKMS <p>是否被KMS加密保护，0-表示否，1表示被KMS保护，默认取值0</p>
     */
    public Long getIsKMS() {
        return this.IsKMS;
    }

    /**
     * Set <p>是否被KMS加密保护，0-表示否，1表示被KMS保护，默认取值0</p>
     * @param IsKMS <p>是否被KMS加密保护，0-表示否，1表示被KMS保护，默认取值0</p>
     */
    public void setIsKMS(Long IsKMS) {
        this.IsKMS = IsKMS;
    }

    /**
     * Get <p>IsKMS为1时必填</p> 
     * @return KeyId <p>IsKMS为1时必填</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>IsKMS为1时必填</p>
     * @param KeyId <p>IsKMS为1时必填</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>IsKMS为1时必填</p> 
     * @return KeyRegion <p>IsKMS为1时必填</p>
     */
    public String getKeyRegion() {
        return this.KeyRegion;
    }

    /**
     * Set <p>IsKMS为1时必填</p>
     * @param KeyRegion <p>IsKMS为1时必填</p>
     */
    public void setKeyRegion(String KeyRegion) {
        this.KeyRegion = KeyRegion;
    }

    public ModifyDBInstanceSSLRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyDBInstanceSSLRequest(ModifyDBInstanceSSLRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.WaitSwitch != null) {
            this.WaitSwitch = new Long(source.WaitSwitch);
        }
        if (source.IsKMS != null) {
            this.IsKMS = new Long(source.IsKMS);
        }
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.KeyRegion != null) {
            this.KeyRegion = new String(source.KeyRegion);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "WaitSwitch", this.WaitSwitch);
        this.setParamSimple(map, prefix + "IsKMS", this.IsKMS);
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "KeyRegion", this.KeyRegion);

    }
}

