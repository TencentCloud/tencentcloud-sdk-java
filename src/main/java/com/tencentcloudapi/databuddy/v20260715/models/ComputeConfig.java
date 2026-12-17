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

public class ComputeConfig extends AbstractModel {

    /**
    * <p>是否开启自动启停（默认 true）</p>
    */
    @SerializedName("AutoStartStop")
    @Expose
    private Boolean AutoStartStop;

    /**
    * <p>自动停止时间（秒），开启 AutoStartStop 后生效，集群空闲超过该时长自动挂起，传引擎时按分钟换算</p>
    */
    @SerializedName("AutoStopSeconds")
    @Expose
    private Long AutoStopSeconds;

    /**
    * <p>集群类型（引擎内核类型），仅 ResourceType=3（交互式集群）等支持集群类型的场景生效。枚举值：SPARK（Spark 集群，默认）、RAY（Ray 集群，DLC Serverless Ray）、Flink（Flink 实时集群）、DORIS（Doris 集群，TCHouse-D）。不传默认 SPARK；平台集群（ResourceType=1）不支持此参数，列表集群类型显示为空</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>计算类型：枚举值 1-CPU（默认）、2-GPU；取值 2 时需同时传 InstanceType 和 InstanceCount</p>
    */
    @SerializedName("ComputeType")
    @Expose
    private Long ComputeType;

    /**
    * <p>扩展信息（JSON 字符串）</p>
    */
    @SerializedName("Ext")
    @Expose
    private String Ext;

    /**
    * <p>GPU 机器数量，范围 [1, 50]</p>
    */
    @SerializedName("InstanceCount")
    @Expose
    private Long InstanceCount;

    /**
    * <p>GPU 机器规格，如 GN10X.2XLARGE40</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>是否支持机器学习：true-支持，false-不支持（默认 false）</p>
    */
    @SerializedName("MLEnabled")
    @Expose
    private Boolean MLEnabled;

    /**
    * <p>最大 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1，且 max_cu &gt;= min_cu）</p>
    */
    @SerializedName("MaxCU")
    @Expose
    private Long MaxCU;

    /**
    * <p>数据分析型：单实例最大并发数（可选，最小 1，最大 512，步长 1，默认 32）</p>
    */
    @SerializedName("MaxConcurrency")
    @Expose
    private Long MaxConcurrency;

    /**
    * <p>数据分析型: 实例个数，可选，最小 1，最大 200，步长 1</p>
    */
    @SerializedName("MaxInstances")
    @Expose
    private Long MaxInstances;

    /**
    * <p>最小 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1）</p>
    */
    @SerializedName("MinCU")
    @Expose
    private Long MinCU;

    /**
    * <p>交互式集群：最小实例数</p>
    */
    @SerializedName("MinInstances")
    @Expose
    private Long MinInstances;

    /**
    * <p>数据分析型：单实例配额（CU，可选，最小 1，最大 256，步长 1）</p>
    */
    @SerializedName("SingleInstanceQuota")
    @Expose
    private Long SingleInstanceQuota;

    /**
    * <p>规格标识</p>
    */
    @SerializedName("Spec")
    @Expose
    private String Spec;

    /**
    * <p>规格快照（JSON 字符串）</p>
    */
    @SerializedName("SpecSnapshot")
    @Expose
    private String SpecSnapshot;

    /**
    * <p>子网 ID</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>VPC ID</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>计算资源id</p>
    */
    @SerializedName("BoundResourceId")
    @Expose
    private String BoundResourceId;

    /**
    * <p>已绑定的计算资源 ID（规范命名，替代已废弃的 BoundResourceId）；空表示未绑定；与 BoundResourceId 双写同值</p>
    */
    @SerializedName("BoundComputeResourceId")
    @Expose
    private String BoundComputeResourceId;

