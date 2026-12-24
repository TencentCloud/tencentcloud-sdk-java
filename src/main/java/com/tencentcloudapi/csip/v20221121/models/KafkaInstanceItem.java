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

public class KafkaInstanceItem extends AbstractModel {

    /**
    * CKafka 实例 ID
    */
    @SerializedName("Instance")
    @Expose
    private String Instance;

    /**
    * CKafka 实例名称
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * CKafka 实例所在地域 ID，例如 ap-guangzhou
    */
    @SerializedName("RegionId")
    @Expose
    private String RegionId;

    /**
     * Get CKafka 实例 ID 
     * @return Instance CKafka 实例 ID
     */
    public String getInstance() {
        return this.Instance;
    }

    /**
     * Set CKafka 实例 ID
     * @param Instance CKafka 实例 ID
     */
    public void setInstance(String Instance) {
        this.Instance = Instance;
    }

    /**
     * Get CKafka 实例名称 
     * @return InstanceName CKafka 实例名称
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set CKafka 实例名称
     * @param InstanceName CKafka 实例名称
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get CKafka 实例所在地域 ID，例如 ap-guangzhou 
     * @return RegionId CKafka 实例所在地域 ID，例如 ap-guangzhou
     */
    public String getRegionId() {
        return this.RegionId;
    }

    /**
     * Set CKafka 实例所在地域 ID，例如 ap-guangzhou
     * @param RegionId CKafka 实例所在地域 ID，例如 ap-guangzhou
     */
    public void setRegionId(String RegionId) {
        this.RegionId = RegionId;
    }

    public KafkaInstanceItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KafkaInstanceItem(KafkaInstanceItem source) {
        if (source.Instance != null) {
            this.Instance = new String(source.Instance);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.RegionId != null) {
            this.RegionId = new String(source.RegionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Instance", this.Instance);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "RegionId", this.RegionId);

    }
}

