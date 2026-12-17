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

public class ComputeBasicInfo extends AbstractModel {

    /**
    * 集群类型（引擎内核类型）。枚举值：SPARK（Spark 集群）、RAY（Ray 集群）、Flink（实时集群）、DORIS（TCHouse-D 集群）
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>引擎 ID</p>
    */
    @SerializedName("EngineId")
    @Expose
    private String EngineId;

    /**
    * 根据计算资源状态映射的执行可用状态。枚举值：0 不可用、1 可用
    */
    @SerializedName("ExecAvailableStatus")
    @Expose
    private Long ExecAvailableStatus;

    /**
    * <p>[已废弃，请使用 ComputeResourceId]（原描述：资源 ID）</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>资源名称</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * 资源状态。枚举值：1 待创建、2 创建中、3 运行中、4 已停止、5 停止中、6 启动中、7 更新中、8 删除中、9 已删除、10 隔离中、11 已隔离、13 失败、14 续费中、15 待支付（12 未使用）
    */
    @SerializedName("ResourceStatus")
    @Expose
    private Long ResourceStatus;

    /**
    * 资源类型。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）
    */
    @SerializedName("ResourceType")
    @Expose
    private Long ResourceType;

    /**
    * <p>Flink SQL 任务开关状态（仅实时集群 ClusterType=Flink 有意义；值域与 Oceanus ClusterSession.Status 对齐）。0-未指定；1-未开启；2-开启中；3-已开启（可承接 Flink SQL 查询）；4-开启失败；5-关闭中。上游筛选口径：ResourceType=4 且 ClusterType=Flink 且 FlinkSQLStatus=3</p>
    */
    @SerializedName("FlinkSQLStatus")
    @Expose
    private Long FlinkSQLStatus;

    /**
    * 计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
    */
    @SerializedName("BillType")
    @Expose
    private String BillType;

    /**
     * Get 集群类型（引擎内核类型）。枚举值：SPARK（Spark 集群）、RAY（Ray 集群）、Flink（实时集群）、DORIS（TCHouse-D 集群） 
     * @return ClusterType 集群类型（引擎内核类型）。枚举值：SPARK（Spark 集群）、RAY（Ray 集群）、Flink（实时集群）、DORIS（TCHouse-D 集群）
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set 集群类型（引擎内核类型）。枚举值：SPARK（Spark 集群）、RAY（Ray 集群）、Flink（实时集群）、DORIS（TCHouse-D 集群）
     * @param ClusterType 集群类型（引擎内核类型）。枚举值：SPARK（Spark 集群）、RAY（Ray 集群）、Flink（实时集群）、DORIS（TCHouse-D 集群）
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>引擎 ID</p> 
     * @return EngineId <p>引擎 ID</p>
     */
    public String getEngineId() {
        return this.EngineId;
    }

    /**
     * Set <p>引擎 ID</p>
     * @param EngineId <p>引擎 ID</p>
     */
    public void setEngineId(String EngineId) {
        this.EngineId = EngineId;
    }

    /**
     * Get 根据计算资源状态映射的执行可用状态。枚举值：0 不可用、1 可用 
     * @return ExecAvailableStatus 根据计算资源状态映射的执行可用状态。枚举值：0 不可用、1 可用
     */
    public Long getExecAvailableStatus() {
        return this.ExecAvailableStatus;
    }

    /**
     * Set 根据计算资源状态映射的执行可用状态。枚举值：0 不可用、1 可用
     * @param ExecAvailableStatus 根据计算资源状态映射的执行可用状态。枚举值：0 不可用、1 可用
     */
    public void setExecAvailableStatus(Long ExecAvailableStatus) {
        this.ExecAvailableStatus = ExecAvailableStatus;
    }

    /**
     * Get <p>[已废弃，请使用 ComputeResourceId]（原描述：资源 ID）</p> 
     * @return ResourceId <p>[已废弃，请使用 ComputeResourceId]（原描述：资源 ID）</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>[已废弃，请使用 ComputeResourceId]（原描述：资源 ID）</p>
     * @param ResourceId <p>[已废弃，请使用 ComputeResourceId]（原描述：资源 ID）</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>资源名称</p> 
     * @return ResourceName <p>资源名称</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>资源名称</p>
     * @param ResourceName <p>资源名称</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get 资源状态。枚举值：1 待创建、2 创建中、3 运行中、4 已停止、5 停止中、6 启动中、7 更新中、8 删除中、9 已删除、10 隔离中、11 已隔离、13 失败、14 续费中、15 待支付（12 未使用） 
     * @return ResourceStatus 资源状态。枚举值：1 待创建、2 创建中、3 运行中、4 已停止、5 停止中、6 启动中、7 更新中、8 删除中、9 已删除、10 隔离中、11 已隔离、13 失败、14 续费中、15 待支付（12 未使用）
     */
    public Long getResourceStatus() {
        return this.ResourceStatus;
    }