    /**
    * <p>可用区</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
     * Get <p>是否开启自动启停（默认 true）</p> 
     * @return AutoStartStop <p>是否开启自动启停（默认 true）</p>
     */
    public Boolean getAutoStartStop() {
        return this.AutoStartStop;
    }

    /**
     * Set <p>是否开启自动启停（默认 true）</p>
     * @param AutoStartStop <p>是否开启自动启停（默认 true）</p>
     */
    public void setAutoStartStop(Boolean AutoStartStop) {
        this.AutoStartStop = AutoStartStop;
    }

    /**
     * Get <p>自动停止时间（秒），开启 AutoStartStop 后生效，集群空闲超过该时长自动挂起，传引擎时按分钟换算</p> 
     * @return AutoStopSeconds <p>自动停止时间（秒），开启 AutoStartStop 后生效，集群空闲超过该时长自动挂起，传引擎时按分钟换算</p>
     */
    public Long getAutoStopSeconds() {
        return this.AutoStopSeconds;
    }

    /**
     * Set <p>自动停止时间（秒），开启 AutoStartStop 后生效，集群空闲超过该时长自动挂起，传引擎时按分钟换算</p>
     * @param AutoStopSeconds <p>自动停止时间（秒），开启 AutoStartStop 后生效，集群空闲超过该时长自动挂起，传引擎时按分钟换算</p>
     */
    public void setAutoStopSeconds(Long AutoStopSeconds) {
        this.AutoStopSeconds = AutoStopSeconds;
    }

    /**
     * Get <p>集群类型（引擎内核类型），仅 ResourceType=3（交互式集群）等支持集群类型的场景生效。枚举值：SPARK（Spark 集群，默认）、RAY（Ray 集群，DLC Serverless Ray）、Flink（Flink 实时集群）、DORIS（Doris 集群，TCHouse-D）。不传默认 SPARK；平台集群（ResourceType=1）不支持此参数，列表集群类型显示为空</p> 
     * @return ClusterType <p>集群类型（引擎内核类型），仅 ResourceType=3（交互式集群）等支持集群类型的场景生效。枚举值：SPARK（Spark 集群，默认）、RAY（Ray 集群，DLC Serverless Ray）、Flink（Flink 实时集群）、DORIS（Doris 集群，TCHouse-D）。不传默认 SPARK；平台集群（ResourceType=1）不支持此参数，列表集群类型显示为空</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>集群类型（引擎内核类型），仅 ResourceType=3（交互式集群）等支持集群类型的场景生效。枚举值：SPARK（Spark 集群，默认）、RAY（Ray 集群，DLC Serverless Ray）、Flink（Flink 实时集群）、DORIS（Doris 集群，TCHouse-D）。不传默认 SPARK；平台集群（ResourceType=1）不支持此参数，列表集群类型显示为空</p>
     * @param ClusterType <p>集群类型（引擎内核类型），仅 ResourceType=3（交互式集群）等支持集群类型的场景生效。枚举值：SPARK（Spark 集群，默认）、RAY（Ray 集群，DLC Serverless Ray）、Flink（Flink 实时集群）、DORIS（Doris 集群，TCHouse-D）。不传默认 SPARK；平台集群（ResourceType=1）不支持此参数，列表集群类型显示为空</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>计算类型：枚举值 1-CPU（默认）、2-GPU；取值 2 时需同时传 InstanceType 和 InstanceCount</p> 
     * @return ComputeType <p>计算类型：枚举值 1-CPU（默认）、2-GPU；取值 2 时需同时传 InstanceType 和 InstanceCount</p>
     */
    public Long getComputeType() {
        return this.ComputeType;
    }

    /**
     * Set <p>计算类型：枚举值 1-CPU（默认）、2-GPU；取值 2 时需同时传 InstanceType 和 InstanceCount</p>
     * @param ComputeType <p>计算类型：枚举值 1-CPU（默认）、2-GPU；取值 2 时需同时传 InstanceType 和 InstanceCount</p>
     */
    public void setComputeType(Long ComputeType) {
        this.ComputeType = ComputeType;
    }

