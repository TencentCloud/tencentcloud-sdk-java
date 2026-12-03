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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SendAvatarRealtimeTextResponse extends AbstractModel {

    /**
    * <p>通道ID，通常是待编辑的直播流的源ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>实时编辑会话ID</p>
    */
    @SerializedName("LiveId")
    @Expose
    private String LiveId;

    /**
    * <p>数字人口播的音频链接</p>
    */
    @SerializedName("AudioUrl")
    @Expose
    private String AudioUrl;

    /**
    * <p>本次数字人口播时长</p><p>单位：ms</p>
    */
    @SerializedName("DurationMs")
    @Expose
    private Long DurationMs;

    /**
    * <p>选用大模型时的问题</p>
    */
    @SerializedName("Question")
    @Expose
    private String Question;

    /**
    * <p>选用大模型时的答案</p>
    */
    @SerializedName("Answer")
    @Expose
    private String Answer;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>通道ID，通常是待编辑的直播流的源ID</p> 
     * @return ChannelId <p>通道ID，通常是待编辑的直播流的源ID</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道ID，通常是待编辑的直播流的源ID</p>
     * @param ChannelId <p>通道ID，通常是待编辑的直播流的源ID</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>实时编辑会话ID</p> 
     * @return LiveId <p>实时编辑会话ID</p>
     */
    public String getLiveId() {
        return this.LiveId;
    }

    /**
     * Set <p>实时编辑会话ID</p>
     * @param LiveId <p>实时编辑会话ID</p>
     */
    public void setLiveId(String LiveId) {
        this.LiveId = LiveId;
    }

    /**
     * Get <p>数字人口播的音频链接</p> 
     * @return AudioUrl <p>数字人口播的音频链接</p>
     */
    public String getAudioUrl() {
        return this.AudioUrl;
    }

    /**
     * Set <p>数字人口播的音频链接</p>
     * @param AudioUrl <p>数字人口播的音频链接</p>
     */
    public void setAudioUrl(String AudioUrl) {
        this.AudioUrl = AudioUrl;
    }

    /**
     * Get <p>本次数字人口播时长</p><p>单位：ms</p> 
     * @return DurationMs <p>本次数字人口播时长</p><p>单位：ms</p>
     */
    public Long getDurationMs() {
        return this.DurationMs;
    }

    /**
     * Set <p>本次数字人口播时长</p><p>单位：ms</p>
     * @param DurationMs <p>本次数字人口播时长</p><p>单位：ms</p>
     */
    public void setDurationMs(Long DurationMs) {
        this.DurationMs = DurationMs;
    }

    /**
     * Get <p>选用大模型时的问题</p> 
     * @return Question <p>选用大模型时的问题</p>
     */
    public String getQuestion() {
        return this.Question;
    }

    /**
     * Set <p>选用大模型时的问题</p>
     * @param Question <p>选用大模型时的问题</p>
     */
    public void setQuestion(String Question) {
        this.Question = Question;
    }

    /**
     * Get <p>选用大模型时的答案</p> 
     * @return Answer <p>选用大模型时的答案</p>
     */
    public String getAnswer() {
        return this.Answer;
    }

    /**
     * Set <p>选用大模型时的答案</p>
     * @param Answer <p>选用大模型时的答案</p>
     */
    public void setAnswer(String Answer) {
        this.Answer = Answer;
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

    public SendAvatarRealtimeTextResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SendAvatarRealtimeTextResponse(SendAvatarRealtimeTextResponse source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.LiveId != null) {
            this.LiveId = new String(source.LiveId);
        }
        if (source.AudioUrl != null) {
            this.AudioUrl = new String(source.AudioUrl);
        }
        if (source.DurationMs != null) {
            this.DurationMs = new Long(source.DurationMs);
        }
        if (source.Question != null) {
            this.Question = new String(source.Question);
        }
        if (source.Answer != null) {
            this.Answer = new String(source.Answer);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "LiveId", this.LiveId);
        this.setParamSimple(map, prefix + "AudioUrl", this.AudioUrl);
        this.setParamSimple(map, prefix + "DurationMs", this.DurationMs);
        this.setParamSimple(map, prefix + "Question", this.Question);
        this.setParamSimple(map, prefix + "Answer", this.Answer);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

