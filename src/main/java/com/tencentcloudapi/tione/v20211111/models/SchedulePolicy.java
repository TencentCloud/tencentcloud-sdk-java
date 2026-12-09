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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SchedulePolicy extends AbstractModel {

    /**
    * <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PriorityClass")
    @Expose
    private String PriorityClass;

    /**
    * <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackOffLimit")
    @Expose
    private Long BackOffLimit;

    /**
    * <p>是否支持跨资源组调度</p><p>默认值：false</p><p>开启后，任务调度策略中会带上跨资源组调度标记</p>
    */
    @SerializedName("CrossResourceGroupScheduling")
    @Expose
    private Boolean CrossResourceGroupScheduling;

    /**
    * <p>是否关闭任务失败作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示关闭任务失败触发，false 表示开启（默认，任务失败即重启）。</li><li>本字段单独为 true 不会关闭重启，仍为任务失败即重启。</li><li>只有与 CheckNodeFailureAsRestartTrigger 同时为 true，才改为节点故障触发（判定规则见该字段）。</li></ul>
    */
    @SerializedName("DisableTaskFailureAsRestartTrigger")
    @Expose
    private Boolean DisableTaskFailureAsRestartTrigger;

    /**
    * <p>是否开启节点故障作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示开启节点故障触发，false 表示关闭（默认）。</li><li>生效条件：需与 DisableTaskFailureAsRestartTrigger 同时为 true。</li><li>生效后行为：任务失败后先确认节点故障，确认后才重启，超时未确认则不重启。</li><li>未同时为 true 时（含本字段单独为 true）：任务失败即重启。</li></ul>
    */
    @SerializedName("CheckNodeFailureAsRestartTrigger")
    @Expose
    private Boolean CheckNodeFailureAsRestartTrigger;

    /**
    * <p>重启保留资源配置</p>
    */
    @SerializedName("ResourceReservationConfig")
    @Expose
    private ResourceReservationConfig ResourceReservationConfig;

    /**
     * Get <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PriorityClass <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPriorityClass() {
        return this.PriorityClass;
    }

    /**
     * Set <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PriorityClass <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPriorityClass(String PriorityClass) {
        this.PriorityClass = PriorityClass;
    }

    /**
     * Get <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackOffLimit <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBackOffLimit() {
        return this.BackOffLimit;
    }

    /**
     * Set <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackOffLimit <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackOffLimit(Long BackOffLimit) {
        this.BackOffLimit = BackOffLimit;
    }

    /**
     * Get <p>是否支持跨资源组调度</p><p>默认值：false</p><p>开启后，任务调度策略中会带上跨资源组调度标记</p> 
     * @return CrossResourceGroupScheduling <p>是否支持跨资源组调度</p><p>默认值：false</p><p>开启后，任务调度策略中会带上跨资源组调度标记</p>
     */
    public Boolean getCrossResourceGroupScheduling() {
        return this.CrossResourceGroupScheduling;
    }

    /**
     * Set <p>是否支持跨资源组调度</p><p>默认值：false</p><p>开启后，任务调度策略中会带上跨资源组调度标记</p>
     * @param CrossResourceGroupScheduling <p>是否支持跨资源组调度</p><p>默认值：false</p><p>开启后，任务调度策略中会带上跨资源组调度标记</p>
     */
    public void setCrossResourceGroupScheduling(Boolean CrossResourceGroupScheduling) {
        this.CrossResourceGroupScheduling = CrossResourceGroupScheduling;
    }

    /**
     * Get <p>是否关闭任务失败作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示关闭任务失败触发，false 表示开启（默认，任务失败即重启）。</li><li>本字段单独为 true 不会关闭重启，仍为任务失败即重启。</li><li>只有与 CheckNodeFailureAsRestartTrigger 同时为 true，才改为节点故障触发（判定规则见该字段）。</li></ul> 
     * @return DisableTaskFailureAsRestartTrigger <p>是否关闭任务失败作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示关闭任务失败触发，false 表示开启（默认，任务失败即重启）。</li><li>本字段单独为 true 不会关闭重启，仍为任务失败即重启。</li><li>只有与 CheckNodeFailureAsRestartTrigger 同时为 true，才改为节点故障触发（判定规则见该字段）。</li></ul>
     */
    public Boolean getDisableTaskFailureAsRestartTrigger() {
        return this.DisableTaskFailureAsRestartTrigger;
    }

    /**
     * Set <p>是否关闭任务失败作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示关闭任务失败触发，false 表示开启（默认，任务失败即重启）。</li><li>本字段单独为 true 不会关闭重启，仍为任务失败即重启。</li><li>只有与 CheckNodeFailureAsRestartTrigger 同时为 true，才改为节点故障触发（判定规则见该字段）。</li></ul>
     * @param DisableTaskFailureAsRestartTrigger <p>是否关闭任务失败作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示关闭任务失败触发，false 表示开启（默认，任务失败即重启）。</li><li>本字段单独为 true 不会关闭重启，仍为任务失败即重启。</li><li>只有与 CheckNodeFailureAsRestartTrigger 同时为 true，才改为节点故障触发（判定规则见该字段）。</li></ul>
     */
    public void setDisableTaskFailureAsRestartTrigger(Boolean DisableTaskFailureAsRestartTrigger) {
        this.DisableTaskFailureAsRestartTrigger = DisableTaskFailureAsRestartTrigger;
    }

    /**
     * Get <p>是否开启节点故障作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示开启节点故障触发，false 表示关闭（默认）。</li><li>生效条件：需与 DisableTaskFailureAsRestartTrigger 同时为 true。</li><li>生效后行为：任务失败后先确认节点故障，确认后才重启，超时未确认则不重启。</li><li>未同时为 true 时（含本字段单独为 true）：任务失败即重启。</li></ul> 
     * @return CheckNodeFailureAsRestartTrigger <p>是否开启节点故障作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示开启节点故障触发，false 表示关闭（默认）。</li><li>生效条件：需与 DisableTaskFailureAsRestartTrigger 同时为 true。</li><li>生效后行为：任务失败后先确认节点故障，确认后才重启，超时未确认则不重启。</li><li>未同时为 true 时（含本字段单独为 true）：任务失败即重启。</li></ul>
     */
    public Boolean getCheckNodeFailureAsRestartTrigger() {
        return this.CheckNodeFailureAsRestartTrigger;
    }

    /**
     * Set <p>是否开启节点故障作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示开启节点故障触发，false 表示关闭（默认）。</li><li>生效条件：需与 DisableTaskFailureAsRestartTrigger 同时为 true。</li><li>生效后行为：任务失败后先确认节点故障，确认后才重启，超时未确认则不重启。</li><li>未同时为 true 时（含本字段单独为 true）：任务失败即重启。</li></ul>
     * @param CheckNodeFailureAsRestartTrigger <p>是否开启节点故障作为重启触发条件</p><p>默认值：false</p><ul><li>取值含义：true 表示开启节点故障触发，false 表示关闭（默认）。</li><li>生效条件：需与 DisableTaskFailureAsRestartTrigger 同时为 true。</li><li>生效后行为：任务失败后先确认节点故障，确认后才重启，超时未确认则不重启。</li><li>未同时为 true 时（含本字段单独为 true）：任务失败即重启。</li></ul>
     */
    public void setCheckNodeFailureAsRestartTrigger(Boolean CheckNodeFailureAsRestartTrigger) {
        this.CheckNodeFailureAsRestartTrigger = CheckNodeFailureAsRestartTrigger;
    }

    /**
     * Get <p>重启保留资源配置</p> 
     * @return ResourceReservationConfig <p>重启保留资源配置</p>
     */
    public ResourceReservationConfig getResourceReservationConfig() {
        return this.ResourceReservationConfig;
    }

    /**
     * Set <p>重启保留资源配置</p>
     * @param ResourceReservationConfig <p>重启保留资源配置</p>
     */
    public void setResourceReservationConfig(ResourceReservationConfig ResourceReservationConfig) {
        this.ResourceReservationConfig = ResourceReservationConfig;
    }

    public SchedulePolicy() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SchedulePolicy(SchedulePolicy source) {
        if (source.PriorityClass != null) {
            this.PriorityClass = new String(source.PriorityClass);
        }
        if (source.BackOffLimit != null) {
            this.BackOffLimit = new Long(source.BackOffLimit);
        }
        if (source.CrossResourceGroupScheduling != null) {
            this.CrossResourceGroupScheduling = new Boolean(source.CrossResourceGroupScheduling);
        }
        if (source.DisableTaskFailureAsRestartTrigger != null) {
            this.DisableTaskFailureAsRestartTrigger = new Boolean(source.DisableTaskFailureAsRestartTrigger);
        }
        if (source.CheckNodeFailureAsRestartTrigger != null) {
            this.CheckNodeFailureAsRestartTrigger = new Boolean(source.CheckNodeFailureAsRestartTrigger);
        }
        if (source.ResourceReservationConfig != null) {
            this.ResourceReservationConfig = new ResourceReservationConfig(source.ResourceReservationConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PriorityClass", this.PriorityClass);
        this.setParamSimple(map, prefix + "BackOffLimit", this.BackOffLimit);
        this.setParamSimple(map, prefix + "CrossResourceGroupScheduling", this.CrossResourceGroupScheduling);
        this.setParamSimple(map, prefix + "DisableTaskFailureAsRestartTrigger", this.DisableTaskFailureAsRestartTrigger);
        this.setParamSimple(map, prefix + "CheckNodeFailureAsRestartTrigger", this.CheckNodeFailureAsRestartTrigger);
        this.setParamObj(map, prefix + "ResourceReservationConfig.", this.ResourceReservationConfig);

    }
}

