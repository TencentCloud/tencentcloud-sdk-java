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

public class CreateComputeRequest extends AbstractModel {

    /**
    * <p>工作空间 ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>计算资源名称，字母、数字、下划线，最大 128 字符</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * 计算资源类型，必填，无默认值，需显式指定下列取值之一。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）。需创建带引擎内核的集群（如 Spark）请传 3，并配合 Config.ClusterType 字段
    */
    @SerializedName("ResourceType")
    @Expose
    private Long ResourceType;

    /**
    * 计费模式。枚举值：postpaid（按量计费，默认值）、prepaid（包年包月）。规则：取值 prepaid 时必须同时传 PayInfo（TimeSpan 取 1~120）；取值 postpaid 时不应传 PayInfo；不传默认 postpaid
    */
    @SerializedName("BillType")
    @Expose
    private String BillType;

    /**
    * <p>资源配置信息</p>
    */
    @SerializedName("Config")
    @Expose
    private ComputeConfig Config;

    /**
    * 资源创建方式，可选，不传默认为 0。枚举值：0（未指定）、1（仅创建，集群创建后不自动启动）、2（创建并启动，集群创建后自动拉起）。0 与 1 行为一致，均为仅创建；ResourceType=2（作业集群）时后端强制按 2 处理，此参数不生效
    */
    @SerializedName("CreateType")
    @Expose
    private Long CreateType;

    /**
    * <p>描述信息，最大 300 字符，可选</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 引擎 ID，仅包年包月（BillType=prepaid）场景需要传入：Ray 集群传在 DLC 购买页预创建的引擎 ID，TCHouse-D（ClusterType=DORIS）集群传在 TCHouse-D 购买页预生成的集群 ID；按量计费（postpaid）场景无需传入，由平台自动创建引擎
    */
    @SerializedName("EngineId")
    @Expose
    private String EngineId;

    /**
    * 引擎镜像版本，可选。对应引擎镜像 ID，如 "Standard-S 1.1"、"Ai-Universal"。不传默认使用最新版本；传入时需在配置的镜像列表中存在，否则报错
    */
    @SerializedName("EngineVersion")
    @Expose
    private String EngineVersion;

    /**
    * 付费信息，仅 BillType=prepaid（包年包月）时必填，postpaid 时不应传。TimeSpan：购买时长，必填，1~120；TimeUnit：时长单位，m-月（默认）、y-年；AutoRenew：续费方式，0-手动续费（默认）、1-自动续费、2-明确不续费
    */
    @SerializedName("PayInfo")
    @Expose
    private PayInfoOpenAPI PayInfo;

