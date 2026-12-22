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
package com.tencentcloudapi.ams.v20201229.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAudioModerationSyncTaskResponse extends AbstractModel {

    /**
    * <p>请求接口时传入的数据标识</p>
    */
    @SerializedName("DataId")
    @Expose
    private String DataId;

    /**
    * <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
    */
    @SerializedName("BizType")
    @Expose
    private String BizType;

    /**
    * <p>智能审核服务对于内容违规类型的等级，可选值：<br>Pass 建议通过；<br>Review 建议复审；<br>Block 建议屏蔽；</p>
    */
    @SerializedName("Suggestion")
    @Expose
    private String Suggestion;

    /**
    * <p>智能审核服务对于内容违规类型的判断，详见返回值列表<br>如：Label：Porn（色情）；</p>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>音频文本，备注：这里的文本最大只返回前1000个字符</p>
    */
    @SerializedName("AsrText")
    @Expose
    private String AsrText;

    /**
    * <p>音频中对话内容审核结果；</p>
    */
    @SerializedName("TextResults")
    @Expose
    private TextResult [] TextResults;

    /**
    * <p>音频中低俗内容审核结果；</p>
    */
    @SerializedName("MoanResults")
    @Expose
    private MoanResult [] MoanResults;

    /**
    * <p>该字段用于返回当前标签（Lable）下的二级标签。</p>
    */
    @SerializedName("SubLabel")
    @Expose
    private String SubLabel;

    /**
    * <p>该字段用于返回音频小语种检测的详细审核结果。具体结果内容请参见AudioResultDetailLanguageResult数据结构的细节描述。</p>
    */
    @SerializedName("LanguageResults")
    @Expose
    private AudioResultDetailLanguageResult [] LanguageResults;

    /**
    * <p>音频中说话人识别返回结果；</p>
    */
    @SerializedName("SpeakerResults")
    @Expose
    private AudioResultDetailSpeakerResult [] SpeakerResults;

    /**
    * <p>识别类标签结果信息列表</p>
    */
    @SerializedName("RecognitionResults")
    @Expose
    private RecognitionResult [] RecognitionResults;

    /**
    * <p>识别音频时长，单位为毫秒；</p>
    */
    @SerializedName("Duration")
    @Expose
    private String Duration;

    /**
    * <p>是否命中(0:否, 1: 是)</p>
    */
    @SerializedName("HitFlag")
    @Expose
    private Long HitFlag;

    /**
    * <p>得分</p>
    */
    @SerializedName("Score")
    @Expose
    private Long Score;

    /**
    * <p>三级标签</p>
    */
    @SerializedName("SubTag")
    @Expose
    private String SubTag;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>请求接口时传入的数据标识</p> 
     * @return DataId <p>请求接口时传入的数据标识</p>
     */
    public String getDataId() {
        return this.DataId;
    }

    /**
     * Set <p>请求接口时传入的数据标识</p>
     * @param DataId <p>请求接口时传入的数据标识</p>
     */
    public void setDataId(String DataId) {
        this.DataId = DataId;
    }

    /**
     * Get <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p> 
     * @return Name <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     * @param Name <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p> 
     * @return BizType <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
     */
    public String getBizType() {
        return this.BizType;
    }

    /**
     * Set <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
     * @param BizType <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
     */
    public void setBizType(String BizType) {
        this.BizType = BizType;
    }

    /**
     * Get <p>智能审核服务对于内容违规类型的等级，可选值：<br>Pass 建议通过；<br>Review 建议复审；<br>Block 建议屏蔽；</p> 
     * @return Suggestion <p>智能审核服务对于内容违规类型的等级，可选值：<br>Pass 建议通过；<br>Review 建议复审；<br>Block 建议屏蔽；</p>
     */
    public String getSuggestion() {
        return this.Suggestion;
    }

    /**
     * Set <p>智能审核服务对于内容违规类型的等级，可选值：<br>Pass 建议通过；<br>Review 建议复审；<br>Block 建议屏蔽；</p>
     * @param Suggestion <p>智能审核服务对于内容违规类型的等级，可选值：<br>Pass 建议通过；<br>Review 建议复审；<br>Block 建议屏蔽；</p>
     */
    public void setSuggestion(String Suggestion) {
        this.Suggestion = Suggestion;
    }

    /**
     * Get <p>智能审核服务对于内容违规类型的判断，详见返回值列表<br>如：Label：Porn（色情）；</p> 
     * @return Label <p>智能审核服务对于内容违规类型的判断，详见返回值列表<br>如：Label：Porn（色情）；</p>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>智能审核服务对于内容违规类型的判断，详见返回值列表<br>如：Label：Porn（色情）；</p>
     * @param Label <p>智能审核服务对于内容违规类型的判断，详见返回值列表<br>如：Label：Porn（色情）；</p>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>音频文本，备注：这里的文本最大只返回前1000个字符</p> 
     * @return AsrText <p>音频文本，备注：这里的文本最大只返回前1000个字符</p>
     */
    public String getAsrText() {
        return this.AsrText;
    }

    /**
     * Set <p>音频文本，备注：这里的文本最大只返回前1000个字符</p>
     * @param AsrText <p>音频文本，备注：这里的文本最大只返回前1000个字符</p>
     */
    public void setAsrText(String AsrText) {
        this.AsrText = AsrText;
    }

    /**
     * Get <p>音频中对话内容审核结果；</p> 
     * @return TextResults <p>音频中对话内容审核结果；</p>
     */
    public TextResult [] getTextResults() {
        return this.TextResults;
    }

    /**
     * Set <p>音频中对话内容审核结果；</p>
     * @param TextResults <p>音频中对话内容审核结果；</p>
     */
    public void setTextResults(TextResult [] TextResults) {
        this.TextResults = TextResults;
    }

    /**
     * Get <p>音频中低俗内容审核结果；</p> 
     * @return MoanResults <p>音频中低俗内容审核结果；</p>
     */
    public MoanResult [] getMoanResults() {
        return this.MoanResults;
    }

    /**
     * Set <p>音频中低俗内容审核结果；</p>
     * @param MoanResults <p>音频中低俗内容审核结果；</p>
     */
    public void setMoanResults(MoanResult [] MoanResults) {
        this.MoanResults = MoanResults;
    }

    /**
     * Get <p>该字段用于返回当前标签（Lable）下的二级标签。</p> 
     * @return SubLabel <p>该字段用于返回当前标签（Lable）下的二级标签。</p>
     */
    public String getSubLabel() {
        return this.SubLabel;
    }

    /**
     * Set <p>该字段用于返回当前标签（Lable）下的二级标签。</p>
     * @param SubLabel <p>该字段用于返回当前标签（Lable）下的二级标签。</p>
     */
    public void setSubLabel(String SubLabel) {
        this.SubLabel = SubLabel;
    }

    /**
     * Get <p>该字段用于返回音频小语种检测的详细审核结果。具体结果内容请参见AudioResultDetailLanguageResult数据结构的细节描述。</p> 
     * @return LanguageResults <p>该字段用于返回音频小语种检测的详细审核结果。具体结果内容请参见AudioResultDetailLanguageResult数据结构的细节描述。</p>
     */
    public AudioResultDetailLanguageResult [] getLanguageResults() {
        return this.LanguageResults;
    }

    /**
     * Set <p>该字段用于返回音频小语种检测的详细审核结果。具体结果内容请参见AudioResultDetailLanguageResult数据结构的细节描述。</p>
     * @param LanguageResults <p>该字段用于返回音频小语种检测的详细审核结果。具体结果内容请参见AudioResultDetailLanguageResult数据结构的细节描述。</p>
     */
    public void setLanguageResults(AudioResultDetailLanguageResult [] LanguageResults) {
        this.LanguageResults = LanguageResults;
    }

    /**
     * Get <p>音频中说话人识别返回结果；</p> 
     * @return SpeakerResults <p>音频中说话人识别返回结果；</p>
     */
    public AudioResultDetailSpeakerResult [] getSpeakerResults() {
        return this.SpeakerResults;
    }

    /**
     * Set <p>音频中说话人识别返回结果；</p>
     * @param SpeakerResults <p>音频中说话人识别返回结果；</p>
     */
    public void setSpeakerResults(AudioResultDetailSpeakerResult [] SpeakerResults) {
        this.SpeakerResults = SpeakerResults;
    }

    /**
     * Get <p>识别类标签结果信息列表</p> 
     * @return RecognitionResults <p>识别类标签结果信息列表</p>
     */
    public RecognitionResult [] getRecognitionResults() {
        return this.RecognitionResults;
    }

    /**
     * Set <p>识别类标签结果信息列表</p>
     * @param RecognitionResults <p>识别类标签结果信息列表</p>
     */
    public void setRecognitionResults(RecognitionResult [] RecognitionResults) {
        this.RecognitionResults = RecognitionResults;
    }

    /**
     * Get <p>识别音频时长，单位为毫秒；</p> 
     * @return Duration <p>识别音频时长，单位为毫秒；</p>
     */
    public String getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>识别音频时长，单位为毫秒；</p>
     * @param Duration <p>识别音频时长，单位为毫秒；</p>
     */
    public void setDuration(String Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>是否命中(0:否, 1: 是)</p> 
     * @return HitFlag <p>是否命中(0:否, 1: 是)</p>
     */
    public Long getHitFlag() {
        return this.HitFlag;
    }

    /**
     * Set <p>是否命中(0:否, 1: 是)</p>
     * @param HitFlag <p>是否命中(0:否, 1: 是)</p>
     */
    public void setHitFlag(Long HitFlag) {
        this.HitFlag = HitFlag;
    }

    /**
     * Get <p>得分</p> 
     * @return Score <p>得分</p>
     */
    public Long getScore() {
        return this.Score;
    }

    /**
     * Set <p>得分</p>
     * @param Score <p>得分</p>
     */
    public void setScore(Long Score) {
        this.Score = Score;
    }

    /**
     * Get <p>三级标签</p> 
     * @return SubTag <p>三级标签</p>
     */
    public String getSubTag() {
        return this.SubTag;
    }

    /**
     * Set <p>三级标签</p>
     * @param SubTag <p>三级标签</p>
     */
    public void setSubTag(String SubTag) {
        this.SubTag = SubTag;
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

    public CreateAudioModerationSyncTaskResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAudioModerationSyncTaskResponse(CreateAudioModerationSyncTaskResponse source) {
        if (source.DataId != null) {
            this.DataId = new String(source.DataId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.BizType != null) {
            this.BizType = new String(source.BizType);
        }
        if (source.Suggestion != null) {
            this.Suggestion = new String(source.Suggestion);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.AsrText != null) {
            this.AsrText = new String(source.AsrText);
        }
        if (source.TextResults != null) {
            this.TextResults = new TextResult[source.TextResults.length];
            for (int i = 0; i < source.TextResults.length; i++) {
                this.TextResults[i] = new TextResult(source.TextResults[i]);
            }
        }
        if (source.MoanResults != null) {
            this.MoanResults = new MoanResult[source.MoanResults.length];
            for (int i = 0; i < source.MoanResults.length; i++) {
                this.MoanResults[i] = new MoanResult(source.MoanResults[i]);
            }
        }
        if (source.SubLabel != null) {
            this.SubLabel = new String(source.SubLabel);
        }
        if (source.LanguageResults != null) {
            this.LanguageResults = new AudioResultDetailLanguageResult[source.LanguageResults.length];
            for (int i = 0; i < source.LanguageResults.length; i++) {
                this.LanguageResults[i] = new AudioResultDetailLanguageResult(source.LanguageResults[i]);
            }
        }
        if (source.SpeakerResults != null) {
            this.SpeakerResults = new AudioResultDetailSpeakerResult[source.SpeakerResults.length];
            for (int i = 0; i < source.SpeakerResults.length; i++) {
                this.SpeakerResults[i] = new AudioResultDetailSpeakerResult(source.SpeakerResults[i]);
            }
        }
        if (source.RecognitionResults != null) {
            this.RecognitionResults = new RecognitionResult[source.RecognitionResults.length];
            for (int i = 0; i < source.RecognitionResults.length; i++) {
                this.RecognitionResults[i] = new RecognitionResult(source.RecognitionResults[i]);
            }
        }
        if (source.Duration != null) {
            this.Duration = new String(source.Duration);
        }
        if (source.HitFlag != null) {
            this.HitFlag = new Long(source.HitFlag);
        }
        if (source.Score != null) {
            this.Score = new Long(source.Score);
        }
        if (source.SubTag != null) {
            this.SubTag = new String(source.SubTag);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DataId", this.DataId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "BizType", this.BizType);
        this.setParamSimple(map, prefix + "Suggestion", this.Suggestion);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "AsrText", this.AsrText);
        this.setParamArrayObj(map, prefix + "TextResults.", this.TextResults);
        this.setParamArrayObj(map, prefix + "MoanResults.", this.MoanResults);
        this.setParamSimple(map, prefix + "SubLabel", this.SubLabel);
        this.setParamArrayObj(map, prefix + "LanguageResults.", this.LanguageResults);
        this.setParamArrayObj(map, prefix + "SpeakerResults.", this.SpeakerResults);
        this.setParamArrayObj(map, prefix + "RecognitionResults.", this.RecognitionResults);
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamSimple(map, prefix + "HitFlag", this.HitFlag);
        this.setParamSimple(map, prefix + "Score", this.Score);
        this.setParamSimple(map, prefix + "SubTag", this.SubTag);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

