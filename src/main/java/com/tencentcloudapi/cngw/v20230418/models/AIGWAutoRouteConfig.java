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

public class AIGWAutoRouteConfig extends AbstractModel {

    /**
    * <p>默认模型服务 ID，属于该实例。意图未命中、低于置信度阈值或识别失败时转发到这里。</p>
    */
    @SerializedName("DefaultModelServiceId")
    @Expose
    private String DefaultModelServiceId;

    /**
    * <p>运行时意图识别使用的模型服务 ID，须属于当前网关。</p>
    */
    @SerializedName("IntentModelServiceId")
    @Expose
    private String IntentModelServiceId;

    /**
    * <p>至少 2 条，意图不能重复，目标至少覆盖 2 个不同的模型服务。规则条数上限按网关实例的 AutoRouteRuleCount 配额校验。</p>
    */
    @SerializedName("Rules")
    @Expose
    private AIGWAutoRouteRule [] Rules;

    /**
    * <p>创建和修改必填，0～1。</p>
    */
    @SerializedName("ConfidenceThreshold")
    @Expose
    private Float ConfidenceThreshold;

    /**
    * <p>默认模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DefaultModelServiceName")
    @Expose
    private String DefaultModelServiceName;

    /**
    * <p>意图识别模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IntentModelServiceName")
    @Expose
    private String IntentModelServiceName;

    /**
    * <p>是否开启智能压缩，缺省 false。开启后平台按内置配置压缩工具结果内容，按内容形态自动选择压缩器，CCR 可找回原文；要求实例具备上下文压缩资格，不满足时返回 OperationDenied.OperationDenied。修改模型 API 时按完整替换，不传等同关闭；路由策略改为非 AUTO 时自动关闭。查询返回当前开关，生效进度见 CompressionStatus。</p>
    */
    @SerializedName("CompressionEnabled")
    @Expose
    private Boolean CompressionEnabled;

    /**
    * <p>智能压缩状态，只读，仅查询返回，提交时忽略。取值：Disabled 未开启；Enabling 开启中（资源准备与配置下发进行中）；Enabled 已生效；Disabling 关闭中；Failed 失败（原因见 CompressionError）。</p>
    */
    @SerializedName("CompressionStatus")
    @Expose
    private String CompressionStatus;

    /**
    * <p>智能压缩失败原因，只读，仅查询返回，提交时忽略。CompressionStatus 为 Failed 时为脱敏后的失败原因，最长 256 字符；其他状态为空字符串。</p>
    */
    @SerializedName("CompressionError")
    @Expose
    private String CompressionError;

    /**
     * Get <p>默认模型服务 ID，属于该实例。意图未命中、低于置信度阈值或识别失败时转发到这里。</p> 
     * @return DefaultModelServiceId <p>默认模型服务 ID，属于该实例。意图未命中、低于置信度阈值或识别失败时转发到这里。</p>
     */
    public String getDefaultModelServiceId() {
        return this.DefaultModelServiceId;
    }

    /**
     * Set <p>默认模型服务 ID，属于该实例。意图未命中、低于置信度阈值或识别失败时转发到这里。</p>
     * @param DefaultModelServiceId <p>默认模型服务 ID，属于该实例。意图未命中、低于置信度阈值或识别失败时转发到这里。</p>
     */
    public void setDefaultModelServiceId(String DefaultModelServiceId) {
        this.DefaultModelServiceId = DefaultModelServiceId;
    }

    /**
     * Get <p>运行时意图识别使用的模型服务 ID，须属于当前网关。</p> 
     * @return IntentModelServiceId <p>运行时意图识别使用的模型服务 ID，须属于当前网关。</p>
     */
    public String getIntentModelServiceId() {
        return this.IntentModelServiceId;
    }

    /**
     * Set <p>运行时意图识别使用的模型服务 ID，须属于当前网关。</p>
     * @param IntentModelServiceId <p>运行时意图识别使用的模型服务 ID，须属于当前网关。</p>
     */
    public void setIntentModelServiceId(String IntentModelServiceId) {
        this.IntentModelServiceId = IntentModelServiceId;
    }