    /**
     * Get <p>扩展信息（JSON 字符串）</p> 
     * @return Ext <p>扩展信息（JSON 字符串）</p>
     */
    public String getExt() {
        return this.Ext;
    }

    /**
     * Set <p>扩展信息（JSON 字符串）</p>
     * @param Ext <p>扩展信息（JSON 字符串）</p>
     */
    public void setExt(String Ext) {
        this.Ext = Ext;
    }

    /**
     * Get <p>GPU 机器数量，范围 [1, 50]</p> 
     * @return InstanceCount <p>GPU 机器数量，范围 [1, 50]</p>
     */
    public Long getInstanceCount() {
        return this.InstanceCount;
    }

    /**
     * Set <p>GPU 机器数量，范围 [1, 50]</p>
     * @param InstanceCount <p>GPU 机器数量，范围 [1, 50]</p>
     */
    public void setInstanceCount(Long InstanceCount) {
        this.InstanceCount = InstanceCount;
    }

    /**
     * Get <p>GPU 机器规格，如 GN10X.2XLARGE40</p> 
     * @return InstanceType <p>GPU 机器规格，如 GN10X.2XLARGE40</p>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>GPU 机器规格，如 GN10X.2XLARGE40</p>
     * @param InstanceType <p>GPU 机器规格，如 GN10X.2XLARGE40</p>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>是否支持机器学习：true-支持，false-不支持（默认 false）</p> 
     * @return MLEnabled <p>是否支持机器学习：true-支持，false-不支持（默认 false）</p>
     */
    public Boolean getMLEnabled() {
        return this.MLEnabled;
    }

    /**
     * Set <p>是否支持机器学习：true-支持，false-不支持（默认 false）</p>
     * @param MLEnabled <p>是否支持机器学习：true-支持，false-不支持（默认 false）</p>
     */
    public void setMLEnabled(Boolean MLEnabled) {
        this.MLEnabled = MLEnabled;
    }

    /**
     * Get <p>最大 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1，且 max_cu &gt;= min_cu）</p> 
     * @return MaxCU <p>最大 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1，且 max_cu &gt;= min_cu）</p>
     */
    public Long getMaxCU() {
        return this.MaxCU;
    }

    /**
     * Set <p>最大 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1，且 max_cu &gt;= min_cu）</p>
     * @param MaxCU <p>最大 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1，且 max_cu &gt;= min_cu）</p>
     */
    public void setMaxCU(Long MaxCU) {
        this.MaxCU = MaxCU;
    }

    /**
     * Get <p>数据分析型：单实例最大并发数（可选，最小 1，最大 512，步长 1，默认 32）</p> 
     * @return MaxConcurrency <p>数据分析型：单实例最大并发数（可选，最小 1，最大 512，步长 1，默认 32）</p>
     */
    public Long getMaxConcurrency() {
        return this.MaxConcurrency;
    }

    /**
     * Set <p>数据分析型：单实例最大并发数（可选，最小 1，最大 512，步长 1，默认 32）</p>
     * @param MaxConcurrency <p>数据分析型：单实例最大并发数（可选，最小 1，最大 512，步长 1，默认 32）</p>
     */
    public void setMaxConcurrency(Long MaxConcurrency) {
        this.MaxConcurrency = MaxConcurrency;
    }

    /**
     * Get <p>数据分析型: 实例个数，可选，最小 1，最大 200，步长 1</p> 
     * @return MaxInstances <p>数据分析型: 实例个数，可选，最小 1，最大 200，步长 1</p>
     */
    public Long getMaxInstances() {
        return this.MaxInstances;
    }

    /**
     * Set <p>数据分析型: 实例个数，可选，最小 1，最大 200，步长 1</p>
     * @param MaxInstances <p>数据分析型: 实例个数，可选，最小 1，最大 200，步长 1</p>
     */
    public void setMaxInstances(Long MaxInstances) {
        this.MaxInstances = MaxInstances;
    }

