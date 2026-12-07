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
package com.tencentcloudapi.tsf.v20180326.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ObservabilityConfig extends AbstractModel {

    /**
    * <p>业务日志配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BusinessLogConfigIdList")
    @Expose
    private String [] BusinessLogConfigIdList;

    /**
    * <p>业务日志投递配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BusinessLogDeliveryConfigIdList")
    @Expose
    private String [] BusinessLogDeliveryConfigIdList;

    /**
    * <p>Agent 容器 CPU request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentCpuRequest")
    @Expose
    private String AgentCpuRequest;

    /**
    * <p>Agent 容器 CPU limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentCpuLimit")
    @Expose
    private String AgentCpuLimit;

    /**
    * <p>Agent 容器内存 request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentMemRequest")
    @Expose
    private String AgentMemRequest;

    /**
    * <p>Agent 容器内存 limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentMemLimit")
    @Expose
    private String AgentMemLimit;

    /**
    * <p>Agent 完整镜像地址（CDI/部署侧填充）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FullImagePath")
    @Expose
    private String FullImagePath;

    /**
    * <p>Agent 容器名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ContainerName")
    @Expose
    private String ContainerName;

    /**
    * <p>Agent 全量环境变量（含平台内置）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AllEnvs")
    @Expose
    private Env [] AllEnvs;

    /**
    * <p>Agent 全量挂载</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AllVolumeMountInfos")
    @Expose
    private VolumeMountInfo [] AllVolumeMountInfos;

    /**
    * <p>是否开启可观测</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EnableTelemetry")
    @Expose
    private Boolean EnableTelemetry;

    /**
     * Get <p>业务日志配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BusinessLogConfigIdList <p>业务日志配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getBusinessLogConfigIdList() {
        return this.BusinessLogConfigIdList;
    }

    /**
     * Set <p>业务日志配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BusinessLogConfigIdList <p>业务日志配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBusinessLogConfigIdList(String [] BusinessLogConfigIdList) {
        this.BusinessLogConfigIdList = BusinessLogConfigIdList;
    }

    /**
     * Get <p>业务日志投递配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BusinessLogDeliveryConfigIdList <p>业务日志投递配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getBusinessLogDeliveryConfigIdList() {
        return this.BusinessLogDeliveryConfigIdList;
    }

    /**
     * Set <p>业务日志投递配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BusinessLogDeliveryConfigIdList <p>业务日志投递配置 ID 列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBusinessLogDeliveryConfigIdList(String [] BusinessLogDeliveryConfigIdList) {
        this.BusinessLogDeliveryConfigIdList = BusinessLogDeliveryConfigIdList;
    }

    /**
     * Get <p>Agent 容器 CPU request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentCpuRequest <p>Agent 容器 CPU request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentCpuRequest() {
        return this.AgentCpuRequest;
    }

    /**
     * Set <p>Agent 容器 CPU request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentCpuRequest <p>Agent 容器 CPU request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentCpuRequest(String AgentCpuRequest) {
        this.AgentCpuRequest = AgentCpuRequest;
    }

    /**
     * Get <p>Agent 容器 CPU limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentCpuLimit <p>Agent 容器 CPU limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentCpuLimit() {
        return this.AgentCpuLimit;
    }

    /**
     * Set <p>Agent 容器 CPU limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentCpuLimit <p>Agent 容器 CPU limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentCpuLimit(String AgentCpuLimit) {
        this.AgentCpuLimit = AgentCpuLimit;
    }

    /**
     * Get <p>Agent 容器内存 request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentMemRequest <p>Agent 容器内存 request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentMemRequest() {
        return this.AgentMemRequest;
    }

    /**
     * Set <p>Agent 容器内存 request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentMemRequest <p>Agent 容器内存 request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentMemRequest(String AgentMemRequest) {
        this.AgentMemRequest = AgentMemRequest;
    }

    /**
     * Get <p>Agent 容器内存 limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentMemLimit <p>Agent 容器内存 limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentMemLimit() {
        return this.AgentMemLimit;
    }

    /**
     * Set <p>Agent 容器内存 limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentMemLimit <p>Agent 容器内存 limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentMemLimit(String AgentMemLimit) {
        this.AgentMemLimit = AgentMemLimit;
    }

    /**
     * Get <p>Agent 完整镜像地址（CDI/部署侧填充）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FullImagePath <p>Agent 完整镜像地址（CDI/部署侧填充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFullImagePath() {
        return this.FullImagePath;
    }

    /**
     * Set <p>Agent 完整镜像地址（CDI/部署侧填充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FullImagePath <p>Agent 完整镜像地址（CDI/部署侧填充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFullImagePath(String FullImagePath) {
        this.FullImagePath = FullImagePath;
    }

    /**
     * Get <p>Agent 容器名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ContainerName <p>Agent 容器名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getContainerName() {
        return this.ContainerName;
    }

    /**
     * Set <p>Agent 容器名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ContainerName <p>Agent 容器名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setContainerName(String ContainerName) {
        this.ContainerName = ContainerName;
    }

    /**
     * Get <p>Agent 全量环境变量（含平台内置）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AllEnvs <p>Agent 全量环境变量（含平台内置）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Env [] getAllEnvs() {
        return this.AllEnvs;
    }

    /**
     * Set <p>Agent 全量环境变量（含平台内置）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AllEnvs <p>Agent 全量环境变量（含平台内置）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAllEnvs(Env [] AllEnvs) {
        this.AllEnvs = AllEnvs;
    }

    /**
     * Get <p>Agent 全量挂载</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AllVolumeMountInfos <p>Agent 全量挂载</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public VolumeMountInfo [] getAllVolumeMountInfos() {
        return this.AllVolumeMountInfos;
    }

    /**
     * Set <p>Agent 全量挂载</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AllVolumeMountInfos <p>Agent 全量挂载</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAllVolumeMountInfos(VolumeMountInfo [] AllVolumeMountInfos) {
        this.AllVolumeMountInfos = AllVolumeMountInfos;
    }

    /**
     * Get <p>是否开启可观测</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EnableTelemetry <p>是否开启可观测</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getEnableTelemetry() {
        return this.EnableTelemetry;
    }

    /**
     * Set <p>是否开启可观测</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EnableTelemetry <p>是否开启可观测</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnableTelemetry(Boolean EnableTelemetry) {
        this.EnableTelemetry = EnableTelemetry;
    }

    public ObservabilityConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ObservabilityConfig(ObservabilityConfig source) {
        if (source.BusinessLogConfigIdList != null) {
            this.BusinessLogConfigIdList = new String[source.BusinessLogConfigIdList.length];
            for (int i = 0; i < source.BusinessLogConfigIdList.length; i++) {
                this.BusinessLogConfigIdList[i] = new String(source.BusinessLogConfigIdList[i]);
            }
        }
        if (source.BusinessLogDeliveryConfigIdList != null) {
            this.BusinessLogDeliveryConfigIdList = new String[source.BusinessLogDeliveryConfigIdList.length];
            for (int i = 0; i < source.BusinessLogDeliveryConfigIdList.length; i++) {
                this.BusinessLogDeliveryConfigIdList[i] = new String(source.BusinessLogDeliveryConfigIdList[i]);
            }
        }
        if (source.AgentCpuRequest != null) {
            this.AgentCpuRequest = new String(source.AgentCpuRequest);
        }
        if (source.AgentCpuLimit != null) {
            this.AgentCpuLimit = new String(source.AgentCpuLimit);
        }
        if (source.AgentMemRequest != null) {
            this.AgentMemRequest = new String(source.AgentMemRequest);
        }
        if (source.AgentMemLimit != null) {
            this.AgentMemLimit = new String(source.AgentMemLimit);
        }
        if (source.FullImagePath != null) {
            this.FullImagePath = new String(source.FullImagePath);
        }
        if (source.ContainerName != null) {
            this.ContainerName = new String(source.ContainerName);
        }
        if (source.AllEnvs != null) {
            this.AllEnvs = new Env[source.AllEnvs.length];
            for (int i = 0; i < source.AllEnvs.length; i++) {
                this.AllEnvs[i] = new Env(source.AllEnvs[i]);
            }
        }
        if (source.AllVolumeMountInfos != null) {
            this.AllVolumeMountInfos = new VolumeMountInfo[source.AllVolumeMountInfos.length];
            for (int i = 0; i < source.AllVolumeMountInfos.length; i++) {
                this.AllVolumeMountInfos[i] = new VolumeMountInfo(source.AllVolumeMountInfos[i]);
            }
        }
        if (source.EnableTelemetry != null) {
            this.EnableTelemetry = new Boolean(source.EnableTelemetry);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "BusinessLogConfigIdList.", this.BusinessLogConfigIdList);
        this.setParamArraySimple(map, prefix + "BusinessLogDeliveryConfigIdList.", this.BusinessLogDeliveryConfigIdList);
        this.setParamSimple(map, prefix + "AgentCpuRequest", this.AgentCpuRequest);
        this.setParamSimple(map, prefix + "AgentCpuLimit", this.AgentCpuLimit);
        this.setParamSimple(map, prefix + "AgentMemRequest", this.AgentMemRequest);
        this.setParamSimple(map, prefix + "AgentMemLimit", this.AgentMemLimit);
        this.setParamSimple(map, prefix + "FullImagePath", this.FullImagePath);
        this.setParamSimple(map, prefix + "ContainerName", this.ContainerName);
        this.setParamArrayObj(map, prefix + "AllEnvs.", this.AllEnvs);
        this.setParamArrayObj(map, prefix + "AllVolumeMountInfos.", this.AllVolumeMountInfos);
        this.setParamSimple(map, prefix + "EnableTelemetry", this.EnableTelemetry);

    }
}