    /**
     * Set 资源状态。枚举值：1 待创建、2 创建中、3 运行中、4 已停止、5 停止中、6 启动中、7 更新中、8 删除中、9 已删除、10 隔离中、11 已隔离、13 失败、14 续费中、15 待支付（12 未使用）
     * @param ResourceStatus 资源状态。枚举值：1 待创建、2 创建中、3 运行中、4 已停止、5 停止中、6 启动中、7 更新中、8 删除中、9 已删除、10 隔离中、11 已隔离、13 失败、14 续费中、15 待支付（12 未使用）
     */
    public void setResourceStatus(Long ResourceStatus) {
        this.ResourceStatus = ResourceStatus;
    }

    /**
     * Get 资源类型。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务） 
     * @return ResourceType 资源类型。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）
     */
    public Long getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set 资源类型。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）
     * @param ResourceType 资源类型。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）
     */
    public void setResourceType(Long ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Flink SQL 任务开关状态（仅实时集群 ClusterType=Flink 有意义；值域与 Oceanus ClusterSession.Status 对齐）。0-未指定；1-未开启；2-开启中；3-已开启（可承接 Flink SQL 查询）；4-开启失败；5-关闭中。上游筛选口径：ResourceType=4 且 ClusterType=Flink 且 FlinkSQLStatus=3</p> 
     * @return FlinkSQLStatus <p>Flink SQL 任务开关状态（仅实时集群 ClusterType=Flink 有意义；值域与 Oceanus ClusterSession.Status 对齐）。0-未指定；1-未开启；2-开启中；3-已开启（可承接 Flink SQL 查询）；4-开启失败；5-关闭中。上游筛选口径：ResourceType=4 且 ClusterType=Flink 且 FlinkSQLStatus=3</p>
     */
    public Long getFlinkSQLStatus() {
        return this.FlinkSQLStatus;
    }

    /**
     * Set <p>Flink SQL 任务开关状态（仅实时集群 ClusterType=Flink 有意义；值域与 Oceanus ClusterSession.Status 对齐）。0-未指定；1-未开启；2-开启中；3-已开启（可承接 Flink SQL 查询）；4-开启失败；5-关闭中。上游筛选口径：ResourceType=4 且 ClusterType=Flink 且 FlinkSQLStatus=3</p>
     * @param FlinkSQLStatus <p>Flink SQL 任务开关状态（仅实时集群 ClusterType=Flink 有意义；值域与 Oceanus ClusterSession.Status 对齐）。0-未指定；1-未开启；2-开启中；3-已开启（可承接 Flink SQL 查询）；4-开启失败；5-关闭中。上游筛选口径：ResourceType=4 且 ClusterType=Flink 且 FlinkSQLStatus=3</p>
     */
    public void setFlinkSQLStatus(Long FlinkSQLStatus) {
        this.FlinkSQLStatus = FlinkSQLStatus;
    }

    /**
     * Get 计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值 
     * @return ComputeResourceId 计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set 计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
     * @param ComputeResourceId 计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月） 
     * @return BillType 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
     */
    public String getBillType() {
        return this.BillType;
    }

    /**
     * Set 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
     * @param BillType 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
     */
    public void setBillType(String BillType) {
        this.BillType = BillType;
    }

    public ComputeBasicInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComputeBasicInfo(ComputeBasicInfo source) {
        if (source.ClusterType != null) {
            this.ClusterType = new String(source.ClusterType);
        }
        if (source.EngineId != null) {
            this.EngineId = new String(source.EngineId);
        }
        if (source.ExecAvailableStatus != null) {
            this.ExecAvailableStatus = new Long(source.ExecAvailableStatus);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
        }
        if (source.ResourceStatus != null) {
            this.ResourceStatus = new Long(source.ResourceStatus);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new Long(source.ResourceType);
        }
        if (source.FlinkSQLStatus != null) {
            this.FlinkSQLStatus = new Long(source.FlinkSQLStatus);
        }
        if (source.ComputeResourceId != null) {
            this.ComputeResourceId = new String(source.ComputeResourceId);
        }
        if (source.BillType != null) {
            this.BillType = new String(source.BillType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "EngineId", this.EngineId);
        this.setParamSimple(map, prefix + "ExecAvailableStatus", this.ExecAvailableStatus);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "ResourceStatus", this.ResourceStatus);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "FlinkSQLStatus", this.FlinkSQLStatus);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "BillType", this.BillType);

    }
}

