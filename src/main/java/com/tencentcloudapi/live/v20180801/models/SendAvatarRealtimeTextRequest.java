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

public class SendAvatarRealtimeTextRequest extends AbstractModel {

    /**
    * <p>通道ID，通常是实时会话直播流ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>如果EnableLLm为false，则数字人会口播该文本；如果EnableLLm为true，则数字人会根据文本内容进行回复</p>
    */
    @SerializedName("Text")
    @Expose
    private String Text;

    /**
    * <p>语音链接，会直接驱动数字人说话；与Text只用有一个有值，如果二者都有值，AudioUrl优先</p>
    */
    @SerializedName("AudioUrl")
    @Expose
    private String AudioUrl;

    /**
    * <p>控制数字人的动作</p>
    */
    @SerializedName("ActionText")
    @Expose
    private String ActionText;

    /**
    * <p>是否打断前面的对话</p><p>枚举值：</p><ul><li>ture： 打断</li><li>false： 不打断</li></ul><p>默认值：false</p>
    */
    @SerializedName("Interrupt")
    @Expose
    private Boolean Interrupt;

    /**
    * <p>TTS 音色，必须传入 MiniMax 支持的VoiceId</p>
    */
    @SerializedName("Voice")
    @Expose
    private String Voice;

    /**
    * <p>语速</p>
    */
    @SerializedName("Speed")
    @Expose
    private String Speed;

    /**
    * <p>是否使用大模型，如果不使用，则数字人会口播该文本；如果使用，则数字人会根据文本内容进行回复</p>
    */
    @SerializedName("EnableLLM")
    @Expose
    private Boolean EnableLLM;

    /**
     * Get <p>通道ID，通常是实时会话直播流ID</p> 
     * @return ChannelId <p>通道ID，通常是实时会话直播流ID</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道ID，通常是实时会话直播流ID</p>
     * @param ChannelId <p>通道ID，通常是实时会话直播流ID</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>如果EnableLLm为false，则数字人会口播该文本；如果EnableLLm为true，则数字人会根据文本内容进行回复</p> 
     * @return Text <p>如果EnableLLm为false，则数字人会口播该文本；如果EnableLLm为true，则数字人会根据文本内容进行回复</p>
     */
    public String getText() {
        return this.Text;
    }

    /**
     * Set <p>如果EnableLLm为false，则数字人会口播该文本；如果EnableLLm为true，则数字人会根据文本内容进行回复</p>
     * @param Text <p>如果EnableLLm为false，则数字人会口播该文本；如果EnableLLm为true，则数字人会根据文本内容进行回复</p>
     */
    public void setText(String Text) {
        this.Text = Text;
    }

    /**
     * Get <p>语音链接，会直接驱动数字人说话；与Text只用有一个有值，如果二者都有值，AudioUrl优先</p> 
     * @return AudioUrl <p>语音链接，会直接驱动数字人说话；与Text只用有一个有值，如果二者都有值，AudioUrl优先</p>
     */
    public String getAudioUrl() {
        return this.AudioUrl;
    }

    /**
     * Set <p>语音链接，会直接驱动数字人说话；与Text只用有一个有值，如果二者都有值，AudioUrl优先</p>
     * @param AudioUrl <p>语音链接，会直接驱动数字人说话；与Text只用有一个有值，如果二者都有值，AudioUrl优先</p>
     */
    public void setAudioUrl(String AudioUrl) {
        this.AudioUrl = AudioUrl;
    }

    /**
     * Get <p>控制数字人的动作</p> 
     * @return ActionText <p>控制数字人的动作</p>
     */
    public String getActionText() {
        return this.ActionText;
    }

    /**
     * Set <p>控制数字人的动作</p>
     * @param ActionText <p>控制数字人的动作</p>
     */
    public void setActionText(String ActionText) {
        this.ActionText = ActionText;
    }

