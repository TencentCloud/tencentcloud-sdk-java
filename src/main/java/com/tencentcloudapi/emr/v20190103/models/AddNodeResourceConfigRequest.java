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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AddNodeResourceConfigRequest extends AbstractModel {

    /**
    * <p>集群实例Id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>节点类型 CORE TASK ROUTER</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>资源详情</p>
    */
    @SerializedName("ResourceConfig")
    @Expose
    private Resource ResourceConfig;

    /**
    * <p>付费模式</p>
    */
    @SerializedName("PayMode")
    @Expose
    private Long PayMode;

    /**
    * <p>是否默认配置,DEFAULT,BACKUP,不填默认不是默认配置</p>
    */
    @SerializedName("IsDefault")
    @Expose
    private String IsDefault;

    /**
    * <p>地域ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private Long ZoneId;

    /**
    * <p>添加多个规格时，第1个规格详情在ResourceConfig参数，第2-n个在MultipleResourceConfig参数</p>
    */
    @SerializedName("MultipleResourceConfig")
    @Expose
    private Resource [] MultipleResourceConfig;

    /**
    * <p>类型为ComputeResource和EMR以及默认，默认为EMR</p>
    */
    @SerializedName("ResourceBaseType")
    @Expose
    private String ResourceBaseType;

    /**
    * <p>计算资源id</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>硬件类型</p>
    */
    @SerializedName("HardwareResourceType")
    @Expose
    private String HardwareResourceType;

    /**
    * <p>EMR资源节点类型</p><p>枚举值：</p><ul><li>common： 普通节点</li><li>native： 原生节点</li></ul>
    */
    @SerializedName("NodeType")
    @Expose
    private String NodeType;

    /**
     * Get <p>集群实例Id</p> 
     * @return InstanceId <p>集群实例Id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>集群实例Id</p>
     * @param InstanceId <p>集群实例Id</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>节点类型 CORE TASK ROUTER</p> 
     * @return ResourceType <p>节点类型 CORE TASK ROUTER</p>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>节点类型 CORE TASK ROUTER</p>
     * @param ResourceType <p>节点类型 CORE TASK ROUTER</p>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>资源详情</p> 
     * @return ResourceConfig <p>资源详情</p>
     */
    public Resource getResourceConfig() {
        return this.ResourceConfig;
    }

    /**
     * Set <p>资源详情</p>
     * @param ResourceConfig <p>资源详情</p>
     */
    public void setResourceConfig(Resource ResourceConfig) {
        this.ResourceConfig = ResourceConfig;
    }

    /**
     * Get <p>付费模式</p> 
     * @return PayMode <p>付费模式</p>
     */
    public Long getPayMode() {
        return this.PayMode;
    }

    /**
     * Set <p>付费模式</p>
     * @param PayMode <p>付费模式</p>
     */
    public void setPayMode(Long PayMode) {
        this.PayMode = PayMode;
    }

    /**
     * Get <p>是否默认配置,DEFAULT,BACKUP,不填默认不是默认配置</p> 
     * @return IsDefault <p>是否默认配置,DEFAULT,BACKUP,不填默认不是默认配置</p>
     */
    public String getIsDefault() {
        return this.IsDefault;
    }

    /**
     * Set <p>是否默认配置,DEFAULT,BACKUP,不填默认不是默认配置</p>
     * @param IsDefault <p>是否默认配置,DEFAULT,BACKUP,不填默认不是默认配置</p>
     */
    public void setIsDefault(String IsDefault) {
        this.IsDefault = IsDefault;
    }

    /**
     * Get <p>地域ID</p> 
     * @return ZoneId <p>地域ID</p>
     */
    public Long getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>地域ID</p>
     * @param ZoneId <p>地域ID</p>
     */
    public void setZoneId(Long ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>添加多个规格时，第1个规格详情在ResourceConfig参数，第2-n个在MultipleResourceConfig参数</p> 
     * @return MultipleResourceConfig <p>添加多个规格时，第1个规格详情在ResourceConfig参数，第2-n个在MultipleResourceConfig参数</p>
     */
    public Resource [] getMultipleResourceConfig() {
        return this.MultipleResourceConfig;
    }

    /**
     * Set <p>添加多个规格时，第1个规格详情在ResourceConfig参数，第2-n个在MultipleResourceConfig参数</p>
     * @param MultipleResourceConfig <p>添加多个规格时，第1个规格详情在ResourceConfig参数，第2-n个在MultipleResourceConfig参数</p>
     */
    public void setMultipleResourceConfig(Resource [] MultipleResourceConfig) {
        this.MultipleResourceConfig = MultipleResourceConfig;
    }

    /**
     * Get <p>类型为ComputeResource和EMR以及默认，默认为EMR</p> 
     * @return ResourceBaseType <p>类型为ComputeResource和EMR以及默认，默认为EMR</p>
     */
    public String getResourceBaseType() {
        return this.ResourceBaseType;
    }

    /**
     * Set <p>类型为ComputeResource和EMR以及默认，默认为EMR</p>
     * @param ResourceBaseType <p>类型为ComputeResource和EMR以及默认，默认为EMR</p>
     */
    public void setResourceBaseType(String ResourceBaseType) {
        this.ResourceBaseType = ResourceBaseType;
    }

    /**
     * Get <p>计算资源id</p> 
     * @return ComputeResourceId <p>计算资源id</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>计算资源id</p>
     * @param ComputeResourceId <p>计算资源id</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>硬件类型</p> 
     * @return HardwareResourceType <p>硬件类型</p>
     */
    public String getHardwareResourceType() {
        return this.HardwareResourceType;
    }

    /**
     * Set <p>硬件类型</p>
     * @param HardwareResourceType <p>硬件类型</p>
     */
    public void setHardwareResourceType(String HardwareResourceType) {
        this.HardwareResourceType = HardwareResourceType;
    }

    /**
     * Get <p>EMR资源节点类型</p><p>枚举值：</p><ul><li>common： 普通节点</li><li>native： 原生节点</li></ul> 
     * @return NodeType <p>EMR资源节点类型</p><p>枚举值：</p><ul><li>common： 普通节点</li><li>native： 原生节点</li></ul>
     */
    public String getNodeType() {
        return this.NodeType;
    }

    /**
     * Set <p>EMR资源节点类型</p><p>枚举值：</p><ul><li>common： 普通节点</li><li>native： 原生节点</li></ul>
     * @param NodeType <p>EMR资源节点类型</p><p>枚举值：</p><ul><li>common： 普通节点</li><li>native： 原生节点</li></ul>
     */
    public void setNodeType(String NodeType) {
        this.NodeType = NodeType;
    }

    public AddNodeResourceConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddNodeResourceConfigRequest(AddNodeResourceConfigRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceConfig != null) {
            this.ResourceConfig = new Resource(source.ResourceConfig);
        }
        if (source.PayMode != null) {
            this.PayMode = new Long(source.PayMode);
        }
        if (source.IsDefault != null) {
            this.IsDefault = new String(source.IsDefault);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new Long(source.ZoneId);
        }
        if (source.MultipleResourceConfig != null) {
            this.MultipleResourceConfig = new Resource[source.MultipleResourceConfig.length];
            for (int i = 0; i < source.MultipleResourceConfig.length; i++) {
                this.MultipleResourceConfig[i] = new Resource(source.MultipleResourceConfig[i]);
            }
        }
        if (source.ResourceBaseType != null) {
            this.ResourceBaseType = new String(source.ResourceBaseType);
        }
        if (source.ComputeResourceId != null) {
            this.ComputeResourceId = new String(source.ComputeResourceId);
        }
        if (source.HardwareResourceType != null) {
            this.HardwareResourceType = new String(source.HardwareResourceType);
        }
        if (source.NodeType != null) {
            this.NodeType = new String(source.NodeType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamObj(map, prefix + "ResourceConfig.", this.ResourceConfig);
        this.setParamSimple(map, prefix + "PayMode", this.PayMode);
        this.setParamSimple(map, prefix + "IsDefault", this.IsDefault);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamArrayObj(map, prefix + "MultipleResourceConfig.", this.MultipleResourceConfig);
        this.setParamSimple(map, prefix + "ResourceBaseType", this.ResourceBaseType);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "HardwareResourceType", this.HardwareResourceType);
        this.setParamSimple(map, prefix + "NodeType", this.NodeType);

    }
}

