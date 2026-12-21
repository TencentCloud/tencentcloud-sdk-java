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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class VulFixItem extends AbstractModel {

    /**
    * 需要修复的主机实例ID列表
入参限制：单项最多3000个实例ID
    */
    @SerializedName("InstanceIds")
    @Expose
    private String [] InstanceIds;

    /**
    * 漏洞ID，与KBId二选一
    */
    @SerializedName("VulId")
    @Expose
    private Long VulId;

    /**
    * KB补丁ID，与VulId二选一
    */
    @SerializedName("KBId")
    @Expose
    private Long KBId;

    /**
     * Get 需要修复的主机实例ID列表
入参限制：单项最多3000个实例ID 
     * @return InstanceIds 需要修复的主机实例ID列表
入参限制：单项最多3000个实例ID
     */
    public String [] getInstanceIds() {
        return this.InstanceIds;
    }

    /**
     * Set 需要修复的主机实例ID列表
入参限制：单项最多3000个实例ID
     * @param InstanceIds 需要修复的主机实例ID列表
入参限制：单项最多3000个实例ID
     */
    public void setInstanceIds(String [] InstanceIds) {
        this.InstanceIds = InstanceIds;
    }

    /**
     * Get 漏洞ID，与KBId二选一 
     * @return VulId 漏洞ID，与KBId二选一
     */
    public Long getVulId() {
        return this.VulId;
    }

    /**
     * Set 漏洞ID，与KBId二选一
     * @param VulId 漏洞ID，与KBId二选一
     */
    public void setVulId(Long VulId) {
        this.VulId = VulId;
    }

    /**
     * Get KB补丁ID，与VulId二选一 
     * @return KBId KB补丁ID，与VulId二选一
     */
    public Long getKBId() {
        return this.KBId;
    }

    /**
     * Set KB补丁ID，与VulId二选一
     * @param KBId KB补丁ID，与VulId二选一
     */
    public void setKBId(Long KBId) {
        this.KBId = KBId;
    }

    public VulFixItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VulFixItem(VulFixItem source) {
        if (source.InstanceIds != null) {
            this.InstanceIds = new String[source.InstanceIds.length];
            for (int i = 0; i < source.InstanceIds.length; i++) {
                this.InstanceIds[i] = new String(source.InstanceIds[i]);
            }
        }
        if (source.VulId != null) {
            this.VulId = new Long(source.VulId);
        }
        if (source.KBId != null) {
            this.KBId = new Long(source.KBId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "InstanceIds.", this.InstanceIds);
        this.setParamSimple(map, prefix + "VulId", this.VulId);
        this.setParamSimple(map, prefix + "KBId", this.KBId);

    }
}

