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

public class VulFixSnapshotPreCheckItem extends AbstractModel {

    /**
    * 主机实例ID
参数格式：形如lhins-xxxxxxxx
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * 主机名称
    */
    @SerializedName("MachineName")
    @Expose
    private String MachineName;

    /**
    * 主机地域
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * 快照异常原因码
枚举值：
SNAPSHOT_QUOTA_EXHAUSTED：快照配额已用满
SNAPSHOT_QUOTA_INSUFFICIENT：剩余配额不足以覆盖本次任务
SNAPSHOT_BUNDLE_NOT_SUPPORTED：当前实例套餐不支持创建快照
SNAPSHOT_CHECK_FAILED：快照可用性检查失败
    */
    @SerializedName("ReasonCode")
    @Expose
    private String ReasonCode;

    /**
    * 快照异常原因描述
    */
    @SerializedName("ReasonMessage")
    @Expose
    private String ReasonMessage;

    /**
     * Get 主机实例ID
参数格式：形如lhins-xxxxxxxx 
     * @return InstanceId 主机实例ID
参数格式：形如lhins-xxxxxxxx
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set 主机实例ID
参数格式：形如lhins-xxxxxxxx
     * @param InstanceId 主机实例ID
参数格式：形如lhins-xxxxxxxx
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get 主机名称 
     * @return MachineName 主机名称
     */
    public String getMachineName() {
        return this.MachineName;
    }

    /**
     * Set 主机名称
     * @param MachineName 主机名称
     */
    public void setMachineName(String MachineName) {
        this.MachineName = MachineName;
    }

    /**
     * Get 主机地域 
     * @return Region 主机地域
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set 主机地域
     * @param Region 主机地域
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get 快照异常原因码
枚举值：
SNAPSHOT_QUOTA_EXHAUSTED：快照配额已用满
SNAPSHOT_QUOTA_INSUFFICIENT：剩余配额不足以覆盖本次任务
SNAPSHOT_BUNDLE_NOT_SUPPORTED：当前实例套餐不支持创建快照
SNAPSHOT_CHECK_FAILED：快照可用性检查失败 
     * @return ReasonCode 快照异常原因码
枚举值：
SNAPSHOT_QUOTA_EXHAUSTED：快照配额已用满
SNAPSHOT_QUOTA_INSUFFICIENT：剩余配额不足以覆盖本次任务
SNAPSHOT_BUNDLE_NOT_SUPPORTED：当前实例套餐不支持创建快照
SNAPSHOT_CHECK_FAILED：快照可用性检查失败
     */
    public String getReasonCode() {
        return this.ReasonCode;
    }

    /**
     * Set 快照异常原因码
枚举值：
SNAPSHOT_QUOTA_EXHAUSTED：快照配额已用满
SNAPSHOT_QUOTA_INSUFFICIENT：剩余配额不足以覆盖本次任务
SNAPSHOT_BUNDLE_NOT_SUPPORTED：当前实例套餐不支持创建快照
SNAPSHOT_CHECK_FAILED：快照可用性检查失败
     * @param ReasonCode 快照异常原因码
枚举值：
SNAPSHOT_QUOTA_EXHAUSTED：快照配额已用满
SNAPSHOT_QUOTA_INSUFFICIENT：剩余配额不足以覆盖本次任务
SNAPSHOT_BUNDLE_NOT_SUPPORTED：当前实例套餐不支持创建快照
SNAPSHOT_CHECK_FAILED：快照可用性检查失败
     */
    public void setReasonCode(String ReasonCode) {
        this.ReasonCode = ReasonCode;
    }

    /**
     * Get 快照异常原因描述 
     * @return ReasonMessage 快照异常原因描述
     */
    public String getReasonMessage() {
        return this.ReasonMessage;
    }

    /**
     * Set 快照异常原因描述
     * @param ReasonMessage 快照异常原因描述
     */
    public void setReasonMessage(String ReasonMessage) {
        this.ReasonMessage = ReasonMessage;
    }

    public VulFixSnapshotPreCheckItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VulFixSnapshotPreCheckItem(VulFixSnapshotPreCheckItem source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.MachineName != null) {
            this.MachineName = new String(source.MachineName);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.ReasonCode != null) {
            this.ReasonCode = new String(source.ReasonCode);
        }
        if (source.ReasonMessage != null) {
            this.ReasonMessage = new String(source.ReasonMessage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "MachineName", this.MachineName);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "ReasonCode", this.ReasonCode);
        this.setParamSimple(map, prefix + "ReasonMessage", this.ReasonMessage);

    }
}

