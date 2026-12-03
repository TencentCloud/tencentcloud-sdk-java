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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CatalogAutoCollectConfig extends AbstractModel {

    /**
    * 计算资源ID，必填；目录落库后由采集编排校验，资源可用性及网络等由采集流程校验。
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * 采集调度配置，必填；复用现有 MetaCollectTriggerConfig，目录落库后由既有采集校验。
    */
    @SerializedName("TriggerConfig")
    @Expose
    private MetaCollectTriggerConfig TriggerConfig;

    /**
     * Get 计算资源ID，必填；目录落库后由采集编排校验，资源可用性及网络等由采集流程校验。 
     * @return ResourceGroupId 计算资源ID，必填；目录落库后由采集编排校验，资源可用性及网络等由采集流程校验。
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set 计算资源ID，必填；目录落库后由采集编排校验，资源可用性及网络等由采集流程校验。
     * @param ResourceGroupId 计算资源ID，必填；目录落库后由采集编排校验，资源可用性及网络等由采集流程校验。
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get 采集调度配置，必填；复用现有 MetaCollectTriggerConfig，目录落库后由既有采集校验。 
     * @return TriggerConfig 采集调度配置，必填；复用现有 MetaCollectTriggerConfig，目录落库后由既有采集校验。
     */
    public MetaCollectTriggerConfig getTriggerConfig() {
        return this.TriggerConfig;
    }

    /**
     * Set 采集调度配置，必填；复用现有 MetaCollectTriggerConfig，目录落库后由既有采集校验。
     * @param TriggerConfig 采集调度配置，必填；复用现有 MetaCollectTriggerConfig，目录落库后由既有采集校验。
     */
    public void setTriggerConfig(MetaCollectTriggerConfig TriggerConfig) {
        this.TriggerConfig = TriggerConfig;
    }

    public CatalogAutoCollectConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CatalogAutoCollectConfig(CatalogAutoCollectConfig source) {
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.TriggerConfig != null) {
            this.TriggerConfig = new MetaCollectTriggerConfig(source.TriggerConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamObj(map, prefix + "TriggerConfig.", this.TriggerConfig);

    }
}

