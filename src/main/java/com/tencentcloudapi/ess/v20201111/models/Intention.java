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
package com.tencentcloudapi.ess.v20201111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Intention extends AbstractModel {

    /**
    * <p>视频认证类型，支持以下类型</p><ul><li>1 : 问答模式</li><li>2 : 点头模式</li></ul><p>注: <code>视频认证为白名单功能，使用前请联系对接的客户经理沟通。</code></p>
    */
    @SerializedName("IntentionType")
    @Expose
    private Long IntentionType;

    /**
    * <p>意愿核身语音问答模式（即语音播报+语音回答）使用的文案，包括：系统语音播报的文本、需要核验的标准文本。支持传入1～9轮问答，最多为9轮。注：<code>选择问答模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可语音回复“同意”或“不同意”。</code></p>
    */
    @SerializedName("IntentionQuestions")
    @Expose
    private IntentionQuestion [] IntentionQuestions;

    /**
    * <p>意愿核身（点头确认模式）使用的文案，若未使用意愿核身（点头确认模式），则该字段无需传入。支持传入1～9轮点头确认文本，最多支持9轮。注：<code>选择点头模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可点头同意。</code></p>
    */
    @SerializedName("IntentionActions")
    @Expose
    private IntentionAction [] IntentionActions;

    /**
    * <p>视频核身相关配置</p>
    */
    @SerializedName("RuleIdConfig")
    @Expose
    private RuleIdConfig RuleIdConfig;

    /**
    * <p>视频核身认证失败次数上限</p><p>取值范围：[1, 10]</p><p>默认值：5</p><p>&lt;1（含 0、负数）或 &gt;10 → 回落默认 5，不报错</p>
    */
    @SerializedName("VideoVerifyTimesLimit")
    @Expose
    private Long VideoVerifyTimesLimit;

    /**
     * Get <p>视频认证类型，支持以下类型</p><ul><li>1 : 问答模式</li><li>2 : 点头模式</li></ul><p>注: <code>视频认证为白名单功能，使用前请联系对接的客户经理沟通。</code></p> 
     * @return IntentionType <p>视频认证类型，支持以下类型</p><ul><li>1 : 问答模式</li><li>2 : 点头模式</li></ul><p>注: <code>视频认证为白名单功能，使用前请联系对接的客户经理沟通。</code></p>
     */
    public Long getIntentionType() {
        return this.IntentionType;
    }

    /**
     * Set <p>视频认证类型，支持以下类型</p><ul><li>1 : 问答模式</li><li>2 : 点头模式</li></ul><p>注: <code>视频认证为白名单功能，使用前请联系对接的客户经理沟通。</code></p>
     * @param IntentionType <p>视频认证类型，支持以下类型</p><ul><li>1 : 问答模式</li><li>2 : 点头模式</li></ul><p>注: <code>视频认证为白名单功能，使用前请联系对接的客户经理沟通。</code></p>
     */
    public void setIntentionType(Long IntentionType) {
        this.IntentionType = IntentionType;
    }

    /**
     * Get <p>意愿核身语音问答模式（即语音播报+语音回答）使用的文案，包括：系统语音播报的文本、需要核验的标准文本。支持传入1～9轮问答，最多为9轮。注：<code>选择问答模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可语音回复“同意”或“不同意”。</code></p> 
     * @return IntentionQuestions <p>意愿核身语音问答模式（即语音播报+语音回答）使用的文案，包括：系统语音播报的文本、需要核验的标准文本。支持传入1～9轮问答，最多为9轮。注：<code>选择问答模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可语音回复“同意”或“不同意”。</code></p>
     */
    public IntentionQuestion [] getIntentionQuestions() {
        return this.IntentionQuestions;
    }

    /**
     * Set <p>意愿核身语音问答模式（即语音播报+语音回答）使用的文案，包括：系统语音播报的文本、需要核验的标准文本。支持传入1～9轮问答，最多为9轮。注：<code>选择问答模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可语音回复“同意”或“不同意”。</code></p>
     * @param IntentionQuestions <p>意愿核身语音问答模式（即语音播报+语音回答）使用的文案，包括：系统语音播报的文本、需要核验的标准文本。支持传入1～9轮问答，最多为9轮。注：<code>选择问答模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可语音回复“同意”或“不同意”。</code></p>
     */
    public void setIntentionQuestions(IntentionQuestion [] IntentionQuestions) {
        this.IntentionQuestions = IntentionQuestions;
    }

    /**
     * Get <p>意愿核身（点头确认模式）使用的文案，若未使用意愿核身（点头确认模式），则该字段无需传入。支持传入1～9轮点头确认文本，最多支持9轮。注：<code>选择点头模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可点头同意。</code></p> 
     * @return IntentionActions <p>意愿核身（点头确认模式）使用的文案，若未使用意愿核身（点头确认模式），则该字段无需传入。支持传入1～9轮点头确认文本，最多支持9轮。注：<code>选择点头模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可点头同意。</code></p>
     */
    public IntentionAction [] getIntentionActions() {
        return this.IntentionActions;
    }

    /**
     * Set <p>意愿核身（点头确认模式）使用的文案，若未使用意愿核身（点头确认模式），则该字段无需传入。支持传入1～9轮点头确认文本，最多支持9轮。注：<code>选择点头模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可点头同意。</code></p>
     * @param IntentionActions <p>意愿核身（点头确认模式）使用的文案，若未使用意愿核身（点头确认模式），则该字段无需传入。支持传入1～9轮点头确认文本，最多支持9轮。注：<code>选择点头模式时，此字段可不传，不传则使用默认语音文本：请问，您是否同意签署本协议？可点头同意。</code></p>
     */
    public void setIntentionActions(IntentionAction [] IntentionActions) {
        this.IntentionActions = IntentionActions;
    }

    /**
     * Get <p>视频核身相关配置</p> 
     * @return RuleIdConfig <p>视频核身相关配置</p>
     */
    public RuleIdConfig getRuleIdConfig() {
        return this.RuleIdConfig;
    }

    /**
     * Set <p>视频核身相关配置</p>
     * @param RuleIdConfig <p>视频核身相关配置</p>
     */
    public void setRuleIdConfig(RuleIdConfig RuleIdConfig) {
        this.RuleIdConfig = RuleIdConfig;
    }

    /**
     * Get <p>视频核身认证失败次数上限</p><p>取值范围：[1, 10]</p><p>默认值：5</p><p>&lt;1（含 0、负数）或 &gt;10 → 回落默认 5，不报错</p> 
     * @return VideoVerifyTimesLimit <p>视频核身认证失败次数上限</p><p>取值范围：[1, 10]</p><p>默认值：5</p><p>&lt;1（含 0、负数）或 &gt;10 → 回落默认 5，不报错</p>
     */
    public Long getVideoVerifyTimesLimit() {
        return this.VideoVerifyTimesLimit;
    }

    /**
     * Set <p>视频核身认证失败次数上限</p><p>取值范围：[1, 10]</p><p>默认值：5</p><p>&lt;1（含 0、负数）或 &gt;10 → 回落默认 5，不报错</p>
     * @param VideoVerifyTimesLimit <p>视频核身认证失败次数上限</p><p>取值范围：[1, 10]</p><p>默认值：5</p><p>&lt;1（含 0、负数）或 &gt;10 → 回落默认 5，不报错</p>
     */
    public void setVideoVerifyTimesLimit(Long VideoVerifyTimesLimit) {
        this.VideoVerifyTimesLimit = VideoVerifyTimesLimit;
    }

    public Intention() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Intention(Intention source) {
        if (source.IntentionType != null) {
            this.IntentionType = new Long(source.IntentionType);
        }
        if (source.IntentionQuestions != null) {
            this.IntentionQuestions = new IntentionQuestion[source.IntentionQuestions.length];
            for (int i = 0; i < source.IntentionQuestions.length; i++) {
                this.IntentionQuestions[i] = new IntentionQuestion(source.IntentionQuestions[i]);
            }
        }
        if (source.IntentionActions != null) {
            this.IntentionActions = new IntentionAction[source.IntentionActions.length];
            for (int i = 0; i < source.IntentionActions.length; i++) {
                this.IntentionActions[i] = new IntentionAction(source.IntentionActions[i]);
            }
        }
        if (source.RuleIdConfig != null) {
            this.RuleIdConfig = new RuleIdConfig(source.RuleIdConfig);
        }
        if (source.VideoVerifyTimesLimit != null) {
            this.VideoVerifyTimesLimit = new Long(source.VideoVerifyTimesLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IntentionType", this.IntentionType);
        this.setParamArrayObj(map, prefix + "IntentionQuestions.", this.IntentionQuestions);
        this.setParamArrayObj(map, prefix + "IntentionActions.", this.IntentionActions);
        this.setParamObj(map, prefix + "RuleIdConfig.", this.RuleIdConfig);
        this.setParamSimple(map, prefix + "VideoVerifyTimesLimit", this.VideoVerifyTimesLimit);

    }
}