    /**
     * Get <p>最小 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1）</p> 
     * @return MinCU <p>最小 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1）</p>
     */
    public Long getMinCU() {
        return this.MinCU;
    }

    /**
     * Set <p>最小 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1）</p>
     * @param MinCU <p>最小 CU 数（仅数据接入/数据计算型可选，最小 1，最大 256，步长 1）</p>
     */
    public void setMinCU(Long MinCU) {
        this.MinCU = MinCU;
    }

    /**
     * Get <p>交互式集群：最小实例数</p> 
     * @return MinInstances <p>交互式集群：最小实例数</p>
     */
    public Long getMinInstances() {
        return this.MinInstances;
    }

    /**
     * Set <p>交互式集群：最小实例数</p>
     * @param MinInstances <p>交互式集群：最小实例数</p>
     */
    public void setMinInstances(Long MinInstances) {
        this.MinInstances = MinInstances;
    }

    /**
     * Get <p>数据分析型：单实例配额（CU，可选，最小 1，最大 256，步长 1）</p> 
     * @return SingleInstanceQuota <p>数据分析型：单实例配额（CU，可选，最小 1，最大 256，步长 1）</p>
     */
    public Long getSingleInstanceQuota() {
        return this.SingleInstanceQuota;
    }

    /**
     * Set <p>数据分析型：单实例配额（CU，可选，最小 1，最大 256，步长 1）</p>
     * @param SingleInstanceQuota <p>数据分析型：单实例配额（CU，可选，最小 1，最大 256，步长 1）</p>
     */
    public void setSingleInstanceQuota(Long SingleInstanceQuota) {
        this.SingleInstanceQuota = SingleInstanceQuota;
    }

    /**
     * Get <p>规格标识</p> 
     * @return Spec <p>规格标识</p>
     */
    public String getSpec() {
        return this.Spec;
    }

    /**
     * Set <p>规格标识</p>
     * @param Spec <p>规格标识</p>
     */
    public void setSpec(String Spec) {
        this.Spec = Spec;
    }

    /**
     * Get <p>规格快照（JSON 字符串）</p> 
     * @return SpecSnapshot <p>规格快照（JSON 字符串）</p>
     */
    public String getSpecSnapshot() {
        return this.SpecSnapshot;
    }

    /**
     * Set <p>规格快照（JSON 字符串）</p>
     * @param SpecSnapshot <p>规格快照（JSON 字符串）</p>
     */
    public void setSpecSnapshot(String SpecSnapshot) {
        this.SpecSnapshot = SpecSnapshot;
    }

    /**
     * Get <p>子网 ID</p> 
     * @return SubnetId <p>子网 ID</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网 ID</p>
     * @param SubnetId <p>子网 ID</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>VPC ID</p> 
     * @return VpcId <p>VPC ID</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VPC ID</p>
     * @param VpcId <p>VPC ID</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>计算资源id</p> 
     * @return BoundResourceId <p>计算资源id</p>
     */
    public String getBoundResourceId() {
        return this.BoundResourceId;
    }

    /**
     * Set <p>计算资源id</p>
     * @param BoundResourceId <p>计算资源id</p>
     */
    public void setBoundResourceId(String BoundResourceId) {
        this.BoundResourceId = BoundResourceId;
    }

    /**
     * Get <p>已绑定的计算资源 ID（规范命名，替代已废弃的 BoundResourceId）；空表示未绑定；与 BoundResourceId 双写同值</p> 
     * @return BoundComputeResourceId <p>已绑定的计算资源 ID（规范命名，替代已废弃的 BoundResourceId）；空表示未绑定；与 BoundResourceId 双写同值</p>
     */
    public String getBoundComputeResourceId() {
        return this.BoundComputeResourceId;
    }

