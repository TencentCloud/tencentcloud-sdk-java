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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAgentMetricsByZoneResponse extends AbstractModel {

    /**
    * <p>概览 KPI 指标列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Overview")
    @Expose
    private AgentOverviewItem [] Overview;

    /**
    * <p>时序图表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Charts")
    @Expose
    private AgentMetricChart [] Charts;

    /**
    * <p>站点下全量 Agent 项目数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Total")
    @Expose
    private Long Total;

    /**
    * <p>当前页按项目拆分的明细列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Projects")
    @Expose
    private AgentZoneProjectMetric [] Projects;

    /**
    * <p>是否触达 APM 单次返回上限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HitLimit")
    @Expose
    private Boolean HitLimit;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>概览 KPI 指标列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Overview <p>概览 KPI 指标列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public AgentOverviewItem [] getOverview() {
        return this.Overview;
    }

    /**
     * Set <p>概览 KPI 指标列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Overview <p>概览 KPI 指标列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOverview(AgentOverviewItem [] Overview) {
        this.Overview = Overview;
    }

    /**
     * Get <p>时序图表列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Charts <p>时序图表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public AgentMetricChart [] getCharts() {
        return this.Charts;
    }

    /**
     * Set <p>时序图表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Charts <p>时序图表列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCharts(AgentMetricChart [] Charts) {
        this.Charts = Charts;
    }

    /**
     * Get <p>站点下全量 Agent 项目数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Total <p>站点下全量 Agent 项目数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTotal() {
        return this.Total;
    }

    /**
     * Set <p>站点下全量 Agent 项目数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Total <p>站点下全量 Agent 项目数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTotal(Long Total) {
        this.Total = Total;
    }

    /**
     * Get <p>当前页按项目拆分的明细列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Projects <p>当前页按项目拆分的明细列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public AgentZoneProjectMetric [] getProjects() {
        return this.Projects;
    }

    /**
     * Set <p>当前页按项目拆分的明细列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Projects <p>当前页按项目拆分的明细列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjects(AgentZoneProjectMetric [] Projects) {
        this.Projects = Projects;
    }

    /**
     * Get <p>是否触达 APM 单次返回上限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HitLimit <p>是否触达 APM 单次返回上限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getHitLimit() {
        return this.HitLimit;
    }

    /**
     * Set <p>是否触达 APM 单次返回上限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HitLimit <p>是否触达 APM 单次返回上限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHitLimit(Boolean HitLimit) {
        this.HitLimit = HitLimit;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeAgentMetricsByZoneResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentMetricsByZoneResponse(DescribeAgentMetricsByZoneResponse source) {
        if (source.Overview != null) {
            this.Overview = new AgentOverviewItem[source.Overview.length];
            for (int i = 0; i < source.Overview.length; i++) {
                this.Overview[i] = new AgentOverviewItem(source.Overview[i]);
            }
        }
        if (source.Charts != null) {
            this.Charts = new AgentMetricChart[source.Charts.length];
            for (int i = 0; i < source.Charts.length; i++) {
                this.Charts[i] = new AgentMetricChart(source.Charts[i]);
            }
        }
        if (source.Total != null) {
            this.Total = new Long(source.Total);
        }
        if (source.Projects != null) {
            this.Projects = new AgentZoneProjectMetric[source.Projects.length];
            for (int i = 0; i < source.Projects.length; i++) {
                this.Projects[i] = new AgentZoneProjectMetric(source.Projects[i]);
            }
        }
        if (source.HitLimit != null) {
            this.HitLimit = new Boolean(source.HitLimit);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Overview.", this.Overview);
        this.setParamArrayObj(map, prefix + "Charts.", this.Charts);
        this.setParamSimple(map, prefix + "Total", this.Total);
        this.setParamArrayObj(map, prefix + "Projects.", this.Projects);
        this.setParamSimple(map, prefix + "HitLimit", this.HitLimit);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