    /**
     * Get <p>工作空间 ID</p> 
     * @return WorkspaceId <p>工作空间 ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间 ID</p>
     * @param WorkspaceId <p>工作空间 ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>计算资源名称，字母、数字、下划线，最大 128 字符</p> 
     * @return ResourceName <p>计算资源名称，字母、数字、下划线，最大 128 字符</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>计算资源名称，字母、数字、下划线，最大 128 字符</p>
     * @param ResourceName <p>计算资源名称，字母、数字、下划线，最大 128 字符</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get 计算资源类型，必填，无默认值，需显式指定下列取值之一。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）。需创建带引擎内核的集群（如 Spark）请传 3，并配合 Config.ClusterType 字段 
     * @return ResourceType 计算资源类型，必填，无默认值，需显式指定下列取值之一。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）。需创建带引擎内核的集群（如 Spark）请传 3，并配合 Config.ClusterType 字段
     */
    public Long getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set 计算资源类型，必填，无默认值，需显式指定下列取值之一。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）。需创建带引擎内核的集群（如 Spark）请传 3，并配合 Config.ClusterType 字段
     * @param ResourceType 计算资源类型，必填，无默认值，需显式指定下列取值之一。枚举值：1（平台集群，仅 CPU，用于数据接入，不支持集群类型）、2（作业集群，批量作业运行）、3（交互式集群，即席分析，支持 Spark/Doris 等引擎内核，内核由 Config.ClusterType 指定）、4（实时集群，Flink 实时任务）。需创建带引擎内核的集群（如 Spark）请传 3，并配合 Config.ClusterType 字段
     */
    public void setResourceType(Long ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get 计费模式。枚举值：postpaid（按量计费，默认值）、prepaid（包年包月）。规则：取值 prepaid 时必须同时传 PayInfo（TimeSpan 取 1~120）；取值 postpaid 时不应传 PayInfo；不传默认 postpaid 
     * @return BillType 计费模式。枚举值：postpaid（按量计费，默认值）、prepaid（包年包月）。规则：取值 prepaid 时必须同时传 PayInfo（TimeSpan 取 1~120）；取值 postpaid 时不应传 PayInfo；不传默认 postpaid
     */
    public String getBillType() {
        return this.BillType;
    }

    /**
     * Set 计费模式。枚举值：postpaid（按量计费，默认值）、prepaid（包年包月）。规则：取值 prepaid 时必须同时传 PayInfo（TimeSpan 取 1~120）；取值 postpaid 时不应传 PayInfo；不传默认 postpaid
     * @param BillType 计费模式。枚举值：postpaid（按量计费，默认值）、prepaid（包年包月）。规则：取值 prepaid 时必须同时传 PayInfo（TimeSpan 取 1~120）；取值 postpaid 时不应传 PayInfo；不传默认 postpaid
     */
    public void setBillType(String BillType) {
        this.BillType = BillType;
    }

    /**
     * Get <p>资源配置信息</p> 
     * @return Config <p>资源配置信息</p>
     */
    public ComputeConfig getConfig() {
        return this.Config;
    }

    /**
     * Set <p>资源配置信息</p>
     * @param Config <p>资源配置信息</p>
     */
    public void setConfig(ComputeConfig Config) {
        this.Config = Config;
    }

    /**
     * Get 资源创建方式，可选，不传默认为 0。枚举值：0（未指定）、1（仅创建，集群创建后不自动启动）、2（创建并启动，集群创建后自动拉起）。0 与 1 行为一致，均为仅创建；ResourceType=2（作业集群）时后端强制按 2 处理，此参数不生效 
     * @return CreateType 资源创建方式，可选，不传默认为 0。枚举值：0（未指定）、1（仅创建，集群创建后不自动启动）、2（创建并启动，集群创建后自动拉起）。0 与 1 行为一致，均为仅创建；ResourceType=2（作业集群）时后端强制按 2 处理，此参数不生效
     */
    public Long getCreateType() {
        return this.CreateType;
    }

    /**
     * Set 资源创建方式，可选，不传默认为 0。枚举值：0（未指定）、1（仅创建，集群创建后不自动启动）、2（创建并启动，集群创建后自动拉起）。0 与 1 行为一致，均为仅创建；ResourceType=2（作业集群）时后端强制按 2 处理，此参数不生效
     * @param CreateType 资源创建方式，可选，不传默认为 0。枚举值：0（未指定）、1（仅创建，集群创建后不自动启动）、2（创建并启动，集群创建后自动拉起）。0 与 1 行为一致，均为仅创建；ResourceType=2（作业集群）时后端强制按 2 处理，此参数不生效
     */
    public void setCreateType(Long CreateType) {
        this.CreateType = CreateType;
    }

    /**
     * Get <p>描述信息，最大 300 字符，可选</p> 
     * @return Description <p>描述信息，最大 300 字符，可选</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述信息，最大 300 字符，可选</p>
     * @param Description <p>描述信息，最大 300 字符，可选</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 引擎 ID，仅包年包月（BillType=prepaid）场景需要传入：Ray 集群传在 DLC 购买页预创建的引擎 ID，TCHouse-D（ClusterType=DORIS）集群传在 TCHouse-D 购买页预生成的集群 ID；按量计费（postpaid）场景无需传入，由平台自动创建引擎 
     * @return EngineId 引擎 ID，仅包年包月（BillType=prepaid）场景需要传入：Ray 集群传在 DLC 购买页预创建的引擎 ID，TCHouse-D（ClusterType=DORIS）集群传在 TCHouse-D 购买页预生成的集群 ID；按量计费（postpaid）场景无需传入，由平台自动创建引擎
     */
    public String getEngineId() {
        return this.EngineId;
    }

    /**
     * Set 引擎 ID，仅包年包月（BillType=prepaid）场景需要传入：Ray 集群传在 DLC 购买页预创建的引擎 ID，TCHouse-D（ClusterType=DORIS）集群传在 TCHouse-D 购买页预生成的集群 ID；按量计费（postpaid）场景无需传入，由平台自动创建引擎
     * @param EngineId 引擎 ID，仅包年包月（BillType=prepaid）场景需要传入：Ray 集群传在 DLC 购买页预创建的引擎 ID，TCHouse-D（ClusterType=DORIS）集群传在 TCHouse-D 购买页预生成的集群 ID；按量计费（postpaid）场景无需传入，由平台自动创建引擎
     */
    public void setEngineId(String EngineId) {
        this.EngineId = EngineId;
    }

    /**
     * Get 引擎镜像版本，可选。对应引擎镜像 ID，如 "Standard-S 1.1"、"Ai-Universal"。不传默认使用最新版本；传入时需在配置的镜像列表中存在，否则报错 
     * @return EngineVersion 引擎镜像版本，可选。对应引擎镜像 ID，如 "Standard-S 1.1"、"Ai-Universal"。不传默认使用最新版本；传入时需在配置的镜像列表中存在，否则报错
     */
    public String getEngineVersion() {
        return this.EngineVersion;
    }

    /**
     * Set 引擎镜像版本，可选。对应引擎镜像 ID，如 "Standard-S 1.1"、"Ai-Universal"。不传默认使用最新版本；传入时需在配置的镜像列表中存在，否则报错
     * @param EngineVersion 引擎镜像版本，可选。对应引擎镜像 ID，如 "Standard-S 1.1"、"Ai-Universal"。不传默认使用最新版本；传入时需在配置的镜像列表中存在，否则报错
     */
    public void setEngineVersion(String EngineVersion) {
        this.EngineVersion = EngineVersion;
    }

    /**
     * Get 付费信息，仅 BillType=prepaid（包年包月）时必填，postpaid 时不应传。TimeSpan：购买时长，必填，1~120；TimeUnit：时长单位，m-月（默认）、y-年；AutoRenew：续费方式，0-手动续费（默认）、1-自动续费、2-明确不续费 
     * @return PayInfo 付费信息，仅 BillType=prepaid（包年包月）时必填，postpaid 时不应传。TimeSpan：购买时长，必填，1~120；TimeUnit：时长单位，m-月（默认）、y-年；AutoRenew：续费方式，0-手动续费（默认）、1-自动续费、2-明确不续费
     */
    public PayInfoOpenAPI getPayInfo() {
        return this.PayInfo;
    }

    /**
     * Set 付费信息，仅 BillType=prepaid（包年包月）时必填，postpaid 时不应传。TimeSpan：购买时长，必填，1~120；TimeUnit：时长单位，m-月（默认）、y-年；AutoRenew：续费方式，0-手动续费（默认）、1-自动续费、2-明确不续费
     * @param PayInfo 付费信息，仅 BillType=prepaid（包年包月）时必填，postpaid 时不应传。TimeSpan：购买时长，必填，1~120；TimeUnit：时长单位，m-月（默认）、y-年；AutoRenew：续费方式，0-手动续费（默认）、1-自动续费、2-明确不续费
     */
    public void setPayInfo(PayInfoOpenAPI PayInfo) {
        this.PayInfo = PayInfo;
    }

    public CreateComputeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateComputeRequest(CreateComputeRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new Long(source.ResourceType);
        }
        if (source.BillType != null) {
            this.BillType = new String(source.BillType);
        }
        if (source.Config != null) {
            this.Config = new ComputeConfig(source.Config);
        }
        if (source.CreateType != null) {
            this.CreateType = new Long(source.CreateType);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.EngineId != null) {
            this.EngineId = new String(source.EngineId);
        }
        if (source.EngineVersion != null) {
            this.EngineVersion = new String(source.EngineVersion);
        }
        if (source.PayInfo != null) {
            this.PayInfo = new PayInfoOpenAPI(source.PayInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "BillType", this.BillType);
        this.setParamObj(map, prefix + "Config.", this.Config);
        this.setParamSimple(map, prefix + "CreateType", this.CreateType);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "EngineId", this.EngineId);
        this.setParamSimple(map, prefix + "EngineVersion", this.EngineVersion);
        this.setParamObj(map, prefix + "PayInfo.", this.PayInfo);

    }
}