    /**
     * Set <p>已绑定的计算资源 ID（规范命名，替代已废弃的 BoundResourceId）；空表示未绑定；与 BoundResourceId 双写同值</p>
     * @param BoundComputeResourceId <p>已绑定的计算资源 ID（规范命名，替代已废弃的 BoundResourceId）；空表示未绑定；与 BoundResourceId 双写同值</p>
     */
    public void setBoundComputeResourceId(String BoundComputeResourceId) {
        this.BoundComputeResourceId = BoundComputeResourceId;
    }

    /**
     * Get <p>可用区</p> 
     * @return Zone <p>可用区</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>可用区</p>
     * @param Zone <p>可用区</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    public ComputeConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComputeConfig(ComputeConfig source) {
        if (source.AutoStartStop != null) {
            this.AutoStartStop = new Boolean(source.AutoStartStop);
        }
        if (source.AutoStopSeconds != null) {
            this.AutoStopSeconds = new Long(source.AutoStopSeconds);
        }
        if (source.ClusterType != null) {
            this.ClusterType = new String(source.ClusterType);
        }
        if (source.ComputeType != null) {
            this.ComputeType = new Long(source.ComputeType);
        }
        if (source.Ext != null) {
            this.Ext = new String(source.Ext);
        }
        if (source.InstanceCount != null) {
            this.InstanceCount = new Long(source.InstanceCount);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.MLEnabled != null) {
            this.MLEnabled = new Boolean(source.MLEnabled);
        }
        if (source.MaxCU != null) {
            this.MaxCU = new Long(source.MaxCU);
        }
        if (source.MaxConcurrency != null) {
            this.MaxConcurrency = new Long(source.MaxConcurrency);
        }
        if (source.MaxInstances != null) {
            this.MaxInstances = new Long(source.MaxInstances);
        }
        if (source.MinCU != null) {
            this.MinCU = new Long(source.MinCU);
        }
        if (source.MinInstances != null) {
            this.MinInstances = new Long(source.MinInstances);
        }
        if (source.SingleInstanceQuota != null) {
            this.SingleInstanceQuota = new Long(source.SingleInstanceQuota);
        }
        if (source.Spec != null) {
            this.Spec = new String(source.Spec);
        }
        if (source.SpecSnapshot != null) {
            this.SpecSnapshot = new String(source.SpecSnapshot);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.BoundResourceId != null) {
            this.BoundResourceId = new String(source.BoundResourceId);
        }
        if (source.BoundComputeResourceId != null) {
            this.BoundComputeResourceId = new String(source.BoundComputeResourceId);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AutoStartStop", this.AutoStartStop);
        this.setParamSimple(map, prefix + "AutoStopSeconds", this.AutoStopSeconds);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "ComputeType", this.ComputeType);
        this.setParamSimple(map, prefix + "Ext", this.Ext);
        this.setParamSimple(map, prefix + "InstanceCount", this.InstanceCount);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "MLEnabled", this.MLEnabled);
        this.setParamSimple(map, prefix + "MaxCU", this.MaxCU);
        this.setParamSimple(map, prefix + "MaxConcurrency", this.MaxConcurrency);
        this.setParamSimple(map, prefix + "MaxInstances", this.MaxInstances);
        this.setParamSimple(map, prefix + "MinCU", this.MinCU);
        this.setParamSimple(map, prefix + "MinInstances", this.MinInstances);
        this.setParamSimple(map, prefix + "SingleInstanceQuota", this.SingleInstanceQuota);
        this.setParamSimple(map, prefix + "Spec", this.Spec);
        this.setParamSimple(map, prefix + "SpecSnapshot", this.SpecSnapshot);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "BoundResourceId", this.BoundResourceId);
        this.setParamSimple(map, prefix + "BoundComputeResourceId", this.BoundComputeResourceId);
        this.setParamSimple(map, prefix + "Zone", this.Zone);

    }
}

