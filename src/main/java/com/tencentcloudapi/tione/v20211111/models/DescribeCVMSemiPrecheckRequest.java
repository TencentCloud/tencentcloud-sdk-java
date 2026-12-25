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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCVMSemiPrecheckRequest extends AbstractModel {

    /**
    * 需要检查的CVM节点ID
    */
    @SerializedName("CVMInstanceIds")
    @Expose
    private String [] CVMInstanceIds;

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 资源组ID
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * 计费类型，当前无用
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
     * Get 需要检查的CVM节点ID 
     * @return CVMInstanceIds 需要检查的CVM节点ID
     */
    public String [] getCVMInstanceIds() {
        return this.CVMInstanceIds;
    }

    /**
     * Set 需要检查的CVM节点ID
     * @param CVMInstanceIds 需要检查的CVM节点ID
     */
    public void setCVMInstanceIds(String [] CVMInstanceIds) {
        this.CVMInstanceIds = CVMInstanceIds;
    }

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 资源组ID 
     * @return ResourceGroupId 资源组ID
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set 资源组ID
     * @param ResourceGroupId 资源组ID
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get 计费类型，当前无用 
     * @return ChargeType 计费类型，当前无用
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set 计费类型，当前无用
     * @param ChargeType 计费类型，当前无用
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    public DescribeCVMSemiPrecheckRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCVMSemiPrecheckRequest(DescribeCVMSemiPrecheckRequest source) {
        if (source.CVMInstanceIds != null) {
            this.CVMInstanceIds = new String[source.CVMInstanceIds.length];
            for (int i = 0; i < source.CVMInstanceIds.length; i++) {
                this.CVMInstanceIds[i] = new String(source.CVMInstanceIds[i]);
            }
        }
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.ChargeType != null) {
            this.ChargeType = new String(source.ChargeType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "CVMInstanceIds.", this.CVMInstanceIds);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);

    }
}

