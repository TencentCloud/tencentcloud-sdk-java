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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWConsumerGroupAIQuotaListResult extends AbstractModel {

    /**
    * <p>筛选后、分页前的规则总数。</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>分页配额明细，空结果为 []。</p>
    */
    @SerializedName("DataList")
    @Expose
    private AIGWQuotaRelationListItem [] DataList;

    /**
    * <p>关系范围及 QuotaType / PeriodUnit 筛选后的告警统计，不受 AlarmLevels 或分页影响。</p>
    */
    @SerializedName("AlarmStatistics")
    @Expose
    private AIGWQuotaAlarmStatistics AlarmStatistics;

    /**
    * <p>当前组织目录版本的不透明摘要，仅用于诊断，不是保存参数或并发锁。</p>
    */
    @SerializedName("OrganizationRevision")
    @Expose
    private String OrganizationRevision;

    /**
     * Get <p>筛选后、分页前的规则总数。</p> 
     * @return TotalCount <p>筛选后、分页前的规则总数。</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>筛选后、分页前的规则总数。</p>
     * @param TotalCount <p>筛选后、分页前的规则总数。</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>分页配额明细，空结果为 []。</p> 
     * @return DataList <p>分页配额明细，空结果为 []。</p>
     */
    public AIGWQuotaRelationListItem [] getDataList() {
        return this.DataList;
    }

    /**
     * Set <p>分页配额明细，空结果为 []。</p>
     * @param DataList <p>分页配额明细，空结果为 []。</p>
     */
    public void setDataList(AIGWQuotaRelationListItem [] DataList) {
        this.DataList = DataList;
    }

    /**
     * Get <p>关系范围及 QuotaType / PeriodUnit 筛选后的告警统计，不受 AlarmLevels 或分页影响。</p> 
     * @return AlarmStatistics <p>关系范围及 QuotaType / PeriodUnit 筛选后的告警统计，不受 AlarmLevels 或分页影响。</p>
     */
    public AIGWQuotaAlarmStatistics getAlarmStatistics() {
        return this.AlarmStatistics;
    }

    /**
     * Set <p>关系范围及 QuotaType / PeriodUnit 筛选后的告警统计，不受 AlarmLevels 或分页影响。</p>
     * @param AlarmStatistics <p>关系范围及 QuotaType / PeriodUnit 筛选后的告警统计，不受 AlarmLevels 或分页影响。</p>
     */
    public void setAlarmStatistics(AIGWQuotaAlarmStatistics AlarmStatistics) {
        this.AlarmStatistics = AlarmStatistics;
    }

    /**
     * Get <p>当前组织目录版本的不透明摘要，仅用于诊断，不是保存参数或并发锁。</p> 
     * @return OrganizationRevision <p>当前组织目录版本的不透明摘要，仅用于诊断，不是保存参数或并发锁。</p>
     */
    public String getOrganizationRevision() {
        return this.OrganizationRevision;
    }

    /**
     * Set <p>当前组织目录版本的不透明摘要，仅用于诊断，不是保存参数或并发锁。</p>
     * @param OrganizationRevision <p>当前组织目录版本的不透明摘要，仅用于诊断，不是保存参数或并发锁。</p>
     */
    public void setOrganizationRevision(String OrganizationRevision) {
        this.OrganizationRevision = OrganizationRevision;
    }

    public AIGWConsumerGroupAIQuotaListResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWConsumerGroupAIQuotaListResult(AIGWConsumerGroupAIQuotaListResult source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.DataList != null) {
            this.DataList = new AIGWQuotaRelationListItem[source.DataList.length];
            for (int i = 0; i < source.DataList.length; i++) {
                this.DataList[i] = new AIGWQuotaRelationListItem(source.DataList[i]);
            }
        }
        if (source.AlarmStatistics != null) {
            this.AlarmStatistics = new AIGWQuotaAlarmStatistics(source.AlarmStatistics);
        }
        if (source.OrganizationRevision != null) {
            this.OrganizationRevision = new String(source.OrganizationRevision);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "DataList.", this.DataList);
        this.setParamObj(map, prefix + "AlarmStatistics.", this.AlarmStatistics);
        this.setParamSimple(map, prefix + "OrganizationRevision", this.OrganizationRevision);

    }
}