    /**
     * Get <p>是否打断前面的对话</p><p>枚举值：</p><ul><li>ture： 打断</li><li>false： 不打断</li></ul><p>默认值：false</p> 
     * @return Interrupt <p>是否打断前面的对话</p><p>枚举值：</p><ul><li>ture： 打断</li><li>false： 不打断</li></ul><p>默认值：false</p>
     */
    public Boolean getInterrupt() {
        return this.Interrupt;
    }

    /**
     * Set <p>是否打断前面的对话</p><p>枚举值：</p><ul><li>ture： 打断</li><li>false： 不打断</li></ul><p>默认值：false</p>
     * @param Interrupt <p>是否打断前面的对话</p><p>枚举值：</p><ul><li>ture： 打断</li><li>false： 不打断</li></ul><p>默认值：false</p>
     */
    public void setInterrupt(Boolean Interrupt) {
        this.Interrupt = Interrupt;
    }

    /**
     * Get <p>TTS 音色，必须传入 MiniMax 支持的VoiceId</p> 
     * @return Voice <p>TTS 音色，必须传入 MiniMax 支持的VoiceId</p>
     */
    public String getVoice() {
        return this.Voice;
    }

    /**
     * Set <p>TTS 音色，必须传入 MiniMax 支持的VoiceId</p>
     * @param Voice <p>TTS 音色，必须传入 MiniMax 支持的VoiceId</p>
     */
    public void setVoice(String Voice) {
        this.Voice = Voice;
    }

    /**
     * Get <p>语速</p> 
     * @return Speed <p>语速</p>
     */
    public String getSpeed() {
        return this.Speed;
    }

    /**
     * Set <p>语速</p>
     * @param Speed <p>语速</p>
     */
    public void setSpeed(String Speed) {
        this.Speed = Speed;
    }

    /**
     * Get <p>是否使用大模型，如果不使用，则数字人会口播该文本；如果使用，则数字人会根据文本内容进行回复</p> 
     * @return EnableLLM <p>是否使用大模型，如果不使用，则数字人会口播该文本；如果使用，则数字人会根据文本内容进行回复</p>
     */
    public Boolean getEnableLLM() {
        return this.EnableLLM;
    }

    /**
     * Set <p>是否使用大模型，如果不使用，则数字人会口播该文本；如果使用，则数字人会根据文本内容进行回复</p>
     * @param EnableLLM <p>是否使用大模型，如果不使用，则数字人会口播该文本；如果使用，则数字人会根据文本内容进行回复</p>
     */
    public void setEnableLLM(Boolean EnableLLM) {
        this.EnableLLM = EnableLLM;
    }

    public SendAvatarRealtimeTextRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SendAvatarRealtimeTextRequest(SendAvatarRealtimeTextRequest source) {
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.Text != null) {
            this.Text = new String(source.Text);
        }
        if (source.AudioUrl != null) {
            this.AudioUrl = new String(source.AudioUrl);
        }
        if (source.ActionText != null) {
            this.ActionText = new String(source.ActionText);
        }
        if (source.Interrupt != null) {
            this.Interrupt = new Boolean(source.Interrupt);
        }
        if (source.Voice != null) {
            this.Voice = new String(source.Voice);
        }
        if (source.Speed != null) {
            this.Speed = new String(source.Speed);
        }
        if (source.EnableLLM != null) {
            this.EnableLLM = new Boolean(source.EnableLLM);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "Text", this.Text);
        this.setParamSimple(map, prefix + "AudioUrl", this.AudioUrl);
        this.setParamSimple(map, prefix + "ActionText", this.ActionText);
        this.setParamSimple(map, prefix + "Interrupt", this.Interrupt);
        this.setParamSimple(map, prefix + "Voice", this.Voice);
        this.setParamSimple(map, prefix + "Speed", this.Speed);
        this.setParamSimple(map, prefix + "EnableLLM", this.EnableLLM);

    }
}