    /**
     * Get <p>至少 2 条，意图不能重复，目标至少覆盖 2 个不同的模型服务。规则条数上限按网关实例的 AutoRouteRuleCount 配额校验。</p> 
     * @return Rules <p>至少 2 条，意图不能重复，目标至少覆盖 2 个不同的模型服务。规则条数上限按网关实例的 AutoRouteRuleCount 配额校验。</p>
     */
    public AIGWAutoRouteRule [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>至少 2 条，意图不能重复，目标至少覆盖 2 个不同的模型服务。规则条数上限按网关实例的 AutoRouteRuleCount 配额校验。</p>
     * @param Rules <p>至少 2 条，意图不能重复，目标至少覆盖 2 个不同的模型服务。规则条数上限按网关实例的 AutoRouteRuleCount 配额校验。</p>
     */
    public void setRules(AIGWAutoRouteRule [] Rules) {
        this.Rules = Rules;
    }

    /**
     * Get <p>创建和修改必填，0～1。</p> 
     * @return ConfidenceThreshold <p>创建和修改必填，0～1。</p>
     */
    public Float getConfidenceThreshold() {
        return this.ConfidenceThreshold;
    }

    /**
     * Set <p>创建和修改必填，0～1。</p>
     * @param ConfidenceThreshold <p>创建和修改必填，0～1。</p>
     */
    public void setConfidenceThreshold(Float ConfidenceThreshold) {
        this.ConfidenceThreshold = ConfidenceThreshold;
    }

    /**
     * Get <p>默认模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DefaultModelServiceName <p>默认模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDefaultModelServiceName() {
        return this.DefaultModelServiceName;
    }

    /**
     * Set <p>默认模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DefaultModelServiceName <p>默认模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDefaultModelServiceName(String DefaultModelServiceName) {
        this.DefaultModelServiceName = DefaultModelServiceName;
    }

    /**
     * Get <p>意图识别模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IntentModelServiceName <p>意图识别模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIntentModelServiceName() {
        return this.IntentModelServiceName;
    }

    /**
     * Set <p>意图识别模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IntentModelServiceName <p>意图识别模型服务名称。仅查询返回，保存时忽略。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIntentModelServiceName(String IntentModelServiceName) {
        this.IntentModelServiceName = IntentModelServiceName;
    }

    /**
     * Get <p>是否开启智能压缩，缺省 false。开启后平台按内置配置压缩工具结果内容，按内容形态自动选择压缩器，CCR 可找回原文；要求实例具备上下文压缩资格，不满足时返回 OperationDenied.OperationDenied。修改模型 API 时按完整替换，不传等同关闭；路由策略改为非 AUTO 时自动关闭。查询返回当前开关，生效进度见 CompressionStatus。</p> 
     * @return CompressionEnabled <p>是否开启智能压缩，缺省 false。开启后平台按内置配置压缩工具结果内容，按内容形态自动选择压缩器，CCR 可找回原文；要求实例具备上下文压缩资格，不满足时返回 OperationDenied.OperationDenied。修改模型 API 时按完整替换，不传等同关闭；路由策略改为非 AUTO 时自动关闭。查询返回当前开关，生效进度见 CompressionStatus。</p>
     */
    public Boolean getCompressionEnabled() {
        return this.CompressionEnabled;
    }

    /**
     * Set <p>是否开启智能压缩，缺省 false。开启后平台按内置配置压缩工具结果内容，按内容形态自动选择压缩器，CCR 可找回原文；要求实例具备上下文压缩资格，不满足时返回 OperationDenied.OperationDenied。修改模型 API 时按完整替换，不传等同关闭；路由策略改为非 AUTO 时自动关闭。查询返回当前开关，生效进度见 CompressionStatus。</p>
     * @param CompressionEnabled <p>是否开启智能压缩，缺省 false。开启后平台按内置配置压缩工具结果内容，按内容形态自动选择压缩器，CCR 可找回原文；要求实例具备上下文压缩资格，不满足时返回 OperationDenied.OperationDenied。修改模型 API 时按完整替换，不传等同关闭；路由策略改为非 AUTO 时自动关闭。查询返回当前开关，生效进度见 CompressionStatus。</p>
     */
    public void setCompressionEnabled(Boolean CompressionEnabled) {
        this.CompressionEnabled = CompressionEnabled;
    }

    /**
     * Get <p>智能压缩状态，只读，仅查询返回，提交时忽略。取值：Disabled 未开启；Enabling 开启中（资源准备与配置下发进行中）；Enabled 已生效；Disabling 关闭中；Failed 失败（原因见 CompressionError）。</p> 
     * @return CompressionStatus <p>智能压缩状态，只读，仅查询返回，提交时忽略。取值：Disabled 未开启；Enabling 开启中（资源准备与配置下发进行中）；Enabled 已生效；Disabling 关闭中；Failed 失败（原因见 CompressionError）。</p>
     */
    public String getCompressionStatus() {
        return this.CompressionStatus;
    }

    /**
     * Set <p>智能压缩状态，只读，仅查询返回，提交时忽略。取值：Disabled 未开启；Enabling 开启中（资源准备与配置下发进行中）；Enabled 已生效；Disabling 关闭中；Failed 失败（原因见 CompressionError）。</p>
     * @param CompressionStatus <p>智能压缩状态，只读，仅查询返回，提交时忽略。取值：Disabled 未开启；Enabling 开启中（资源准备与配置下发进行中）；Enabled 已生效；Disabling 关闭中；Failed 失败（原因见 CompressionError）。</p>
     */
    public void setCompressionStatus(String CompressionStatus) {
        this.CompressionStatus = CompressionStatus;
    }

    /**
     * Get <p>智能压缩失败原因，只读，仅查询返回，提交时忽略。CompressionStatus 为 Failed 时为脱敏后的失败原因，最长 256 字符；其他状态为空字符串。</p> 
     * @return CompressionError <p>智能压缩失败原因，只读，仅查询返回，提交时忽略。CompressionStatus 为 Failed 时为脱敏后的失败原因，最长 256 字符；其他状态为空字符串。</p>
     */
    public String getCompressionError() {
        return this.CompressionError;
    }

    /**
     * Set <p>智能压缩失败原因，只读，仅查询返回，提交时忽略。CompressionStatus 为 Failed 时为脱敏后的失败原因，最长 256 字符；其他状态为空字符串。</p>
     * @param CompressionError <p>智能压缩失败原因，只读，仅查询返回，提交时忽略。CompressionStatus 为 Failed 时为脱敏后的失败原因，最长 256 字符；其他状态为空字符串。</p>
     */
    public void setCompressionError(String CompressionError) {
        this.CompressionError = CompressionError;
    }

    public AIGWAutoRouteConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWAutoRouteConfig(AIGWAutoRouteConfig source) {
        if (source.DefaultModelServiceId != null) {
            this.DefaultModelServiceId = new String(source.DefaultModelServiceId);
        }
        if (source.IntentModelServiceId != null) {
            this.IntentModelServiceId = new String(source.IntentModelServiceId);
        }
        if (source.Rules != null) {
            this.Rules = new AIGWAutoRouteRule[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new AIGWAutoRouteRule(source.Rules[i]);
            }
        }
        if (source.ConfidenceThreshold != null) {
            this.ConfidenceThreshold = new Float(source.ConfidenceThreshold);
        }
        if (source.DefaultModelServiceName != null) {
            this.DefaultModelServiceName = new String(source.DefaultModelServiceName);
        }
        if (source.IntentModelServiceName != null) {
            this.IntentModelServiceName = new String(source.IntentModelServiceName);
        }
        if (source.CompressionEnabled != null) {
            this.CompressionEnabled = new Boolean(source.CompressionEnabled);
        }
        if (source.CompressionStatus != null) {
            this.CompressionStatus = new String(source.CompressionStatus);
        }
        if (source.CompressionError != null) {
            this.CompressionError = new String(source.CompressionError);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DefaultModelServiceId", this.DefaultModelServiceId);
        this.setParamSimple(map, prefix + "IntentModelServiceId", this.IntentModelServiceId);
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);
        this.setParamSimple(map, prefix + "ConfidenceThreshold", this.ConfidenceThreshold);
        this.setParamSimple(map, prefix + "DefaultModelServiceName", this.DefaultModelServiceName);
        this.setParamSimple(map, prefix + "IntentModelServiceName", this.IntentModelServiceName);
        this.setParamSimple(map, prefix + "CompressionEnabled", this.CompressionEnabled);
        this.setParamSimple(map, prefix + "CompressionStatus", this.CompressionStatus);
        this.setParamSimple(map, prefix + "CompressionError", this.CompressionError);

    }
}

